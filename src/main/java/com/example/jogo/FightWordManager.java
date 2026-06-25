package com.example.jogo;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.geometry.Bounds;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.io.IOException;
import java.io.InputStream;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

final class FightWordManager extends StackPane {
    private static final String FONT_RESOURCE_PATH = "/com/example/jogo/assets/PressStart2P-Regular.ttf";
    private static final List<String> DEFAULT_WORDS = List.of("JAB", "GANCHO", "CRUZADO");
    private static final List<PromptPosition> PROMPT_POSITIONS = List.of(
            new PromptPosition(126, 104),
            new PromptPosition(650, 102),
            new PromptPosition(82, 238),
            new PromptPosition(710, 238),
            new PromptPosition(164, 352),
            new PromptPosition(686, 352)
    );
    private static final double FONT_SIZE = 28;
    private static final double FADE_IN_MILLIS = 800;
    private static final double WORD_HOLD_MILLIS = 2400;
    private static final double SCREEN_MARGIN = 28;

    private final List<String> words;
    private final Text promptText;
    private final FadeTransition fadeIn;
    private final PauseTransition holdCurrentWord;
    private final double viewWidth;
    private final double viewHeight;
    private int nextWordIndex;
    private int nextPositionIndex;
    private String currentWord = "";
    private boolean running;

    FightWordManager(double viewWidth, double viewHeight) {
        this(DEFAULT_WORDS, viewWidth, viewHeight);
    }

    private FightWordManager(List<String> words, double viewWidth, double viewHeight) {
        this.words = List.copyOf(words);
        this.viewWidth = viewWidth;
        this.viewHeight = viewHeight;

        setMinSize(viewWidth, viewHeight);
        setPrefSize(viewWidth, viewHeight);
        setMaxSize(viewWidth, viewHeight);
        setPickOnBounds(false);
        setMouseTransparent(true);

        promptText = new Text();
        promptText.setFont(loadPixelFont(FONT_SIZE));
        promptText.setFill(Color.web("#ffe44d"));
        promptText.setStroke(Color.BLACK);
        promptText.setStrokeWidth(2.2);
        promptText.setEffect(new DropShadow(8, Color.rgb(0, 0, 0, 0.88)));
        promptText.setManaged(false);
        promptText.setOpacity(0);

        getChildren().add(promptText);

        holdCurrentWord = new PauseTransition(Duration.millis(WORD_HOLD_MILLIS));
        holdCurrentWord.setOnFinished(event -> {
            if (running) {
                showNextWord();
            }
        });

        fadeIn = new FadeTransition(Duration.millis(FADE_IN_MILLIS), promptText);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.setOnFinished(event -> {
            if (running) {
                holdCurrentWord.playFromStart();
            }
        });

        setVisible(false);
    }

    void start() {
        if (words.isEmpty()) {
            return;
        }

        running = true;
        nextWordIndex = 0;
        nextPositionIndex = 0;
        setVisible(true);
        showNextWord();
    }

    void restart() {
        stopAnimations();
        start();
    }

    void stop() {
        running = false;
        stopAnimations();
        currentWord = "";
        promptText.setText("");
        promptText.setOpacity(0);
        setVisible(false);
    }

    String getCurrentWord() {
        return currentWord;
    }

    boolean matchesCurrentWord(String typedText) {
        return normalize(typedText).equals(normalize(currentWord));
    }

    void advanceToNextWord() {
        if (running && !words.isEmpty()) {
            showNextWord();
        }
    }

    private void showNextWord() {
        stopAnimations();
        currentWord = words.get(nextWordIndex);
        nextWordIndex = (nextWordIndex + 1) % words.size();
        promptText.setText(currentWord);
        movePromptToNextPosition();
        promptText.setOpacity(0);
        fadeIn.playFromStart();
    }

    private void movePromptToNextPosition() {
        PromptPosition position = PROMPT_POSITIONS.get(nextPositionIndex);
        nextPositionIndex = (nextPositionIndex + 1) % PROMPT_POSITIONS.size();

        Bounds bounds = promptText.getLayoutBounds();
        double x = clamp(position.x(), SCREEN_MARGIN, viewWidth - bounds.getWidth() - SCREEN_MARGIN);
        double y = clamp(position.y(), SCREEN_MARGIN, viewHeight - bounds.getHeight() - SCREEN_MARGIN);
        promptText.setLayoutX(x - bounds.getMinX());
        promptText.setLayoutY(y - bounds.getMinY());
    }

    private void stopAnimations() {
        fadeIn.stop();
        holdCurrentWord.stop();
    }

    private Font loadPixelFont(double size) {
        try (InputStream stream = FightWordManager.class.getResourceAsStream(FONT_RESOURCE_PATH)) {
            if (stream == null) {
                return Font.font("Press Start 2P", size);
            }

            Font font = Font.loadFont(stream, size);
            if (font != null) {
                return font;
            }
        } catch (IOException exception) {
            return Font.font("Press Start 2P", size);
        }

        return Font.font("Press Start 2P", size);
    }

    private String normalize(String text) {
        if (text == null) {
            return "";
        }

        String normalized = Normalizer.normalize(text.trim().toUpperCase(Locale.ROOT), Normalizer.Form.NFD);
        return normalized.replaceAll("\\p{M}", "");
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private record PromptPosition(double x, double y) {
    }
}
