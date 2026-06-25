package com.example.jogo;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

final class AudioManager {
    private final Map<String, Clip> musicClips = new HashMap<>();
    private final Set<String> unavailableMusic = new HashSet<>();
    private String currentMusicKey;
    private double musicVolume = 0.8;

    synchronized void loadMusic(String key, String resourcePath) {
        if (musicClips.containsKey(key) || unavailableMusic.contains(key)) {
            return;
        }

        URL resource = AudioManager.class.getResource(resourcePath);
        if (resource == null) {
            System.out.println("[Audio] Musica nao encontrada: " + resourcePath);
            unavailableMusic.add(key);
            return;
        }

        try (InputStream rawStream = resource.openStream();
             BufferedInputStream bufferedStream = new BufferedInputStream(rawStream);
             AudioInputStream encodedStream = AudioSystem.getAudioInputStream(bufferedStream);
             AudioInputStream playbackStream = AudioSystem.getAudioInputStream(criarFormatoPcm(encodedStream.getFormat()), encodedStream)) {
            Clip clip = AudioSystem.getClip();
            clip.open(playbackStream);
            aplicarVolume(clip);
            musicClips.put(key, clip);
        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException | RuntimeException exception) {
            System.out.println("[Audio] Erro ao carregar musica: " + exception.getMessage());
            unavailableMusic.add(key);
        }
    }

    synchronized void playMusic(String key) {
        Clip clip = musicClips.get(key);
        if (clip == null || unavailableMusic.contains(key)) {
            return;
        }

        if (key.equals(currentMusicKey) && clip.isRunning()) {
            return;
        }

        if (currentMusicKey != null && !currentMusicKey.equals(key)) {
            stopMusic();
        }

        currentMusicKey = key;
        aplicarVolume(clip);
        try {
            clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (RuntimeException exception) {
            markMusicUnavailable(key, "Erro ao tocar musica: " + exception.getMessage());
        }
    }

    synchronized void stopMusic() {
        if (currentMusicKey == null) {
            return;
        }

        Clip clip = musicClips.get(currentMusicKey);
        if (clip != null) {
            try {
                clip.stop();
                clip.setFramePosition(0);
            } catch (RuntimeException exception) {
                System.out.println("[Audio] Erro ao parar musica: " + exception.getMessage());
            }
        }
        currentMusicKey = null;
    }

    synchronized void setMusicVolume(double volume) {
        musicVolume = Math.max(0, Math.min(1, volume));
        for (Clip clip : musicClips.values()) {
            aplicarVolume(clip);
        }
    }

    synchronized void dispose() {
        for (Clip clip : musicClips.values()) {
            try {
                clip.stop();
                clip.close();
            } catch (RuntimeException exception) {
                System.out.println("[Audio] Erro ao liberar musica: " + exception.getMessage());
            }
        }
        musicClips.clear();
        unavailableMusic.clear();
        currentMusicKey = null;
    }

    private AudioFormat criarFormatoPcm(AudioFormat sourceFormat) {
        return new AudioFormat(
                AudioFormat.Encoding.PCM_SIGNED,
                sourceFormat.getSampleRate(),
                16,
                sourceFormat.getChannels(),
                sourceFormat.getChannels() * 2,
                sourceFormat.getSampleRate(),
                false
        );
    }

    private void aplicarVolume(Clip clip) {
        if (clip.isControlSupported(BooleanControl.Type.MUTE)) {
            BooleanControl mute = (BooleanControl) clip.getControl(BooleanControl.Type.MUTE);
            mute.setValue(musicVolume <= 0);
        }

        if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            double safeVolume = Math.max(0.0001, musicVolume);
            float decibels = (float) (20.0 * Math.log10(safeVolume));
            gain.setValue(Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), decibels)));
        } else if (clip.isControlSupported(FloatControl.Type.VOLUME)) {
            FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.VOLUME);
            float value = (float) (volume.getMinimum() + (volume.getMaximum() - volume.getMinimum()) * musicVolume);
            volume.setValue(value);
        }
    }

    private void markMusicUnavailable(String key, String message) {
        System.out.println("[Audio] " + message);
        Clip clip = musicClips.remove(key);
        if (clip != null) {
            try {
                clip.stop();
                clip.close();
            } catch (RuntimeException exception) {
                System.out.println("[Audio] Erro ao descartar musica: " + exception.getMessage());
            }
        }
        unavailableMusic.add(key);
        if (key.equals(currentMusicKey)) {
            currentMusicKey = null;
        }
    }
}
