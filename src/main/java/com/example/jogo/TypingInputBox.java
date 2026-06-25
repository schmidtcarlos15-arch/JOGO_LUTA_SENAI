package com.example.jogo;

import javafx.scene.effect.DropShadow;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

final class TypingInputBox extends StackPane {
    private static final String FONT_RESOURCE_PATH = "/com/example/jogo/assets/PressStart2P-Regular.ttf";
    private static final double INPUT_WIDTH = 560;
    private static final double INPUT_HEIGHT = 58;
    private static final double FONT_SIZE = 17;
    private static final int MAX_INPUT_LENGTH = 22;

    private final StringBuilder typedText = new StringBuilder();
    private final Text placeholderText;
    private final Text inputText;

    TypingInputBox() {
        setMinSize(INPUT_WIDTH, INPUT_HEIGHT);
        setPrefSize(INPUT_WIDTH, INPUT_HEIGHT);
        setMaxSize(INPUT_WIDTH, INPUT_HEIGHT);
        setFocusTraversable(true);
        setPickOnBounds(true);

        Rectangle background = new Rectangle(INPUT_WIDTH, INPUT_HEIGHT);
        background.setFill(Color.rgb(8, 24, 58, 0.78));
        background.setStroke(Color.web("#ffe44d"));
        background.setStrokeWidth(3);
        background.setEffect(new DropShadow(12, Color.rgb(255, 216, 74, 0.42)));

        Font pixelFont = loadPixelFont(FONT_SIZE);

        placeholderText = new Text();
        placeholderText.setFont(pixelFont);
        placeholderText.setFill(Color.rgb(255, 228, 77, 0.55));
        placeholderText.setMouseTransparent(true);
        StackPane.setAlignment(placeholderText, Pos.CENTER_LEFT);
        StackPane.setMargin(placeholderText, new Insets(0, 0, 0, 24));

        inputText = new Text();
        inputText.setFont(pixelFont);
        inputText.setFill(Color.WHITE);
        inputText.setStroke(Color.BLACK);
        inputText.setStrokeWidth(1.2);
        inputText.setMouseTransparent(true);
        StackPane.setAlignment(inputText, Pos.CENTER_LEFT);
        StackPane.setMargin(inputText, new Insets(0, 0, 0, 24));

        getChildren().addAll(background, placeholderText, inputText);
        updateTextVisibility();
    }

    boolean handleKeyPressed(KeyEvent event) {
        if (!isVisible()) {
            return false;
        }

        KeyCode code = event.getCode();
        if (code == KeyCode.ESCAPE) {
            return false;
        }

        if (code == KeyCode.BACK_SPACE) {
            removeLastCharacter();
            event.consume();
            return true;
        }

        if (code == KeyCode.ENTER) {
            event.consume();
            return true;
        }

        String typed = event.getText();
        if (typed == null || typed.isBlank()) {
            return false;
        }

        char character = typed.charAt(0);
        if (!Character.isLetter(character)) {
            return false;
        }

        if (typedText.length() >= MAX_INPUT_LENGTH) {
            event.consume();
            return true;
        }

        typedText.append(typed.toUpperCase(Locale.ROOT));
        updateTextVisibility();
        event.consume();
        return true;
    }

    void setPlaceholder(String placeholder) {
        placeholderText.setText(placeholder);
        updateTextVisibility();
    }

    void clear() {
        typedText.setLength(0);
        updateTextVisibility();
    }

    String getTypedText() {
        return typedText.toString();
    }

    private void removeLastCharacter() {
        if (!typedText.isEmpty()) {
            typedText.deleteCharAt(typedText.length() - 1);
            updateTextVisibility();
        }
    }

    private void updateTextVisibility() {
        inputText.setText(typedText.toString());
        boolean empty = typedText.isEmpty();
        placeholderText.setVisible(empty);
        inputText.setVisible(!empty);
    }

    private Font loadPixelFont(double size) {
        try (InputStream stream = TypingInputBox.class.getResourceAsStream(FONT_RESOURCE_PATH)) {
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
}
