package com.example.jogo;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyCode;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class HelloApplication2 extends Application {
    private static final double WIDTH = 960;
    private static final double HEIGHT = 540;
    private static final double GROUND_Y = 430;
    private static final double FIGHTER_SCALE = 2.1;
    private static final double RING_LEFT = 120;
    private static final double RING_RIGHT = 840;
    private static final double RIVAL_SPEED_FACTOR = 0.35;
    private static final double PLAYER_START_X = 390;
    private static final double RIVAL_START_X = 570;
    private static final double PLAYER_ATTACK_SPEED = 1.0;
    private static final double RIVAL_ATTACK_SPEED = 0.58;
    private static final double RIVAL_ATTACK_COOLDOWN_BASE = 1.10;
    private static final double RIVAL_ATTACK_COOLDOWN_RANGE = 1.00;
    private static final String PLAYER_SPRITE_FILE = "/tmp/ai-chat-attachment-17076902874275412477.png";
    private static final String RIVAL_SPRITE_FILE = "/tmp/ai-chat-attachment-15535878923466953113.png";
    private static final String ARENA_BACKGROUND_FILE = "/tmp/ai-chat-attachment-13707343661561391734.png";
    private static final String PLAYER_SPRITE_RESOURCE = "/com/example/jogo/assets/player-sprites.png";
    private static final String RIVAL_SPRITE_RESOURCE = "/com/example/jogo/assets/rival-sprites.png";
    private static final String ARENA_BACKGROUND_RESOURCE = "/com/example/jogo/assets/arena-background.png";

    private final Set<KeyCode> keys = new HashSet<>();
    private final Set<KeyCode> pressed = new HashSet<>();
    private final Random random = new Random();

    private Canvas canvas;
    private GraphicsContext gc;
    private Image playerSpriteSheet;
    private Image rivalSpriteSheet;
    private Image arenaBackground;
    private TextField commandInput;
    private Label commandStatus;
    private Fighter player;
    private Fighter rival;
    private double roundTime = 99;
    private boolean fightOver;

    @Override
    public void start(Stage stage) {
        playerSpriteSheet = loadSpriteSheet(PLAYER_SPRITE_FILE, PLAYER_SPRITE_RESOURCE);
        rivalSpriteSheet = loadSpriteSheet(RIVAL_SPRITE_FILE, RIVAL_SPRITE_RESOURCE);
        arenaBackground = loadSpriteSheet(ARENA_BACKGROUND_FILE, ARENA_BACKGROUND_RESOURCE);

        canvas = new Canvas(WIDTH, HEIGHT);
        gc = canvas.getGraphicsContext2D();

        StackPane root = new StackPane(canvas, createCommandPanel());
        Scene scene = new Scene(root, WIDTH, HEIGHT, Color.rgb(11, 14, 18));
        scene.setOnKeyPressed(event -> {
            if (commandInput.isFocused()) {
                if (event.getCode() == KeyCode.ESCAPE) {
                    root.requestFocus();
                }
                return;
            }
            if (keys.add(event.getCode())) {
                pressed.add(event.getCode());
            }
        });
        scene.setOnKeyReleased(event -> keys.remove(event.getCode()));

        stage.setTitle("Boxe Sprite Fight");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        commandInput.requestFocus();

        resetFight();

        AnimationTimer timer = new AnimationTimer() {
            private long lastFrame;

            @Override
            public void handle(long now) {
                if (lastFrame == 0) {
                    lastFrame = now;
                    return;
                }

                double delta = Math.min(0.033, (now - lastFrame) / 1_000_000_000.0);
                lastFrame = now;
                update(delta);
                render();
                pressed.clear();
            }
        };
        timer.start();
    }

    private VBox createCommandPanel() {
        commandInput = new TextField();
        commandInput.setPromptText("Digite um golpe: jab, direto, cruzado, gancho, uppercut, defesa");
        commandInput.setPrefWidth(520);
        commandInput.setMaxWidth(520);
        commandInput.setStyle("""
                -fx-background-color: rgba(10, 12, 16, 0.92);
                -fx-border-color: #f2f2f2;
                -fx-border-width: 2;
                -fx-border-radius: 4;
                -fx-background-radius: 4;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #aeb6c2;
                -fx-font: 17px 'Consolas';
                -fx-padding: 9 12 9 12;
                """);

        commandStatus = new Label("Digite o nome do golpe e pressione Enter");
        commandStatus.setTextFill(Color.WHITE);
        commandStatus.setFont(Font.font("Consolas", FontWeight.BOLD, 15));

        commandInput.setOnAction(event -> executeTypedCommand());
        commandInput.textProperty().addListener((observable, oldValue, newValue) -> {
            if (findCommand(newValue) != null) {
                executeTypedCommand();
            }
        });

        VBox panel = new VBox(8, commandInput, commandStatus);
        panel.setAlignment(Pos.BOTTOM_CENTER);
        panel.setPadding(new Insets(0, 0, 18, 0));
        panel.setPickOnBounds(false);
        StackPane.setAlignment(panel, Pos.BOTTOM_CENTER);
        return panel;
    }

    private void executeTypedCommand() {
        String typed = commandInput.getText();
        if (isResetCommand(typed)) {
            resetFight();
            commandStatus.setText("Luta reiniciada");
            commandInput.clear();
            return;
        }

        Action command = findCommand(typed);
        if (command == null) {
            commandStatus.setText("Golpe desconhecido: " + typed.trim());
            commandInput.selectAll();
            return;
        }

        if (fightOver && command != Action.IDLE) {
            commandStatus.setText("Luta encerrada. Digite R ou use o botao de reiniciar do teclado.");
            commandInput.clear();
            return;
        }

        if (player.isLocked()) {
            commandStatus.setText("Espere o golpe atual terminar");
            commandInput.selectAll();
            return;
        }

        player.start(command);
        commandStatus.setText("Golpe executado: " + commandLabel(command));
        commandInput.clear();
    }

    private Action findCommand(String typed) {
        String command = normalizeCommand(typed);
        return switch (command) {
            case "jab", "jabe" -> Action.JAB;
            case "direto", "reta", "soco direto" -> Action.CROSS;
            case "cruzado", "cross" -> Action.CROSS;
            case "gancho", "hook" -> Action.HOOK;
            case "upper", "uppercut" -> Action.UPPERCUT;
            case "defesa", "defender", "bloqueio", "bloquear", "guarda" -> Action.BLOCK;
            default -> null;
        };
    }

    private boolean isResetCommand(String typed) {
        String command = normalizeCommand(typed);
        return command.equals("reiniciar") || command.equals("reset") || command.equals("r");
    }

    private String normalizeCommand(String typed) {
        String normalized = Normalizer.normalize(typed.trim().toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
        return normalized.replaceAll("\\p{M}", "").replaceAll("\\s+", " ");
    }

    private String commandLabel(Action action) {
        return switch (action) {
            case JAB -> "jab";
            case CROSS -> "direto/cruzado";
            case HOOK -> "gancho";
            case UPPERCUT -> "uppercut";
            case BLOCK -> "defesa";
            default -> "comando";
        };
    }

    private Image loadSpriteSheet(String filePath, String resourcePath) {
        try (InputStream stream = openSpriteStream(filePath, resourcePath)) {
            if (stream == null) {
                return null;
            }

            Image source = new Image(stream);
            if (source.isError()) {
                return null;
            }

            return preserveTransparency(source);
        } catch (IOException exception) {
            return null;
        }
    }

    private InputStream openSpriteStream(String filePath, String resourcePath) throws IOException {
        Path path = Path.of(filePath);
        if (Files.isRegularFile(path)) {
            return Files.newInputStream(path);
        }

        return HelloApplication2.class.getResourceAsStream(resourcePath);
    }

    private Image preserveTransparency(Image source) {
        PixelReader reader = source.getPixelReader();
        if (reader == null) {
            return source;
        }

        int width = (int) source.getWidth();
        int height = (int) source.getHeight();
        WritableImage transparent = new WritableImage(width, height);
        PixelWriter writer = transparent.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color = reader.getColor(x, y);
                writer.setColor(x, y, color.getOpacity() < 0.05 ? Color.TRANSPARENT : color);
            }
        }

        return transparent;
    }

    private void resetFight() {
        player = new Fighter(PLAYER_START_X, true, PLAYER_ATTACK_SPEED);
        rival = new Fighter(RIVAL_START_X, false, RIVAL_ATTACK_SPEED);
        roundTime = 99;
        fightOver = false;
    }

    private void update(double delta) {
        if (pressed.contains(KeyCode.R)) {
            resetFight();
        }

        if (!fightOver) {
            roundTime = Math.max(0, roundTime - delta);
            updatePlayer(delta);
            updateRival(delta);
            player.update(delta);
            rival.update(delta);
            resolveAttack(player, rival);
            resolveAttack(rival, player);
            keepInsideRing();
            fightOver = player.health <= 0 || rival.health <= 0 || roundTime <= 0;
        } else {
            player.update(delta);
            rival.update(delta);
        }
    }

    private void updatePlayer(double delta) {
        if (player.isLocked()) {
            return;
        }

        double movement = 0;
        if (keys.contains(KeyCode.A) || keys.contains(KeyCode.LEFT)) {
            movement -= 1;
        }
        if (keys.contains(KeyCode.D) || keys.contains(KeyCode.RIGHT)) {
            movement += 1;
        }

        if (pressed.contains(KeyCode.J)) {
            player.start(Action.JAB);
        } else if (pressed.contains(KeyCode.K)) {
            player.start(Action.CROSS);
        } else if (keys.contains(KeyCode.SPACE)) {
            player.start(Action.BLOCK);
        } else {
            player.x += movement * player.speed * delta;
            player.start(movement == 0 ? Action.IDLE : Action.WALK);
        }
    }

    private void updateRival(double delta) {
        rival.aiCooldown -= delta;
        if (rival.isLocked()) {
            return;
        }

        double distance = Math.abs(player.x - rival.x);
        if (player.isAttacking() && distance < 210 && random.nextDouble() < 0.08) {
            rival.start(Action.BLOCK);
            rival.aiCooldown = 0.35;
            return;
        }

        if (distance > 185) {
            rival.x += rival.speed * delta * (rival.x > player.x ? -RIVAL_SPEED_FACTOR : RIVAL_SPEED_FACTOR);
            rival.start(Action.WALK);
            return;
        }

        if (rival.aiCooldown <= 0) {
            rival.start(random.nextDouble() < 0.68 ? Action.JAB : Action.CROSS);
            rival.aiCooldown = RIVAL_ATTACK_COOLDOWN_BASE + random.nextDouble() * RIVAL_ATTACK_COOLDOWN_RANGE;
        } else {
            rival.start(Action.IDLE);
        }
    }

    private void resolveAttack(Fighter attacker, Fighter defender) {
        if (!attacker.isAttacking() || attacker.attackLanded || defender.health <= 0) {
            return;
        }

        double hitMoment = attacker.action.duration * 0.42;
        double range = attackRange(attacker.action);
        if (attacker.actionElapsed >= hitMoment && Math.abs(attacker.x - defender.x) <= range) {
            int damage = attackDamage(attacker.action);
            if (defender.action == Action.BLOCK) {
                damage = Math.max(2, damage / 4);
            } else {
                defender.start(Action.HIT);
            }

            defender.health = Math.max(0, defender.health - damage);
            if (defender.health <= 0) {
                defender.start(Action.DOWN);
            }
            attacker.attackLanded = true;
        }
    }

    private double attackRange(Action action) {
        return switch (action) {
            case JAB -> 185;
            case CROSS -> 215;
            case HOOK -> 165;
            case UPPERCUT -> 145;
            default -> 0;
        };
    }

    private int attackDamage(Action action) {
        return switch (action) {
            case JAB -> 10;
            case CROSS -> 17;
            case HOOK -> 20;
            case UPPERCUT -> 24;
            default -> 0;
        };
    }

    private void keepInsideRing() {
        player.x = clamp(player.x, RING_LEFT + 70, RING_RIGHT - 70);
        rival.x = clamp(rival.x, RING_LEFT + 70, RING_RIGHT - 70);

        double minimumDistance = 86;
        double distance = rival.x - player.x;
        if (distance < minimumDistance) {
            double correction = (minimumDistance - distance) / 2;
            player.x -= correction;
            rival.x += correction;
        }
    }

    private void render() {
        drawArena();
        drawHud();
        player.draw(gc, playerSpriteSheet);
        rival.draw(gc, rivalSpriteSheet);

        if (fightOver) {
            drawEndBanner();
        }
    }

    private void drawArena() {
        if (arenaBackground != null && !arenaBackground.isError()) {
            drawCoverImage(arenaBackground);
            return;
        }

        gc.setFill(Color.rgb(10, 12, 16));
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        gc.setFill(Color.rgb(22, 24, 31));
        for (int i = 0; i < 28; i++) {
            double x = 34 + i * 34;
            double h = 28 + (i % 5) * 9;
            gc.fillRoundRect(x, 104 - h, 18, h, 5, 5);
        }

        gc.setFill(Color.rgb(235, 52, 58, 0.22));
        gc.fillOval(85, 40, 180, 62);
        gc.setFill(Color.rgb(55, 151, 224, 0.22));
        gc.fillOval(690, 38, 190, 64);

        gc.setFill(Color.rgb(38, 45, 53));
        gc.fillPolygon(
                new double[]{95, 865, 805, 155},
                new double[]{480, 480, 305, 305},
                4
        );

        gc.setStroke(Color.rgb(218, 232, 244));
        gc.setLineWidth(5);
        gc.strokePolygon(
                new double[]{95, 865, 805, 155},
                new double[]{480, 480, 305, 305},
                4
        );

        gc.setStroke(Color.rgb(211, 55, 62));
        gc.setLineWidth(4);
        gc.strokeLine(130, 350, 830, 350);
        gc.strokeLine(112, 392, 848, 392);
        gc.strokeLine(98, 435, 862, 435);

        gc.setStroke(Color.rgb(230, 230, 230, 0.22));
        gc.setLineWidth(2);
        gc.strokeLine(480, 315, 480, 474);
        gc.strokeOval(405, 355, 150, 64);
    }

    private void drawCoverImage(Image image) {
        double sourceWidth = image.getWidth();
        double sourceHeight = image.getHeight();
        double scale = Math.max(WIDTH / sourceWidth, HEIGHT / sourceHeight);
        double drawWidth = sourceWidth * scale;
        double drawHeight = sourceHeight * scale;
        double drawX = (WIDTH - drawWidth) / 2;
        double drawY = (HEIGHT - drawHeight) / 2;

        gc.drawImage(image, drawX, drawY, drawWidth, drawHeight);
    }

    private void drawHud() {
        drawHealthBar(44, 28, 340, player.health, Color.rgb(223, 47, 58));
        drawHealthBar(WIDTH - 384, 28, 340, rival.health, Color.rgb(55, 136, 228));

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 30));
        String timer = String.format("%02d", (int) Math.ceil(roundTime));
        gc.fillText(timer, WIDTH / 2 - 18, 54);

        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
        gc.fillText("PLAYER", 44, 22);
        gc.fillText("RIVAL", WIDTH - 108, 22);
    }

    private void drawHealthBar(double x, double y, double width, int health, Color color) {
        gc.setFill(Color.rgb(7, 8, 10, 0.88));
        gc.fillRoundRect(x - 4, y - 4, width + 8, 25, 7, 7);
        gc.setFill(Color.rgb(63, 65, 72));
        gc.fillRoundRect(x, y, width, 17, 5, 5);
        gc.setFill(color);
        gc.fillRoundRect(x, y, width * health / 100.0, 17, 5, 5);
    }

    private void drawEndBanner() {
        gc.setFill(Color.rgb(0, 0, 0, 0.62));
        gc.fillRect(0, 0, WIDTH, HEIGHT);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, 58));

        String message;
        if (player.health == rival.health) {
            message = "EMPATE";
        } else {
            message = player.health > rival.health ? "VITORIA" : "NOCAUTE";
        }
        double textWidth = message.length() * 35;
        gc.fillText(message, WIDTH / 2 - textWidth / 2, HEIGHT / 2);
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static void main(String[] args) {
        launch(args);
    }

    private enum Action {
        IDLE(0, true, false),
        WALK(0, true, false),
        BLOCK(0.32, false, false),
        JAB(0.33, false, true),
        CROSS(0.46, false, true),
        HOOK(0.52, false, true),
        UPPERCUT(0.56, false, true),
        HIT(0.28, false, false),
        DOWN(0.90, false, false);

        private final double duration;
        private final boolean looping;
        private final boolean attack;

        Action(double duration, boolean looping, boolean attack) {
            this.duration = duration;
            this.looping = looping;
            this.attack = attack;
        }
    }

    private record SpriteFrame(int x, int y, int width, int height) {
    }

    private static final class Fighter {
        private static final Map<Action, SpriteFrame[]> FRAMES = createFrames();
        private static final double FRAME_TIME = 0.115;

        private double x;
        private final boolean facingRight;
        private final double attackSpeed;
        private final double speed = 230;
        private int health = 100;
        private Action action = Action.IDLE;
        private double actionElapsed;
        private double animationElapsed;
        private double aiCooldown;
        private boolean attackLanded;

        private Fighter(double x, boolean facingRight, double attackSpeed) {
            this.x = x;
            this.facingRight = facingRight;
            this.attackSpeed = attackSpeed;
        }

        private static Map<Action, SpriteFrame[]> createFrames() {
            Map<Action, SpriteFrame[]> frames = new EnumMap<>(Action.class);
            frames.put(Action.IDLE, new SpriteFrame[]{
                    new SpriteFrame(690, 109, 88, 123),
                    new SpriteFrame(973, 108, 82, 124),
                    new SpriteFrame(1105, 111, 102, 120),
                    new SpriteFrame(824, 276, 79, 118)
            });
            frames.put(Action.WALK, new SpriteFrame[]{
                    new SpriteFrame(523, 570, 100, 115),
                    new SpriteFrame(614, 570, 78, 115),
                    new SpriteFrame(699, 570, 108, 115),
                    new SpriteFrame(854, 571, 86, 114),
                    new SpriteFrame(938, 570, 79, 115),
                    new SpriteFrame(1023, 570, 108, 115),
                    new SpriteFrame(1147, 572, 77, 112)
            });
            frames.put(Action.BLOCK, new SpriteFrame[]{
                    new SpriteFrame(1310, 112, 60, 119),
                    new SpriteFrame(1349, 272, 67, 121)
            });
            frames.put(Action.JAB, new SpriteFrame[]{
                    new SpriteFrame(690, 109, 88, 123),
                    new SpriteFrame(533, 109, 121, 122),
                    new SpriteFrame(527, 276, 117, 116)
            });
            frames.put(Action.CROSS, new SpriteFrame[]{
                    new SpriteFrame(824, 276, 79, 118),
                    new SpriteFrame(913, 274, 106, 119),
                    new SpriteFrame(1140, 275, 94, 118),
                    new SpriteFrame(678, 274, 116, 120)
            });
            frames.put(Action.HOOK, new SpriteFrame[]{
                    new SpriteFrame(870, 411, 78, 131),
                    new SpriteFrame(1028, 713, 78, 118),
                    new SpriteFrame(1118, 698, 87, 135)
            });
            frames.put(Action.UPPERCUT, new SpriteFrame[]{
                    new SpriteFrame(781, 427, 80, 115),
                    new SpriteFrame(867, 718, 93, 115),
                    new SpriteFrame(1099, 859, 85, 121)
            });
            frames.put(Action.HIT, new SpriteFrame[]{
                    new SpriteFrame(1265, 442, 69, 110),
                    new SpriteFrame(1344, 439, 65, 113)
            });
            frames.put(Action.DOWN, new SpriteFrame[]{
                    new SpriteFrame(1304, 685, 70, 87),
                    new SpriteFrame(1282, 780, 113, 63),
                    new SpriteFrame(1280, 862, 119, 55),
                    new SpriteFrame(1279, 954, 120, 37)
            });
            return frames;
        }

        private void start(Action nextAction) {
            if (health <= 0 && action == Action.DOWN) {
                return;
            }
            if (nextAction == Action.DOWN) {
                setAction(Action.DOWN);
                return;
            }
            if (isLocked() && action != nextAction) {
                return;
            }
            if (action == nextAction) {
                return;
            }
            setAction(nextAction);
        }

        private void setAction(Action nextAction) {
            action = nextAction;
            actionElapsed = 0;
            animationElapsed = 0;
            attackLanded = false;
        }

        private void update(double delta) {
            double actionDelta = action.attack ? delta * attackSpeed : delta;
            animationElapsed += actionDelta;
            if (!action.looping) {
                actionElapsed += actionDelta;
                if (action != Action.DOWN && actionElapsed >= action.duration) {
                    setAction(Action.IDLE);
                }
            }
        }

        private void draw(GraphicsContext gc, Image spriteSheet) {
            if (spriteSheet == null || spriteSheet.isError()) {
                drawFallback(gc);
                return;
            }

            SpriteFrame frame = currentFrame();
            double width = frame.width * FIGHTER_SCALE;
            double height = frame.height * FIGHTER_SCALE;
            double drawY = GROUND_Y - height;

            gc.save();
            if (facingRight) {
                gc.drawImage(spriteSheet, frame.x, frame.y, frame.width, frame.height,
                        x - width / 2, drawY, width, height);
            } else {
                gc.translate(x, 0);
                gc.scale(-1, 1);
                gc.drawImage(spriteSheet, frame.x, frame.y, frame.width, frame.height,
                        -width / 2, drawY, width, height);
            }
            gc.restore();
        }

        private void drawFallback(GraphicsContext gc) {
            double direction = facingRight ? 1 : -1;
            double bob = action == Action.WALK ? Math.sin(animationElapsed * 16) * 4 : 0;
            double baseY = GROUND_Y + bob;
            Color bodyColor = facingRight ? Color.rgb(220, 48, 58) : Color.rgb(55, 136, 228);
            Color gloveColor = action == Action.BLOCK ? Color.rgb(245, 220, 84) : Color.WHITE;

            gc.save();
            gc.setLineWidth(10);
            gc.setStroke(Color.rgb(38, 24, 18));
            gc.strokeLine(x - 20, baseY - 84, x - 34, baseY - 22);
            gc.strokeLine(x + 20, baseY - 84, x + 34, baseY - 22);

            gc.setStroke(bodyColor);
            gc.strokeLine(x, baseY - 142, x, baseY - 68);
            gc.strokeLine(x, baseY - 68, x - 34, baseY - 2);
            gc.strokeLine(x, baseY - 68, x + 34, baseY - 2);

            double leadGloveX = x + direction * attackReach();
            double guardGloveX = x - direction * 28;
            double gloveY = baseY - 120;
            if (action == Action.BLOCK) {
                leadGloveX = x + direction * 18;
                guardGloveX = x - direction * 2;
                gloveY = baseY - 138;
            } else if (action == Action.HIT) {
                leadGloveX = x + direction * 34;
                guardGloveX = x - direction * 18;
                gloveY = baseY - 104;
            } else if (action == Action.DOWN) {
                drawFallbackDown(gc, bodyColor, gloveColor, direction, baseY);
                gc.restore();
                return;
            }

            gc.setStroke(bodyColor);
            gc.strokeLine(x, baseY - 124, leadGloveX - direction * 8, gloveY);
            gc.strokeLine(x, baseY - 118, guardGloveX, baseY - 118);

            gc.setFill(Color.rgb(232, 184, 132));
            gc.fillOval(x - 24, baseY - 190, 48, 52);
            gc.setFill(gloveColor);
            gc.fillOval(leadGloveX - 18, gloveY - 17, 36, 34);
            gc.fillOval(guardGloveX - 18, baseY - 134, 36, 34);
            gc.restore();
        }

        private void drawFallbackDown(GraphicsContext gc, Color bodyColor, Color gloveColor, double direction, double baseY) {
            gc.setStroke(bodyColor);
            gc.strokeLine(x - 62, baseY - 22, x + 42, baseY - 36);
            gc.strokeLine(x - 4, baseY - 28, x - 46, baseY - 2);
            gc.strokeLine(x + 16, baseY - 30, x + 62, baseY - 4);
            gc.setFill(Color.rgb(232, 184, 132));
            gc.fillOval(x + direction * 42 - 22, baseY - 62, 44, 38);
            gc.setFill(gloveColor);
            gc.fillOval(x - 78, baseY - 38, 34, 30);
            gc.fillOval(x + 58, baseY - 42, 34, 30);
        }

        private double attackReach() {
            return switch (action) {
                case JAB -> 82;
                case CROSS -> 104;
                case HOOK -> 68;
                case UPPERCUT -> 54;
                default -> 42;
            };
        }

        private SpriteFrame currentFrame() {
            SpriteFrame[] frames = FRAMES.get(action);
            if (action.looping) {
                return frames[(int) (animationElapsed / FRAME_TIME) % frames.length];
            }
            double progress = action.duration == 0 ? 1 : actionElapsed / action.duration;
            int index = Math.min(frames.length - 1, (int) (progress * frames.length));
            return frames[index];
        }

        private boolean isAttacking() {
            return action.attack;
        }

        private boolean isLocked() {
            return action.attack || action == Action.HIT || action == Action.DOWN;
        }
    }
}
