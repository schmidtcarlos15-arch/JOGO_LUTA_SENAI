package com.example.jogo;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.prefs.Preferences;

public class HelloApplication extends Application {

    private static final double WINDOW_WIDTH = 1408;
    private static final double WINDOW_HEIGHT = 768;
    private static final double MAIN_MENU_TOP_OFFSET = -70;
    private static final double MAIN_MENU_VERTICAL_SHIFT = 34;
    private static final double DIFFICULTY_CARD_WIDTH = 380;
    private static final double DIFFICULTY_CARD_HEIGHT = 240;
    private static final String MAIN_MENU_BACKGROUND = "/com/example/jogo/assets/menu-main-reference.png";
    private static final String SECONDARY_BACKGROUND = "/com/example/jogo/assets/background_ring.png";
    private static final String MENU_MUSIC_KEY = "menu";
    private static final String MENU_MUSIC_RESOURCE = "/com/example/jogo/assets/audio/menu-theme.mp3";
    private static final String PREF_MUSIC_VOLUME = "musicVolume";
    private static final double MAIN_MENU_FONT_SIZE = 32;
    private static final double MAIN_MENU_SPACING = 14;
    private static final double MENU_TEXT_PADDING_X = 30;
    private static final double MENU_TEXT_PADDING_Y = 16;
    private static final double MENU_GLOVE_OFFSET_X = 18;
    private static final double MENU_GLOVE_FRAME_GAP = 8;
    private static final double MENU_GLOVE_WIDTH = 64;
    private static final double MENU_GLOVE_HEIGHT = 48;
    private static final String FONT_RESOURCE_PATH = "/com/example/jogo/assets/PressStart2P-Regular.ttf";
    private static final String MENU_GLOVE_RESOURCE_PATH = "/com/example/jogo/assets/luva_2d-removebg-preview.png";
    private static final Language DEFAULT_LANGUAGE = Language.ENGLISH;
    private static final Language[] OPTION_LANGUAGES = {Language.PORTUGUESE, Language.SPANISH, Language.ENGLISH};
    private static final String[] OPTION_LANGUAGE_KEYS = {"LANGUAGE_PORTUGUESE", "LANGUAGE_SPANISH", "LANGUAGE_ENGLISH"};
    private static final int MAX_VOLUME = 10;
    private static final double OPTIONS_PANEL_WIDTH = 1010;
    private static final double OPTIONS_PANEL_HEIGHT = 584;
    private static final double OPTIONS_ROW_WIDTH = 820;
    private static final double OPTIONS_INFO_GLOVE_WIDTH = 58;
    private static final double OPTIONS_INFO_GLOVE_HEIGHT = 44;
    private static final double OPTIONS_INFO_PADDING_X = 36;
    private static final double OPTIONS_INFO_PADDING_Y = 10;
    private static final double OPTIONS_INFO_GAP = 22;
    private static final double DIFFICULTY_DESCRIPTION_FONT_SIZE = 13;
    private static final double DIFFICULTY_DESCRIPTION_MIN_FONT_SIZE = 10;
    private static final double DIFFICULTY_DESCRIPTION_MAX_HEIGHT = 104;
    private static final Color MENU_YELLOW = Color.web("#ffd84a");
    private static final Color MENU_SELECTED_YELLOW = Color.web("#ffe44d");
    private static final Color SCREEN_BLUE_OVERLAY = Color.rgb(30, 95, 190, 0.24);
    private static final Color PANEL_DARK_BLUE = Color.rgb(15, 35, 90, 0.85);
    private static final Color CARD_DARK_BLUE = Color.rgb(15, 35, 90, 0.75);
    private static final Color ROW_DARK_BLUE = Color.rgb(12, 30, 78, 0.84);
    private static final Color BUTTON_DARK_BLUE = Color.rgb(8, 24, 58, 0.92);
    private static final Color FOOTER_DARK_BLUE = Color.rgb(8, 22, 58, 0.88);
    private static final Color BLUE_STROKE = Color.rgb(90, 180, 255);
    private static final Color DIM_BLUE_STROKE = Color.rgb(90, 180, 255, 0.55);
    private static final Map<Language, Map<String, String>> TRANSLATIONS = criarTraducoes();

    private static Map<Language, Map<String, String>> criarTraducoes() {
        Map<Language, Map<String, String>> translations = new EnumMap<>(Language.class);

        translations.put(Language.PORTUGUESE, Map.ofEntries(
                Map.entry("START", "INICIAR"),
                Map.entry("OPTIONS", "OP\u00c7\u00d5ES"),
                Map.entry("EXIT", "SAIR"),
                Map.entry("LANGUAGE", "IDIOMA"),
                Map.entry("VOLUME", "VOLUME"),
                Map.entry("GAMEPLAY", "JOGABILIDADE"),
                Map.entry("MUSIC", "M\u00daSICA"),
                Map.entry("SFX", "EFEITOS"),
                Map.entry("TUTORIAL", "TUTORIAL"),
                Map.entry("OPTIONS_INFO_MESSAGE", "Ajuste as configura\u00e7\u00f5es como preferir."),
                Map.entry("BACK", "VOLTAR"),
                Map.entry("DEFAULTS", "PADR\u00c3O"),
                Map.entry("EASY", "F\u00c1CIL"),
                Map.entry("MEDIUM", "M\u00c9DIO"),
                Map.entry("HARD", "DIF\u00cdCIL"),
                Map.entry("ON", "ON"),
                Map.entry("OFF", "OFF"),
                Map.entry("LANGUAGE_PORTUGUESE", "PORTUGU\u00caS"),
                Map.entry("LANGUAGE_SPANISH", "ESPA\u00d1OL"),
                Map.entry("LANGUAGE_ENGLISH", "ENGLISH"),
                Map.entry("GAME_SCREEN_COMING_SOON", "TELA DO JOGO EM BREVE"),
                Map.entry("TYPE_MOVE_PLACEHOLDER", "DIGITE O GOLPE"),
                Map.entry("EASY_DESCRIPTION", "* HP maior\n* Menos dano recebido\n* Menos frases na tela\n* Frases aparecem mais lentamente"),
                Map.entry("MEDIUM_DESCRIPTION", "* HP equilibrado\n* Dano normal recebido\n* Quantidade moderada de frases\n* Frases aparecem em velocidade normal"),
                Map.entry("HARD_DESCRIPTION", "* HP reduzido\n* Mais dano recebido\n* Muitas frases na tela\n* Frases aparecem rapidamente")
        ));

        translations.put(Language.SPANISH, Map.ofEntries(
                Map.entry("START", "INICIAR"),
                Map.entry("OPTIONS", "OPCIONES"),
                Map.entry("EXIT", "SALIR"),
                Map.entry("LANGUAGE", "IDIOMA"),
                Map.entry("VOLUME", "VOLUMEN"),
                Map.entry("GAMEPLAY", "JUGABILIDAD"),
                Map.entry("MUSIC", "M\u00daSICA"),
                Map.entry("SFX", "EFECTOS"),
                Map.entry("TUTORIAL", "TUTORIAL"),
                Map.entry("OPTIONS_INFO_MESSAGE", "Ajusta la configuraci\u00f3n como prefieras."),
                Map.entry("BACK", "VOLVER"),
                Map.entry("DEFAULTS", "PREDETERMINADO"),
                Map.entry("EASY", "F\u00c1CIL"),
                Map.entry("MEDIUM", "MEDIO"),
                Map.entry("HARD", "DIF\u00cdCIL"),
                Map.entry("ON", "ON"),
                Map.entry("OFF", "OFF"),
                Map.entry("LANGUAGE_PORTUGUESE", "PORTUGU\u00caS"),
                Map.entry("LANGUAGE_SPANISH", "ESPA\u00d1OL"),
                Map.entry("LANGUAGE_ENGLISH", "ENGLISH"),
                Map.entry("GAME_SCREEN_COMING_SOON", "PANTALLA DEL JUEGO PR\u00d3XIMAMENTE"),
                Map.entry("TYPE_MOVE_PLACEHOLDER", "ESCRIBE EL GOLPE"),
                Map.entry("EASY_DESCRIPTION", "* M\u00e1s HP\n* Menos da\u00f1o recibido\n* Menos frases en pantalla\n* Las frases aparecen m\u00e1s lentamente"),
                Map.entry("MEDIUM_DESCRIPTION", "* HP equilibrado\n* Da\u00f1o normal recibido\n* Cantidad moderada de frases\n* Las frases aparecen a velocidad normal"),
                Map.entry("HARD_DESCRIPTION", "* HP reducido\n* M\u00e1s da\u00f1o recibido\n* Muchas frases en pantalla\n* Las frases aparecen r\u00e1pidamente")
        ));

        translations.put(Language.ENGLISH, Map.ofEntries(
                Map.entry("START", "START"),
                Map.entry("OPTIONS", "OPTIONS"),
                Map.entry("EXIT", "EXIT"),
                Map.entry("LANGUAGE", "LANGUAGE"),
                Map.entry("VOLUME", "VOLUME"),
                Map.entry("GAMEPLAY", "GAMEPLAY"),
                Map.entry("MUSIC", "MUSIC"),
                Map.entry("SFX", "SFX"),
                Map.entry("TUTORIAL", "TUTORIAL"),
                Map.entry("OPTIONS_INFO_MESSAGE", "Adjust the settings as you prefer."),
                Map.entry("BACK", "BACK"),
                Map.entry("DEFAULTS", "DEFAULTS"),
                Map.entry("EASY", "EASY"),
                Map.entry("MEDIUM", "MEDIUM"),
                Map.entry("HARD", "DIFFICULT"),
                Map.entry("ON", "ON"),
                Map.entry("OFF", "OFF"),
                Map.entry("LANGUAGE_PORTUGUESE", "PORTUGU\u00caS"),
                Map.entry("LANGUAGE_SPANISH", "ESPA\u00d1OL"),
                Map.entry("LANGUAGE_ENGLISH", "ENGLISH"),
                Map.entry("GAME_SCREEN_COMING_SOON", "GAME SCREEN COMING SOON"),
                Map.entry("TYPE_MOVE_PLACEHOLDER", "TYPE THE MOVE"),
                Map.entry("EASY_DESCRIPTION", "* Higher HP\n* Less damage received\n* Fewer phrases on screen\n* Phrases appear more slowly"),
                Map.entry("MEDIUM_DESCRIPTION", "* Balanced HP\n* Normal damage received\n* Moderate amount of phrases\n* Phrases appear at normal speed"),
                Map.entry("HARD_DESCRIPTION", "* Reduced HP\n* More damage received\n* Many phrases on screen\n* Phrases appear quickly")
        ));

        return translations;
    }

    private StackPane root;
    private ImageView backgroundView;
    private Image menuGloveImage;

    private StackPane mainMenuLayer;
    private VBox mainMenuBox;
    private ImageView mainMenuGlove;
    private final List<MenuOption> mainOptions = new ArrayList<>();
    private final List<LocalizedText> localizedTexts = new ArrayList<>();
    private int selectedIndex = 0;
    private java.net.URL menuFontUrl;
    private String menuFontFamily = "Press Start 2P";

    private StackPane difficultyLayer;
    private final List<DifficultyCard> difficultyCards = new ArrayList<>();
    private int selectedDifficultyIndex = 0;
    private StackPane optionsLayer;
    private final List<OptionRow> optionRows = new ArrayList<>();
    private final List<Rectangle> languageChoiceFrames = new ArrayList<>();
    private final List<Text> languageChoiceTexts = new ArrayList<>();
    private final List<Rectangle> musicVolumeBars = new ArrayList<>();
    private final List<Rectangle> sfxVolumeBars = new ArrayList<>();
    private final AudioManager audioManager = new AudioManager();
    private final Preferences preferences = Preferences.userNodeForPackage(HelloApplication.class);
    private StepButton musicDecreaseButton;
    private StepButton musicIncreaseButton;
    private StepButton sfxDecreaseButton;
    private StepButton sfxIncreaseButton;
    private Rectangle tutorialOnFrame;
    private Rectangle tutorialOffFrame;
    private Text tutorialOnText;
    private Text tutorialOffText;
    private int selectedOptionIndex = 0;
    private Language currentLanguage = DEFAULT_LANGUAGE;
    private int selectedLanguageIndex = getLanguageIndex(DEFAULT_LANGUAGE);
    private int selectedMusicVolumeButton = 0;
    private int selectedSfxVolumeButton = 0;
    private int musicVolume = 8;
    private int sfxVolume = 8;
    private boolean tutorialEnabled = true;
    private StackPane gamePlaceholderLayer;
    private FightGameView fightGameView;
    private Screen currentScreen = Screen.MAIN_MENU;

    private enum Screen {
        MAIN_MENU,
        DIFFICULTY,
        OPTIONS,
        GAME_PLACEHOLDER
    }

    private enum Language {
        PORTUGUESE,
        SPANISH,
        ENGLISH
    }

    private static int getLanguageIndex(Language language) {
        for (int i = 0; i < OPTION_LANGUAGES.length; i++) {
            if (OPTION_LANGUAGES[i] == language) {
                return i;
            }
        }

        return 0;
    }

    private static String getText(Language language, String key) {
        Map<String, String> languageTexts = TRANSLATIONS.get(language);
        if (languageTexts != null && languageTexts.containsKey(key)) {
            return languageTexts.get(key);
        }

        Map<String, String> englishTexts = TRANSLATIONS.get(Language.ENGLISH);
        if (englishTexts != null && englishTexts.containsKey(key)) {
            return englishTexts.get(key);
        }

        return key;
    }

    private String getText(String key) {
        return getText(currentLanguage, key);
    }

    @Override
    public void start(Stage primaryStage) {
        root = new StackPane();

        carregarFonte();
        aplicarEstiloBase();
        carregarLuvaMenu();
        carregarConfiguracoesSalvas();
        inicializarAudio();
        carregarImagemFundo(MAIN_MENU_BACKGROUND);
        criarMenuPrincipal();
        criarTelaDificuldade();
        criarTelaOpcoes();
        criarTelaJogoPlaceholder();
        mostrarMenuPrincipal();

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.setOnKeyPressed(this::handleKeyPress);
        scene.setOnKeyReleased(this::handleKeyRelease);
        scene.setOnMouseMoved(e -> handleMouseMove(e.getSceneX(), e.getSceneY()));
        scene.setOnMouseDragged(e -> handleMouseMove(e.getSceneX(), e.getSceneY()));
        scene.setOnMouseClicked(e -> {
            if (currentScreen != Screen.GAME_PLACEHOLDER) {
                root.requestFocus();
            }
        });

        java.net.URL cssUrl = getClass().getResource("/com/example/jogo/menu.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        primaryStage.setTitle("Box Digitor");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.setOnCloseRequest(event -> audioManager.dispose());
        primaryStage.show();

        Platform.runLater(() -> {
            root.requestFocus();
            atualizarMenuPrincipal();
            atualizarTelaDificuldade();
            atualizarTelaOpcoes();
        });
    }

    private void carregarFonte() {
        menuFontUrl = getClass().getResource(FONT_RESOURCE_PATH);
        if (menuFontUrl == null) {
            System.out.println("Arquivo de fonte nao encontrado: " + FONT_RESOURCE_PATH);
            return;
        }

        Font loadedFont = Font.loadFont(menuFontUrl.toExternalForm(), 12);
        if (loadedFont != null) {
            menuFontFamily = loadedFont.getFamily();
        } else {
            System.out.println("Nao foi possivel carregar a fonte: " + FONT_RESOURCE_PATH);
        }
    }

    private void carregarConfiguracoesSalvas() {
        musicVolume = limitarVolume(preferences.getInt(PREF_MUSIC_VOLUME, musicVolume));
    }

    private void inicializarAudio() {
        audioManager.setMusicVolume(volumeNormalizado(musicVolume));
        audioManager.loadMusic(MENU_MUSIC_KEY, MENU_MUSIC_RESOURCE);
    }

    private void tocarMusicaMenu() {
        audioManager.playMusic(MENU_MUSIC_KEY);
    }

    private void aplicarVolumeMusica() {
        musicVolume = limitarVolume(musicVolume);
        preferences.putInt(PREF_MUSIC_VOLUME, musicVolume);
        audioManager.setMusicVolume(volumeNormalizado(musicVolume));
    }

    private double volumeNormalizado(int volume) {
        return limitarVolume(volume) / (double) MAX_VOLUME;
    }

    private void aplicarEstiloBase() {
        root.setStyle("-fx-background-color: black; -fx-font-family: '" + menuFontFamily.replace("'", "\\'") + "';");
    }

    private Font fonteMenu(double fontSize) {
        if (menuFontUrl != null) {
            Font font = Font.loadFont(menuFontUrl.toExternalForm(), fontSize);
            if (font != null) {
                return font;
            }
        }

        return Font.font(menuFontFamily, fontSize);
    }

    private void carregarLuvaMenu() {
        menuGloveImage = carregarImagemLuva(MENU_GLOVE_RESOURCE_PATH);
    }

    private Image carregarImagemLuva(String resourcePath) {
        System.out.println("[MenuLuva] arquivo=" + resourcePath);
        try (InputStream gloveStream = getClass().getResourceAsStream(resourcePath)) {
            if (gloveStream == null) {
                System.out.println("[MenuLuva] carregou=false");
                System.out.println("[MenuLuva] recurso nao encontrado");
                return null;
            }

            Image image = new Image(gloveStream);
            System.out.println("[MenuLuva] carregou=" + !image.isError());
            System.out.println("[MenuLuva] larguraImagem=" + image.getWidth());
            System.out.println("[MenuLuva] alturaImagem=" + image.getHeight());
            if (image.isError()) {
                System.out.println("[MenuLuva] erro=" + image.getException());
                return null;
            }
            return image;
        } catch (IOException exception) {
            System.out.println("[MenuLuva] carregou=false");
            System.out.println("[MenuLuva] erro ao ler recurso=" + exception.getMessage());
            return null;
        }
    }

    private void carregarImagemFundo(String resourcePath) {
        java.net.URL imageUrl = getClass().getResource(resourcePath);
        if (imageUrl == null) {
            return;
        }

        Image image = new Image(imageUrl.toExternalForm());
        if (backgroundView == null) {
            backgroundView = new ImageView(image);
            backgroundView.setFitWidth(WINDOW_WIDTH);
            backgroundView.setFitHeight(WINDOW_HEIGHT);
            backgroundView.setPreserveRatio(false);
            backgroundView.setSmooth(false);
            backgroundView.setMouseTransparent(true);
            root.getChildren().add(backgroundView);
        } else {
            backgroundView.setImage(image);
        }
    }

    private void criarMenuPrincipal() {
        mainMenuLayer = new StackPane();
        mainMenuLayer.setPickOnBounds(false);
        mainMenuLayer.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        mainMenuBox = new VBox(MAIN_MENU_SPACING);
        mainMenuBox.setAlignment(Pos.CENTER);
        mainMenuBox.setTranslateY(MAIN_MENU_TOP_OFFSET + MAIN_MENU_VERTICAL_SHIFT);
        mainMenuBox.setPickOnBounds(false);
        StackPane.setAlignment(mainMenuBox, Pos.CENTER);
        mainMenuLayer.getChildren().add(mainMenuBox);

        mainOptions.clear();
        mainOptions.add(criarOpcaoPrincipal(0, "START", this::mostrarTelaDificuldade));
        mainOptions.add(criarOpcaoPrincipal(1, "OPTIONS", this::mostrarTelaOpcoes));
        mainOptions.add(criarOpcaoPrincipal(2, "EXIT", Platform::exit));

        mainMenuBox.getChildren().addAll(
                mainOptions.get(0).root,
                mainOptions.get(1).root,
                mainOptions.get(2).root
        );

        mainMenuGlove = criarLuvaSprite();
        StackPane.setAlignment(mainMenuGlove, Pos.TOP_LEFT);
        mainMenuLayer.getChildren().add(mainMenuGlove);

        root.getChildren().add(mainMenuLayer);
    }

    private MenuOption criarOpcaoPrincipal(int index, String textKey, Runnable acao) {
        String texto = getMenuOptionText(textKey);
        Text measurement = criarTexto(texto, 0, 0, MAIN_MENU_FONT_SIZE, Color.WHITE);
        Bounds textBounds = measurement.getLayoutBounds();
        double textWidth = Math.ceil(textBounds.getWidth());
        double textHeight = Math.ceil(textBounds.getHeight());
        double frameWidth = textWidth + MENU_TEXT_PADDING_X * 2.0;
        double frameHeight = textHeight + MENU_TEXT_PADDING_Y * 2.0;
        double rootWidth = frameWidth + MENU_GLOVE_WIDTH + MENU_GLOVE_OFFSET_X * 3.0;
        double rootHeight = Math.max(frameHeight, MENU_GLOVE_HEIGHT) + 8.0;

        StackPane stack = new StackPane();
        stack.setAlignment(Pos.CENTER);
        stack.setPickOnBounds(true);
        stack.setMinSize(rootWidth, rootHeight);
        stack.setPrefSize(rootWidth, rootHeight);
        stack.setMaxSize(rootWidth, rootHeight);

        Rectangle selectedFrame = criarMenuFrame(frameWidth, frameHeight);
        selectedFrame.setVisible(false);
        stack.getChildren().add(selectedFrame);

        List<Text> textLayers = new ArrayList<>();
        Text shadowTopLeft = criarTexto(texto, -2, -2, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowTopRight = criarTexto(texto, 2, -2, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowBottomLeft = criarTexto(texto, -2, 2, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowBottomRight = criarTexto(texto, 2, 2, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowLeft = criarTexto(texto, -2, 0, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowRight = criarTexto(texto, 2, 0, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowTop = criarTexto(texto, 0, -2, MAIN_MENU_FONT_SIZE, Color.BLACK);
        Text shadowBottom = criarTexto(texto, 0, 2, MAIN_MENU_FONT_SIZE, Color.BLACK);

        textLayers.add(shadowTopLeft);
        textLayers.add(shadowTopRight);
        textLayers.add(shadowBottomLeft);
        textLayers.add(shadowBottomRight);
        textLayers.add(shadowLeft);
        textLayers.add(shadowRight);
        textLayers.add(shadowTop);
        textLayers.add(shadowBottom);
        stack.getChildren().addAll(textLayers);

        Text main = criarTexto(texto, 0, 0, MAIN_MENU_FONT_SIZE, Color.WHITE);
        textLayers.add(main);
        stack.getChildren().add(main);

        stack.setOnMouseClicked(e -> {
            selectedIndex = index;
            atualizarMenuPrincipal();
            acao.run();
        });

        return new MenuOption(index, textKey, stack, main, selectedFrame, textLayers, acao);
    }

    private String getMenuOptionText(String key) {
        return "[" + getText(key) + "]";
    }

    private Rectangle criarMenuFrame(double width, double height) {
        Rectangle frame = new Rectangle(width, height);
        frame.setArcWidth(18);
        frame.setArcHeight(18);
        frame.setFill(Color.rgb(25, 26, 28, 0.82));
        frame.setStroke(Color.web("#ffd84a"));
        frame.setStrokeWidth(4);
        frame.setEffect(new DropShadow(20, Color.rgb(255, 214, 80, 0.68)));
        frame.setMouseTransparent(true);
        return frame;
    }

    private ImageView criarLuvaSprite() {
        ImageView glove = new ImageView();
        if (menuGloveImage != null) {
            glove.setImage(menuGloveImage);
        }
        glove.setFitWidth(MENU_GLOVE_WIDTH);
        glove.setFitHeight(MENU_GLOVE_HEIGHT);
        glove.setPreserveRatio(true);
        glove.setSmooth(false);
        glove.setManaged(false);
        glove.setMouseTransparent(true);
        glove.setVisible(menuGloveImage != null);
        return glove;
    }

    private void criarTelaDificuldade() {
        difficultyLayer = new StackPane();
        difficultyLayer.setPickOnBounds(false);
        difficultyLayer.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        difficultyLayer.setVisible(false);
        difficultyLayer.setManaged(false);

        Rectangle blueOverlay = new Rectangle(WINDOW_WIDTH, WINDOW_HEIGHT);
        blueOverlay.setFill(SCREEN_BLUE_OVERLAY);
        blueOverlay.setMouseTransparent(true);

        VBox content = new VBox(22);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(104, 0, 0, 0));
        content.setPickOnBounds(false);
        content.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        HBox cardsRow = new HBox(22);
        cardsRow.setAlignment(Pos.CENTER);
        cardsRow.setPickOnBounds(false);

        difficultyCards.clear();
        difficultyCards.add(criarDifficultyCard(0, "EASY", 1, "EASY_DESCRIPTION"));
        difficultyCards.add(criarDifficultyCard(1, "MEDIUM", 2, "MEDIUM_DESCRIPTION"));
        difficultyCards.add(criarDifficultyCard(2, "HARD", 3, "HARD_DESCRIPTION"));

        cardsRow.getChildren().addAll(
                difficultyCards.get(0).root,
                difficultyCards.get(1).root,
                difficultyCards.get(2).root
        );

        content.getChildren().add(cardsRow);
        StackPane.setAlignment(content, Pos.TOP_CENTER);
        StackPane.setMargin(content, new Insets(104, 0, 0, 0));

        StackPane footer = criarDifficultyFooter();
        StackPane.setAlignment(footer, Pos.BOTTOM_CENTER);
        StackPane.setMargin(footer, new Insets(0, 0, 34, 0));

        difficultyLayer.getChildren().addAll(blueOverlay, content, footer);
        root.getChildren().add(difficultyLayer);
    }

    private void criarTelaOpcoes() {
        optionsLayer = new StackPane();
        optionsLayer.setPickOnBounds(false);
        optionsLayer.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        optionsLayer.setVisible(false);
        optionsLayer.setManaged(false);

        Rectangle blueOverlay = new Rectangle(WINDOW_WIDTH, WINDOW_HEIGHT);
        blueOverlay.setFill(SCREEN_BLUE_OVERLAY);
        blueOverlay.setMouseTransparent(true);

        VBox page = new VBox(16);
        page.setAlignment(Pos.CENTER);
        page.setPickOnBounds(false);
        page.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        page.setTranslateY(-2);

        Text title = criarTextoLocalizado("OPTIONS", 0, 0, 56, MENU_SELECTED_YELLOW);
        title.setStroke(Color.BLACK);
        title.setStrokeWidth(3);
        title.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.85)));

        page.getChildren().addAll(
                title,
                criarOptionsPanel(),
                criarOptionsFooter()
        );

        optionsLayer.getChildren().addAll(blueOverlay, page);
        root.getChildren().add(optionsLayer);
    }

    private void criarTelaJogoPlaceholder() {
        gamePlaceholderLayer = new StackPane();
        gamePlaceholderLayer.setPickOnBounds(true);
        gamePlaceholderLayer.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        gamePlaceholderLayer.setVisible(false);
        gamePlaceholderLayer.setManaged(false);

        fightGameView = new FightGameView(this::mostrarTelaDificuldade, menuGloveImage);
        gamePlaceholderLayer.getChildren().add(fightGameView);
        root.getChildren().add(gamePlaceholderLayer);
    }

    private StackPane criarOptionsPanel() {
        optionRows.clear();
        languageChoiceFrames.clear();
        languageChoiceTexts.clear();
        musicVolumeBars.clear();
        sfxVolumeBars.clear();

        StackPane panel = new StackPane();
        panel.setMinSize(OPTIONS_PANEL_WIDTH, OPTIONS_PANEL_HEIGHT);
        panel.setPrefSize(OPTIONS_PANEL_WIDTH, OPTIONS_PANEL_HEIGHT);
        panel.setMaxSize(OPTIONS_PANEL_WIDTH, OPTIONS_PANEL_HEIGHT);
        panel.setPickOnBounds(false);

        Rectangle background = new Rectangle(OPTIONS_PANEL_WIDTH, OPTIONS_PANEL_HEIGHT);
        background.setArcWidth(12);
        background.setArcHeight(12);
        background.setFill(PANEL_DARK_BLUE);
        background.setStroke(BLUE_STROKE);
        background.setStrokeWidth(5);
        background.setEffect(new DropShadow(24, Color.rgb(60, 155, 255, 0.42)));
        background.setMouseTransparent(true);

        VBox content = new VBox(11);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(22, 0, 20, 0));
        content.setPickOnBounds(false);

        OptionRow languageRow = criarLanguageOptionRow();
        OptionRow musicRow = criarVolumeOptionRow(1, "MUSIC", musicVolumeBars);
        OptionRow sfxRow = criarVolumeOptionRow(2, "SFX", sfxVolumeBars);
        OptionRow tutorialRow = criarTutorialOptionRow();

        StackPane infoBar = criarOptionsInfoBar();
        VBox.setMargin(infoBar, new Insets(12, 0, 0, 0));

        content.getChildren().addAll(
                criarOptionsHeader("LANGUAGE"),
                languageRow.root,
                criarOptionsDivider(),
                criarOptionsHeader("VOLUME"),
                musicRow.root,
                sfxRow.root,
                criarOptionsDivider(),
                criarOptionsHeader("GAMEPLAY"),
                tutorialRow.root,
                infoBar
        );

        panel.getChildren().addAll(background, content);
        atualizarTelaOpcoes();
        return panel;
    }

    private StackPane criarOptionsInfoBar() {
        StackPane bar = new StackPane();
        bar.setMouseTransparent(true);

        Rectangle frame = new Rectangle();
        frame.setArcWidth(4);
        frame.setArcHeight(4);
        frame.setFill(FOOTER_DARK_BLUE);
        frame.setStroke(MENU_YELLOW);
        frame.setStrokeWidth(3);
        frame.setMouseTransparent(true);

        ImageView glove = new ImageView();
        if (menuGloveImage != null) {
            glove.setImage(menuGloveImage);
        }
        glove.setFitWidth(OPTIONS_INFO_GLOVE_WIDTH);
        glove.setFitHeight(OPTIONS_INFO_GLOVE_HEIGHT);
        glove.setPreserveRatio(true);
        glove.setSmooth(false);
        glove.setVisible(menuGloveImage != null);
        glove.setManaged(menuGloveImage != null);
        glove.setMouseTransparent(true);

        Text message = criarTextoLocalizado("OPTIONS_INFO_MESSAGE", 0, 0, 15, Color.WHITE);
        message.setTextAlignment(TextAlignment.LEFT);
        message.setMouseTransparent(true);

        HBox content = new HBox(OPTIONS_INFO_GAP, glove, message);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(
                OPTIONS_INFO_PADDING_Y,
                OPTIONS_INFO_PADDING_X,
                OPTIONS_INFO_PADDING_Y,
                OPTIONS_INFO_PADDING_X
        ));
        content.setPickOnBounds(false);
        content.setMouseTransparent(true);

        bar.getChildren().addAll(frame, content);
        ajustarOptionsInfoBarSize(bar, frame, message, glove);
        message.textProperty().addListener((observable, oldValue, newValue) ->
                ajustarOptionsInfoBarSize(bar, frame, message, glove));
        return bar;
    }

    private void ajustarOptionsInfoBarSize(StackPane bar, Rectangle frame, Text message, ImageView glove) {
        double textWidth = Math.ceil(message.getLayoutBounds().getWidth());
        double textHeight = Math.ceil(message.getLayoutBounds().getHeight());
        double gloveWidth = glove.isManaged() ? OPTIONS_INFO_GLOVE_WIDTH : 0;
        double gloveHeight = glove.isManaged() ? OPTIONS_INFO_GLOVE_HEIGHT : 0;
        double gap = glove.isManaged() ? OPTIONS_INFO_GAP : 0;
        double width = OPTIONS_INFO_PADDING_X * 2 + gloveWidth + gap + textWidth;
        double height = OPTIONS_INFO_PADDING_Y * 2 + Math.max(gloveHeight, textHeight);

        frame.setWidth(width);
        frame.setHeight(height);
        bar.setMinSize(width, height);
        bar.setPrefSize(width, height);
        bar.setMaxSize(width, height);
    }

    private HBox criarOptionsHeader(String titleKey) {
        HBox header = new HBox(14);
        header.setAlignment(Pos.CENTER);
        header.setPickOnBounds(false);

        Rectangle leftLine = new Rectangle(40, 4);
        leftLine.setFill(Color.rgb(255, 216, 74, 0.58));
        Rectangle rightLine = new Rectangle(40, 4);
        rightLine.setFill(Color.rgb(255, 216, 74, 0.58));

        Text titleText = criarTextoLocalizado(titleKey, 0, 0, 26, MENU_SELECTED_YELLOW);
        titleText.setStroke(Color.BLACK);
        titleText.setStrokeWidth(1.4);

        header.getChildren().addAll(leftLine, titleText, rightLine);
        return header;
    }

    private Rectangle criarOptionsDivider() {
        Rectangle divider = new Rectangle(850, 3);
        divider.setFill(Color.rgb(90, 180, 255, 0.28));
        divider.setMouseTransparent(true);
        return divider;
    }

    private OptionRow criarLanguageOptionRow() {
        OptionRow row = criarOptionRowBase(0, 76);

        HBox choices = new HBox(14);
        choices.setAlignment(Pos.CENTER);
        choices.setPickOnBounds(false);

        for (int i = 0; i < OPTION_LANGUAGES.length; i++) {
            int languageIndex = i;
            Rectangle frame = new Rectangle(230, 48);
            frame.setArcWidth(4);
            frame.setArcHeight(4);
            frame.setFill(ROW_DARK_BLUE);
            frame.setStroke(BLUE_STROKE);
            frame.setStrokeWidth(2);

            Text text = criarTextoLocalizado(OPTION_LANGUAGE_KEYS[i], 0, 0, 18, Color.WHITE);
            StackPane choice = new StackPane(frame, text);
            choice.setMinSize(230, 48);
            choice.setPrefSize(230, 48);
            choice.setMaxSize(230, 48);
            choice.setPickOnBounds(true);
            choice.setOnMouseClicked(e -> {
                selectedOptionIndex = 0;
                selectedLanguageIndex = languageIndex;
                aplicarIdiomaSelecionado();
                root.requestFocus();
                e.consume();
            });

            languageChoiceFrames.add(frame);
            languageChoiceTexts.add(text);
            choices.getChildren().add(choice);
        }

        row.root.getChildren().add(choices);
        return row;
    }

    private OptionRow criarVolumeOptionRow(int index, String labelKey, List<Rectangle> volumeBars) {
        Text labelText = criarTextoLocalizado(labelKey, 0, 0, 24, Color.WHITE);
        OptionRow row = criarOptionRowBase(index, 62, labelText);

        StackPane labelCell = new StackPane(labelText);
        labelCell.setAlignment(Pos.CENTER_LEFT);
        labelCell.setMinSize(170, 48);
        labelCell.setPrefSize(170, 48);
        labelCell.setMaxSize(170, 48);
        labelCell.setPickOnBounds(false);

        HBox bars = new HBox(6);
        bars.setAlignment(Pos.CENTER);
        bars.setPickOnBounds(false);
        for (int i = 0; i < MAX_VOLUME; i++) {
            Rectangle bar = new Rectangle(24, 32);
            bar.setArcWidth(0);
            bar.setArcHeight(0);
            bar.setStroke(MENU_YELLOW);
            bar.setStrokeWidth(2);
            bar.setMouseTransparent(true);
            volumeBars.add(bar);
            bars.getChildren().add(bar);
        }

        HBox content = new HBox(18);
        content.setAlignment(Pos.CENTER);
        content.setPickOnBounds(false);

        StepButton decreaseButton = criarStepButton("-", index, 0);
        StepButton increaseButton = criarStepButton("+", index, 1);
        if (index == 1) {
            musicDecreaseButton = decreaseButton;
            musicIncreaseButton = increaseButton;
        } else if (index == 2) {
            sfxDecreaseButton = decreaseButton;
            sfxIncreaseButton = increaseButton;
        }

        content.getChildren().addAll(
                labelCell,
                decreaseButton.root,
                bars,
                increaseButton.root
        );

        row.root.getChildren().add(content);
        return row;
    }

    private OptionRow criarTutorialOptionRow() {
        Text labelText = criarTextoLocalizado("TUTORIAL", 0, 0, 24, Color.WHITE);
        OptionRow row = criarOptionRowBase(3, 66, labelText);

        StackPane labelCell = new StackPane(labelText);
        labelCell.setAlignment(Pos.CENTER_LEFT);
        labelCell.setMinSize(230, 48);
        labelCell.setPrefSize(230, 48);
        labelCell.setMaxSize(230, 48);
        labelCell.setPickOnBounds(false);

        tutorialOnFrame = new Rectangle(120, 44);
        tutorialOnFrame.setStroke(MENU_YELLOW);
        tutorialOnFrame.setStrokeWidth(2);
        tutorialOnText = criarTextoLocalizado("ON", 0, 0, 22, Color.WHITE);
        StackPane onBox = new StackPane(tutorialOnFrame, tutorialOnText);
        onBox.setMinSize(120, 44);
        onBox.setPrefSize(120, 44);
        onBox.setMaxSize(120, 44);
        onBox.setPickOnBounds(true);
        onBox.setOnMouseClicked(e -> {
            selectedOptionIndex = 3;
            tutorialEnabled = true;
            atualizarTelaOpcoes();
            root.requestFocus();
            e.consume();
        });

        tutorialOffFrame = new Rectangle(120, 44);
        tutorialOffFrame.setStroke(MENU_YELLOW);
        tutorialOffFrame.setStrokeWidth(2);
        tutorialOffText = criarTextoLocalizado("OFF", 0, 0, 22, Color.WHITE);
        StackPane offBox = new StackPane(tutorialOffFrame, tutorialOffText);
        offBox.setMinSize(120, 44);
        offBox.setPrefSize(120, 44);
        offBox.setMaxSize(120, 44);
        offBox.setPickOnBounds(true);
        offBox.setOnMouseClicked(e -> {
            selectedOptionIndex = 3;
            tutorialEnabled = false;
            atualizarTelaOpcoes();
            root.requestFocus();
            e.consume();
        });

        HBox toggle = new HBox(0, onBox, offBox);
        toggle.setAlignment(Pos.CENTER);
        toggle.setPickOnBounds(false);

        HBox content = new HBox(34, labelCell, toggle);
        content.setAlignment(Pos.CENTER);
        content.setPickOnBounds(false);

        row.root.getChildren().add(content);
        return row;
    }

    private OptionRow criarOptionRowBase(int index, double height, Text... highlightedTexts) {
        StackPane rowRoot = new StackPane();
        rowRoot.setMinSize(OPTIONS_ROW_WIDTH, height);
        rowRoot.setPrefSize(OPTIONS_ROW_WIDTH, height);
        rowRoot.setMaxSize(OPTIONS_ROW_WIDTH, height);
        rowRoot.setPickOnBounds(true);

        Rectangle selectedFrame = new Rectangle(OPTIONS_ROW_WIDTH, height);
        selectedFrame.setArcWidth(6);
        selectedFrame.setArcHeight(6);
        selectedFrame.setFill(Color.rgb(255, 216, 74, 0.12));
        selectedFrame.setStroke(MENU_YELLOW);
        selectedFrame.setStrokeWidth(3);
        selectedFrame.setMouseTransparent(true);
        selectedFrame.setVisible(false);

        rowRoot.getChildren().add(selectedFrame);

        OptionRow row = new OptionRow(index, rowRoot, selectedFrame, highlightedTexts);
        rowRoot.setOnMouseEntered(e -> setSelectedOptionIndex(index));
        rowRoot.setOnMouseMoved(e -> setSelectedOptionIndex(index));
        rowRoot.setOnMouseClicked(e -> {
            selectedOptionIndex = index;
            if (index == 1 || index == 2) {
                atualizarTelaOpcoes();
            } else {
                alterarOpcaoSelecionada(1);
            }
            root.requestFocus();
        });

        optionRows.add(row);
        return row;
    }

    private StepButton criarStepButton(String text, int rowIndex, int buttonIndex) {
        Rectangle frame = new Rectangle(52, 42);
        frame.setArcWidth(4);
        frame.setArcHeight(4);
        frame.setFill(BUTTON_DARK_BLUE);
        frame.setStroke(DIM_BLUE_STROKE);
        frame.setStrokeWidth(2);

        Text symbol = criarTexto(text, 0, 0, 28, Color.WHITE);
        StackPane button = new StackPane(frame, symbol);
        button.setMinSize(52, 42);
        button.setPrefSize(52, 42);
        button.setMaxSize(52, 42);
        button.setPickOnBounds(true);
        button.setOnMouseEntered(e -> setSelectedVolumeButton(rowIndex, buttonIndex));
        button.setOnMouseMoved(e -> setSelectedVolumeButton(rowIndex, buttonIndex));
        button.setOnMouseClicked(e -> {
            setSelectedVolumeButton(rowIndex, buttonIndex);
            executarBotaoVolumeSelecionado();
            root.requestFocus();
            e.consume();
        });

        return new StepButton(rowIndex, buttonIndex, button, frame, symbol);
    }

    private StackPane criarOptionsFooter() {
        StackPane footer = new StackPane();
        footer.setMinSize(OPTIONS_PANEL_WIDTH, 58);
        footer.setPrefSize(OPTIONS_PANEL_WIDTH, 58);
        footer.setMaxSize(OPTIONS_PANEL_WIDTH, 58);
        footer.setPickOnBounds(false);

        StackPane back = criarFooterHint("ESC", "BACK", 284, this::mostrarMenuPrincipal);
        StackPane defaults = criarFooterHint("R", "DEFAULTS", 322);

        StackPane.setAlignment(back, Pos.CENTER_LEFT);
        StackPane.setAlignment(defaults, Pos.CENTER_RIGHT);
        footer.getChildren().addAll(back, defaults);
        return footer;
    }

    private StackPane criarDifficultyFooter() {
        StackPane footer = new StackPane();
        footer.setMinSize(OPTIONS_PANEL_WIDTH, 58);
        footer.setPrefSize(OPTIONS_PANEL_WIDTH, 58);
        footer.setMaxSize(OPTIONS_PANEL_WIDTH, 58);
        footer.setPickOnBounds(false);

        StackPane back = criarFooterHint("ESC", "BACK", 284, this::mostrarMenuPrincipal);

        StackPane.setAlignment(back, Pos.CENTER_LEFT);
        footer.getChildren().add(back);
        return footer;
    }

    private StackPane criarFooterHint(String key, String labelKey, double width) {
        return criarFooterHint(key, labelKey, width, null);
    }

    private StackPane criarFooterHint(String key, String labelKey, double width, Runnable action) {
        Rectangle frame = new Rectangle(width, 58);
        frame.setArcWidth(8);
        frame.setArcHeight(8);
        frame.setFill(FOOTER_DARK_BLUE);
        frame.setStroke(BLUE_STROKE);
        frame.setStrokeWidth(4);

        double keyWidth = key.length() > 3 ? 118 : 66;
        Rectangle keyFrame = new Rectangle(keyWidth, 38);
        keyFrame.setArcWidth(4);
        keyFrame.setArcHeight(4);
        keyFrame.setFill(BUTTON_DARK_BLUE);
        keyFrame.setStroke(DIM_BLUE_STROKE);
        keyFrame.setStrokeWidth(2);

        Text keyText = criarTexto(key, 0, 0, 22, Color.WHITE);
        StackPane keyBox = new StackPane(keyFrame, keyText);
        keyBox.setMinSize(keyWidth, 38);
        keyBox.setPrefSize(keyWidth, 38);
        keyBox.setMaxSize(keyWidth, 38);

        Text labelText = criarTextoLocalizado(labelKey, 0, 0, 24, MENU_SELECTED_YELLOW);
        HBox content = new HBox(16, keyBox, labelText);
        content.setAlignment(Pos.CENTER);
        content.setPickOnBounds(false);

        StackPane hint = new StackPane(frame, content);
        hint.setMinSize(width, 58);
        hint.setPrefSize(width, 58);
        hint.setMaxSize(width, 58);
        hint.setPickOnBounds(action != null);
        if (action != null) {
            hint.setOnMouseClicked(e -> {
                action.run();
                root.requestFocus();
                e.consume();
            });
        }
        return hint;
    }

    private DifficultyCard criarDifficultyCard(int index, String titleKey, int stars, String subtitleKey) {
        Rectangle background = new Rectangle(DIFFICULTY_CARD_WIDTH, DIFFICULTY_CARD_HEIGHT);
        background.setFill(CARD_DARK_BLUE);
        background.setStroke(BLUE_STROKE);
        background.setStrokeWidth(3);

        Text titleText = criarTextoLocalizado(titleKey, 0, 0, 32, Color.WHITE);
        Text subtitleText = criarTextoLocalizado(subtitleKey, 0, 0, DIFFICULTY_DESCRIPTION_FONT_SIZE, Color.WHITE);
        subtitleText.setWrappingWidth(DIFFICULTY_CARD_WIDTH - 46);
        subtitleText.setTextAlignment(TextAlignment.LEFT);
        subtitleText.setLineSpacing(6);
        ajustarFonteDescricaoDificuldade(subtitleText);
        subtitleText.textProperty().addListener((observable, oldValue, newValue) ->
                ajustarFonteDescricaoDificuldade(subtitleText));

        HBox starsRow = new HBox(4);
        starsRow.setAlignment(Pos.CENTER);
        for (int i = 0; i < stars; i++) {
            Text star = criarTexto("★", 0, 0, 18, Color.WHITE);
            starsRow.getChildren().add(star);
        }

        VBox textColumn = new VBox(14, titleText, starsRow, subtitleText);
        textColumn.setAlignment(Pos.CENTER);
        textColumn.setPickOnBounds(false);
        textColumn.setMaxWidth(DIFFICULTY_CARD_WIDTH - 36);

        StackPane card = new StackPane(background, textColumn);
        card.setPrefSize(DIFFICULTY_CARD_WIDTH, DIFFICULTY_CARD_HEIGHT);
        card.setMinSize(DIFFICULTY_CARD_WIDTH, DIFFICULTY_CARD_HEIGHT);
        card.setMaxSize(DIFFICULTY_CARD_WIDTH, DIFFICULTY_CARD_HEIGHT);
        card.setPickOnBounds(true);

        card.setOnMouseEntered(e -> setSelectedDifficultyIndex(index));
        card.setOnMouseMoved(e -> setSelectedDifficultyIndex(index));
        card.setOnMouseClicked(e -> confirmarDificuldade(index));

        return new DifficultyCard(index, titleKey, card, background, titleText, subtitleText, starsRow);
    }

    private void ajustarFonteDescricaoDificuldade(Text text) {
        for (double size = DIFFICULTY_DESCRIPTION_FONT_SIZE; size >= DIFFICULTY_DESCRIPTION_MIN_FONT_SIZE; size -= 1) {
            text.setFont(fonteMenu(size));
            Bounds bounds = text.getLayoutBounds();
            if (bounds.getWidth() <= DIFFICULTY_CARD_WIDTH - 46
                    && bounds.getHeight() <= DIFFICULTY_DESCRIPTION_MAX_HEIGHT) {
                return;
            }
        }
    }

    private Text criarTexto(String texto, double offsetX, double offsetY, double fontSize, Color fill) {
        Text text = new Text(texto);
        text.getStyleClass().add("pixel-text");
        text.setFont(fonteMenu(fontSize));
        text.setFill(fill);
        text.setTranslateX(offsetX);
        text.setTranslateY(offsetY);
        return text;
    }

    private Text criarTextoLocalizado(String key, double offsetX, double offsetY, double fontSize, Color fill) {
        return criarTextoLocalizado(key, "", "", offsetX, offsetY, fontSize, fill);
    }

    private Text criarTextoLocalizado(String key, String prefix, String suffix, double offsetX, double offsetY, double fontSize, Color fill) {
        Text text = criarTexto(prefix + getText(key) + suffix, offsetX, offsetY, fontSize, fill);
        localizedTexts.add(new LocalizedText(key, prefix, suffix, text));
        return text;
    }

    private void handleKeyPress(KeyEvent event) {
        if (currentScreen == Screen.MAIN_MENU) {
            handleMainMenuKey(event);
            return;
        }

        if (currentScreen == Screen.DIFFICULTY) {
            handleDifficultyKey(event);
            return;
        }

        if (currentScreen == Screen.OPTIONS) {
            handleOptionsKey(event);
            return;
        }

        handleGamePlaceholderKey(event);
    }

    private void handleKeyRelease(KeyEvent event) {
        if (currentScreen == Screen.GAME_PLACEHOLDER && fightGameView != null) {
            fightGameView.handleKeyReleased(event);
        }
    }

    private void handleMainMenuKey(KeyEvent event) {
        if (event.getCode() == KeyCode.UP) {
            selectedIndex = Math.max(0, selectedIndex - 1);
            atualizarMenuPrincipal();
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.DOWN) {
            selectedIndex = Math.min(mainOptions.size() - 1, selectedIndex + 1);
            atualizarMenuPrincipal();
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.ENTER || event.getCode() == KeyCode.SPACE) {
            mainOptions.get(selectedIndex).action.run();
            event.consume();
        }
    }

    private void handleDifficultyKey(KeyEvent event) {
        if (event.getCode() == KeyCode.LEFT) {
            setSelectedDifficultyIndex(Math.max(0, selectedDifficultyIndex - 1));
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.RIGHT) {
            setSelectedDifficultyIndex(Math.min(difficultyCards.size() - 1, selectedDifficultyIndex + 1));
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.BACK_SPACE) {
            mostrarMenuPrincipal();
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.ENTER || event.getCode() == KeyCode.SPACE) {
            confirmarDificuldade(selectedDifficultyIndex);
            event.consume();
        }
    }

    private void handleOptionsKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.BACK_SPACE) {
            mostrarMenuPrincipal();
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.R) {
            restaurarOpcoesPadrao();
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.UP) {
            setSelectedOptionIndex(Math.max(0, selectedOptionIndex - 1));
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.DOWN) {
            setSelectedOptionIndex(Math.min(optionRows.size() - 1, selectedOptionIndex + 1));
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.LEFT) {
            alterarOpcaoSelecionada(-1);
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.RIGHT) {
            alterarOpcaoSelecionada(1);
            event.consume();
            return;
        }

        if (event.getCode() == KeyCode.ENTER || event.getCode() == KeyCode.SPACE) {
            executarOpcaoSelecionada();
            event.consume();
        }
    }

    private void executarOpcaoSelecionada() {
        if (selectedOptionIndex == 3) {
            tutorialEnabled = !tutorialEnabled;
            atualizarTelaOpcoes();
        }
    }

    private void handleGamePlaceholderKey(KeyEvent event) {
        if (fightGameView != null && fightGameView.handleKeyPressed(event)) {
            return;
        }

        if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.BACK_SPACE) {
            mostrarMenuPrincipal();
            event.consume();
        }
    }

    private void setSelectedOptionIndex(int index) {
        if (optionRows.isEmpty()) {
            return;
        }

        selectedOptionIndex = Math.max(0, Math.min(optionRows.size() - 1, index));
        atualizarTelaOpcoes();
    }

    private void setSelectedVolumeButton(int rowIndex, int buttonIndex) {
        selectedOptionIndex = rowIndex;
        if (rowIndex == 1) {
            selectedMusicVolumeButton = buttonIndex;
        } else if (rowIndex == 2) {
            selectedSfxVolumeButton = buttonIndex;
        }
        atualizarTelaOpcoes();
    }

    private void alterarOpcaoSelecionada(int direction) {
        if (optionRows.isEmpty()) {
            return;
        }

        if (selectedOptionIndex == 0) {
            selectedLanguageIndex = Math.floorMod(selectedLanguageIndex + direction, OPTION_LANGUAGES.length);
            aplicarIdiomaSelecionado();
            return;
        } else if (selectedOptionIndex == 1) {
            if (direction < 0) {
                selectedMusicVolumeButton = 0;
                decreaseMusicVolume();
            } else {
                selectedMusicVolumeButton = 1;
                increaseMusicVolume();
            }
            return;
        } else if (selectedOptionIndex == 2) {
            if (direction < 0) {
                selectedSfxVolumeButton = 0;
                decreaseSfxVolume();
            } else {
                selectedSfxVolumeButton = 1;
                increaseSfxVolume();
            }
            return;
        } else if (selectedOptionIndex == 3) {
            tutorialEnabled = !tutorialEnabled;
        }

        atualizarTelaOpcoes();
    }

    private void executarBotaoVolumeSelecionado() {
        if (selectedOptionIndex == 1) {
            if (selectedMusicVolumeButton == 0) {
                decreaseMusicVolume();
            } else {
                increaseMusicVolume();
            }
        } else if (selectedOptionIndex == 2) {
            if (selectedSfxVolumeButton == 0) {
                decreaseSfxVolume();
            } else {
                increaseSfxVolume();
            }
        }
    }

    private void increaseMusicVolume() {
        musicVolume = limitarVolume(musicVolume + 1);
        aplicarVolumeMusica();
        atualizarTelaOpcoes();
    }

    private void decreaseMusicVolume() {
        musicVolume = limitarVolume(musicVolume - 1);
        aplicarVolumeMusica();
        atualizarTelaOpcoes();
    }

    private void increaseSfxVolume() {
        sfxVolume = limitarVolume(sfxVolume + 1);
        atualizarTelaOpcoes();
    }

    private void decreaseSfxVolume() {
        sfxVolume = limitarVolume(sfxVolume - 1);
        atualizarTelaOpcoes();
    }

    private int limitarVolume(int value) {
        return Math.max(0, Math.min(MAX_VOLUME, value));
    }

    private void restaurarOpcoesPadrao() {
        selectedLanguageIndex = getLanguageIndex(DEFAULT_LANGUAGE);
        currentLanguage = DEFAULT_LANGUAGE;
        musicVolume = 8;
        sfxVolume = 8;
        tutorialEnabled = true;
        aplicarVolumeMusica();
        atualizarTextosLocalizados();
        root.requestFocus();
    }

    private void aplicarIdiomaSelecionado() {
        currentLanguage = OPTION_LANGUAGES[selectedLanguageIndex];
        atualizarTextosLocalizados();
    }

    private void atualizarTextosLocalizados() {
        for (LocalizedText localizedText : localizedTexts) {
            localizedText.text.setText(localizedText.prefix + getText(localizedText.key) + localizedText.suffix);
        }

        for (MenuOption option : mainOptions) {
            atualizarTextoOpcaoPrincipal(option);
        }

        atualizarMenuPrincipal();
        atualizarTelaDificuldade();
        atualizarTelaOpcoes();
    }

    private void atualizarTextoOpcaoPrincipal(MenuOption option) {
        String texto = getMenuOptionText(option.textKey);
        for (Text textLayer : option.textLayers) {
            textLayer.setText(texto);
        }

        Bounds textBounds = option.mainText.getLayoutBounds();
        double textWidth = Math.ceil(textBounds.getWidth());
        double textHeight = Math.ceil(textBounds.getHeight());
        double frameWidth = textWidth + MENU_TEXT_PADDING_X * 2.0;
        double frameHeight = textHeight + MENU_TEXT_PADDING_Y * 2.0;
        double rootWidth = frameWidth + MENU_GLOVE_WIDTH + MENU_GLOVE_OFFSET_X * 3.0;
        double rootHeight = Math.max(frameHeight, MENU_GLOVE_HEIGHT) + 8.0;

        option.selectedFrame.setWidth(frameWidth);
        option.selectedFrame.setHeight(frameHeight);
        option.root.setMinSize(rootWidth, rootHeight);
        option.root.setPrefSize(rootWidth, rootHeight);
        option.root.setMaxSize(rootWidth, rootHeight);
    }

    private void handleMouseMove(double sceneX, double sceneY) {
        if (currentScreen == Screen.MAIN_MENU) {
            atualizarSelecaoDoMenuPrincipal(sceneX, sceneY);
        } else if (currentScreen == Screen.DIFFICULTY) {
            atualizarSelecaoDaDificuldade(sceneX, sceneY);
        } else if (currentScreen == Screen.OPTIONS) {
            atualizarSelecaoDasOpcoes(sceneX, sceneY);
        }
    }

    private void atualizarSelecaoDoMenuPrincipal(double sceneX, double sceneY) {
        for (MenuOption option : mainOptions) {
            Bounds bounds = option.mainText.localToScene(option.mainText.getBoundsInLocal());
            if (bounds.contains(sceneX, sceneY)) {
                if (selectedIndex != option.index) {
                    selectedIndex = option.index;
                    atualizarMenuPrincipal();
                }
                return;
            }
        }
    }

    private void atualizarSelecaoDaDificuldade(double sceneX, double sceneY) {
        for (DifficultyCard card : difficultyCards) {
            Bounds bounds = card.root.localToScene(card.root.getBoundsInLocal());
            if (bounds.contains(sceneX, sceneY)) {
                setSelectedDifficultyIndex(card.index);
                return;
            }
        }
    }

    private void atualizarSelecaoDasOpcoes(double sceneX, double sceneY) {
        for (OptionRow row : optionRows) {
            Bounds bounds = row.root.localToScene(row.root.getBoundsInLocal());
            if (bounds.contains(sceneX, sceneY)) {
                setSelectedOptionIndex(row.index);
                return;
            }
        }
    }

    private void setSelectedDifficultyIndex(int index) {
        if (index < 0 || index >= difficultyCards.size()) {
            return;
        }
        selectedDifficultyIndex = index;
        atualizarTelaDificuldade();
    }

    private void atualizarMenuPrincipal() {
        if (mainOptions.isEmpty()) {
            return;
        }

        selectedIndex = Math.max(0, Math.min(mainOptions.size() - 1, selectedIndex));
        for (MenuOption option : mainOptions) {
            boolean isActive = option.index == selectedIndex;
            option.mainText.setFill(isActive ? Color.web("#ffe44d") : Color.WHITE);
            option.selectedFrame.setVisible(isActive);
        }

        if (mainMenuGlove != null) {
            mainMenuGlove.setVisible(currentScreen == Screen.MAIN_MENU && menuGloveImage != null);
        }
        posicionarLuvaMenu();
    }

    private void posicionarLuvaMenu() {
        if (mainMenuGlove == null || menuGloveImage == null || mainMenuLayer.getScene() == null) {
            return;
        }

        MenuOption selectedOption = mainOptions.get(selectedIndex);
        Bounds frameBounds = selectedOption.selectedFrame.localToScene(selectedOption.selectedFrame.getBoundsInLocal());
        Bounds localBounds = mainMenuLayer.sceneToLocal(frameBounds);
        ajustarEscalaLuva(selectedOption.mainText.getLayoutBounds().getHeight());
        Bounds gloveBounds = mainMenuGlove.getLayoutBounds();
        double gloveWidth = gloveBounds.getWidth();
        double gloveHeight = gloveBounds.getHeight();
        if (gloveWidth <= 0) {
            gloveWidth = mainMenuGlove.getFitWidth() > 0 ? mainMenuGlove.getFitWidth() : MENU_GLOVE_WIDTH;
        }
        if (gloveHeight <= 0) {
            gloveHeight = mainMenuGlove.getFitHeight() > 0 ? mainMenuGlove.getFitHeight() : MENU_GLOVE_HEIGHT;
        }
        double gloveX = localBounds.getMinX() - MENU_GLOVE_FRAME_GAP - gloveWidth;
        double gloveY = localBounds.getMinY() + (localBounds.getHeight() - gloveHeight) / 2.0;

        mainMenuGlove.setVisible(true);
        mainMenuGlove.setLayoutX(gloveX);
        mainMenuGlove.setLayoutY(gloveY);
        mainMenuGlove.toFront();
        System.out.println("[MenuLuva] selectedIndex=" + selectedIndex);
        System.out.println("[MenuLuva] x=" + gloveX);
        System.out.println("[MenuLuva] y=" + gloveY);
    }

    private void ajustarEscalaLuva(double textHeight) {
        if (menuGloveImage == null || mainMenuGlove == null) {
            return;
        }

        double imageWidth = menuGloveImage.getWidth();
        double imageHeight = menuGloveImage.getHeight();
        if (imageWidth <= 0 || imageHeight <= 0) {
            mainMenuGlove.setFitWidth(MENU_GLOVE_WIDTH);
            mainMenuGlove.setFitHeight(MENU_GLOVE_HEIGHT);
            return;
        }

        double targetHeight = Math.min(MENU_GLOVE_HEIGHT, Math.max(36, textHeight * 1.2));
        double scale = targetHeight / imageHeight;
        double targetWidth = imageWidth * scale;
        if (targetWidth > MENU_GLOVE_WIDTH) {
            scale = MENU_GLOVE_WIDTH / imageWidth;
            targetWidth = imageWidth * scale;
            targetHeight = imageHeight * scale;
        }

        mainMenuGlove.setFitWidth(targetWidth);
        mainMenuGlove.setFitHeight(targetHeight);
    }

    private void atualizarTelaDificuldade() {
        for (DifficultyCard card : difficultyCards) {
            boolean active = card.index == selectedDifficultyIndex;
            card.titleText.setFill(active ? Color.web("#ffe44d") : Color.WHITE);
            card.subtitleText.setFill(Color.WHITE);
            card.background.setStroke(active ? Color.web("#ffcf6b") : BLUE_STROKE);
            card.background.setStrokeWidth(active ? 6 : 3);
            card.root.setEffect(active ? new DropShadow(18, Color.rgb(255, 180, 70, 0.48)) : null);
        }
    }

    private void atualizarTelaOpcoes() {
        if (optionRows.isEmpty()) {
            return;
        }

        selectedOptionIndex = Math.max(0, Math.min(optionRows.size() - 1, selectedOptionIndex));
        selectedLanguageIndex = Math.floorMod(selectedLanguageIndex, OPTION_LANGUAGES.length);
        musicVolume = limitarVolume(musicVolume);
        sfxVolume = limitarVolume(sfxVolume);

        for (OptionRow row : optionRows) {
            boolean active = row.index == selectedOptionIndex;
            row.selectedFrame.setVisible(active);
            row.root.setEffect(active ? new DropShadow(16, Color.rgb(255, 216, 74, 0.42)) : null);
            for (Text text : row.highlightedTexts) {
                text.setFill(active ? MENU_SELECTED_YELLOW : Color.WHITE);
            }
        }

        atualizarLanguageOptions();
        atualizarVolumeBars(musicVolumeBars, musicVolume);
        atualizarVolumeBars(sfxVolumeBars, sfxVolume);
        atualizarVolumeButtons();
        atualizarTutorialToggle();
    }

    private void atualizarLanguageOptions() {
        for (int i = 0; i < languageChoiceFrames.size(); i++) {
            boolean activeLanguage = i == selectedLanguageIndex;
            Rectangle frame = languageChoiceFrames.get(i);
            Text text = languageChoiceTexts.get(i);

            frame.setFill(activeLanguage ? MENU_SELECTED_YELLOW : ROW_DARK_BLUE);
            frame.setStroke(activeLanguage || selectedOptionIndex == 0 ? MENU_YELLOW : DIM_BLUE_STROKE);
            frame.setStrokeWidth(activeLanguage ? 4 : 2);
            text.setFill(activeLanguage ? Color.BLACK : Color.WHITE);
        }
    }

    private void atualizarVolumeBars(List<Rectangle> bars, int volume) {
        for (int i = 0; i < bars.size(); i++) {
            boolean active = i < volume;
            Rectangle bar = bars.get(i);
            bar.setFill(active ? MENU_SELECTED_YELLOW : Color.rgb(7, 20, 52, 0.86));
            bar.setStroke(active ? Color.web("#ffb900") : DIM_BLUE_STROKE);
        }
    }

    private void atualizarVolumeButtons() {
        atualizarVolumeButton(musicDecreaseButton, selectedOptionIndex == 1 && selectedMusicVolumeButton == 0);
        atualizarVolumeButton(musicIncreaseButton, selectedOptionIndex == 1 && selectedMusicVolumeButton == 1);
        atualizarVolumeButton(sfxDecreaseButton, selectedOptionIndex == 2 && selectedSfxVolumeButton == 0);
        atualizarVolumeButton(sfxIncreaseButton, selectedOptionIndex == 2 && selectedSfxVolumeButton == 1);
    }

    private void atualizarVolumeButton(StepButton button, boolean active) {
        if (button == null) {
            return;
        }

        button.frame.setFill(active ? MENU_SELECTED_YELLOW : BUTTON_DARK_BLUE);
        button.frame.setStroke(active ? MENU_YELLOW : DIM_BLUE_STROKE);
        button.frame.setStrokeWidth(active ? 4 : 2);
        button.text.setFill(active ? Color.BLACK : Color.WHITE);
    }

    private void atualizarTutorialToggle() {
        if (tutorialOnFrame == null || tutorialOffFrame == null || tutorialOnText == null || tutorialOffText == null) {
            return;
        }

        atualizarTutorialButton(tutorialOnFrame, tutorialOnText, tutorialEnabled);
        atualizarTutorialButton(tutorialOffFrame, tutorialOffText, !tutorialEnabled);
    }

    private void atualizarTutorialButton(Rectangle frame, Text text, boolean active) {
        frame.setFill(active ? MENU_SELECTED_YELLOW : ROW_DARK_BLUE);
        frame.setStroke(active ? MENU_YELLOW : DIM_BLUE_STROKE);
        frame.setStrokeWidth(active ? 4 : 2);
        text.setFill(active ? Color.BLACK : Color.WHITE);
    }

    private void confirmarDificuldade(int index) {
        if (index < 0 || index >= difficultyCards.size()) {
            return;
        }

        setSelectedDifficultyIndex(index);
        System.out.println("Iniciando jogo na dificuldade: " + getText(difficultyCards.get(index).labelKey));
        mostrarTelaJogoPlaceholder(index);
    }

    private void mostrarMenuPrincipal() {
        pararJogo();
        currentScreen = Screen.MAIN_MENU;
        tocarMusicaMenu();
        carregarImagemFundo(MAIN_MENU_BACKGROUND);
        mainMenuLayer.setVisible(true);
        mainMenuLayer.setManaged(true);
        difficultyLayer.setVisible(false);
        difficultyLayer.setManaged(false);
        optionsLayer.setVisible(false);
        optionsLayer.setManaged(false);
        gamePlaceholderLayer.setVisible(false);
        gamePlaceholderLayer.setManaged(false);
        atualizarMenuPrincipal();
        root.requestFocus();
    }

    private void mostrarTelaDificuldade() {
        pararJogo();
        currentScreen = Screen.DIFFICULTY;
        tocarMusicaMenu();
        carregarImagemFundo(SECONDARY_BACKGROUND);
        mainMenuLayer.setVisible(false);
        mainMenuLayer.setManaged(false);
        difficultyLayer.setVisible(true);
        difficultyLayer.setManaged(true);
        optionsLayer.setVisible(false);
        optionsLayer.setManaged(false);
        gamePlaceholderLayer.setVisible(false);
        gamePlaceholderLayer.setManaged(false);
        selectedDifficultyIndex = 0;
        atualizarTelaDificuldade();
        root.requestFocus();
    }

    private void mostrarTelaOpcoes() {
        pararJogo();
        currentScreen = Screen.OPTIONS;
        tocarMusicaMenu();
        carregarImagemFundo(SECONDARY_BACKGROUND);
        mainMenuLayer.setVisible(false);
        mainMenuLayer.setManaged(false);
        difficultyLayer.setVisible(false);
        difficultyLayer.setManaged(false);
        optionsLayer.setVisible(true);
        optionsLayer.setManaged(true);
        gamePlaceholderLayer.setVisible(false);
        gamePlaceholderLayer.setManaged(false);
        selectedOptionIndex = 0;
        atualizarTelaOpcoes();
        root.requestFocus();
    }

    private void mostrarTelaJogoPlaceholder(int difficultyIndex) {
        currentScreen = Screen.GAME_PLACEHOLDER;
        audioManager.stopMusic();
        carregarImagemFundo(SECONDARY_BACKGROUND);
        mainMenuLayer.setVisible(false);
        mainMenuLayer.setManaged(false);
        difficultyLayer.setVisible(false);
        difficultyLayer.setManaged(false);
        optionsLayer.setVisible(false);
        optionsLayer.setManaged(false);
        gamePlaceholderLayer.setVisible(true);
        gamePlaceholderLayer.setManaged(true);
        if (fightGameView != null) {
            fightGameView.startFight(difficultyIndex, getText("TYPE_MOVE_PLACEHOLDER"));
        }
        root.requestFocus();
    }

    private void pararJogo() {
        if (fightGameView != null) {
            fightGameView.stopFight();
        }
    }

    private static final class FightGameView extends StackPane {
        private static final double VIEW_WIDTH = 960;
        private static final double VIEW_HEIGHT = 540;
        private static final double VIEW_SCALE = Math.min(WINDOW_WIDTH / VIEW_WIDTH, WINDOW_HEIGHT / VIEW_HEIGHT);
        private static final double GROUND_Y = 430;
        private static final double FIGHTER_SCALE = 2.1;
        private static final double RING_LEFT = 120;
        private static final double RING_RIGHT = 840;
        private static final double START_COUNTDOWN_SECONDS = 3.0;
        private static final double GO_MESSAGE_SECONDS = 0.70;
        private static final double RIVAL_SPEED_FACTOR_EASY = 0.24;
        private static final double RIVAL_SPEED_FACTOR_MEDIUM = 0.35;
        private static final double RIVAL_SPEED_FACTOR_HARD = 0.52;
        private static final double PLAYER_START_X = 390;
        private static final double RIVAL_START_X = 570;
        private static final double PLAYER_ATTACK_SPEED = 1.0;
        private static final double RIVAL_ATTACK_SPEED_EASY = 0.44;
        private static final double RIVAL_ATTACK_SPEED_MEDIUM = 0.68;
        private static final double RIVAL_ATTACK_SPEED_HARD = 0.98;
        private static final double RIVAL_ATTACK_COOLDOWN_EASY = 10.0;
        private static final double RIVAL_ATTACK_COOLDOWN_MEDIUM = 5.0;
        private static final double RIVAL_ATTACK_COOLDOWN_HARD = 3.0;
        private static final int WORD_PROMPT_DAMAGE = 15;
        private static final double HEALTH_BAR_ANIMATION_SPEED = 90.0;
        private static final double END_BOX_WIDTH = 650;
        private static final double END_BOX_HEIGHT = 304;
        private static final double END_MENU_BUTTON_WIDTH = 540;
        private static final double END_MENU_BUTTON_HEIGHT = 56;
        private static final double END_MENU_BUTTON_GAP = 16;
        private static final String PLAYER_SPRITE_FILE = "/tmp/ai-chat-attachment-17076902874275412477.png";
        private static final String RIVAL_SPRITE_FILE = "/tmp/ai-chat-attachment-15535878923466953113.png";
        private static final String ARENA_BACKGROUND_FILE = "src/main/resources/com/example/jogo/assets/arena-background.png";
        private static final String PLAYER_SPRITE_RESOURCE = "/com/example/jogo/assets/player-sprites.png";
        private static final String RIVAL_SPRITE_RESOURCE = "/com/example/jogo/assets/rival-sprites.png";
        private static final String ARENA_BACKGROUND_RESOURCE = "/com/example/jogo/assets/arena-background.png";

        private final Set<KeyCode> keys = new HashSet<>();
        private final Set<KeyCode> pressed = new HashSet<>();
        private final List<DamagePopup> damagePopups = new ArrayList<>();
        private final Random random = new Random();
        private final Runnable returnToDifficulty;
        private final Canvas canvas;
        private final GraphicsContext gc;
        private final TextField commandInput;
        private final Label commandStatus;
        private final VBox commandPanel;
        private final FightWordManager wordPromptManager;
        private final TypingInputBox typingInputBox;
        private final Image playerSpriteSheet;
        private final Image rivalSpriteSheet;
        private final Image arenaBackground;
        private final Image endMenuGloveImage;
        private final Font endTitleFont;
        private final Font endOptionFont;
        private AnimationTimer timer;
        private Fighter player;
        private Fighter rival;
        private double roundTime = 99;
        private double displayedPlayerHealth = 100;
        private double displayedRivalHealth = 100;
        private boolean fightOver;
        private boolean fightStarted;
        private double countdownTimeLeft;
        private double goMessageTimeLeft;
        private int difficultyIndex = 1;
        private int selectedEndOption;
        private long lastFrame;

        private FightGameView(Runnable returnToDifficulty, Image endMenuGloveImage) {
            this.returnToDifficulty = returnToDifficulty;
            this.endMenuGloveImage = endMenuGloveImage;
            setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            setStyle("-fx-background-color: black;");
            setPickOnBounds(true);
            setFocusTraversable(true);

            playerSpriteSheet = loadSpriteSheet(PLAYER_SPRITE_FILE, PLAYER_SPRITE_RESOURCE);
            rivalSpriteSheet = loadSpriteSheet(RIVAL_SPRITE_FILE, RIVAL_SPRITE_RESOURCE);
            arenaBackground = loadSpriteSheet(ARENA_BACKGROUND_FILE, ARENA_BACKGROUND_RESOURCE);
            endTitleFont = loadPixelFont(42);
            endOptionFont = loadPixelFont(18);

            canvas = new Canvas(VIEW_WIDTH, VIEW_HEIGHT);
            gc = canvas.getGraphicsContext2D();
            canvas.setOnMouseMoved(event -> updateEndMenuSelection(event.getX(), event.getY()));
            canvas.setOnMouseClicked(event -> executeEndMenuOptionAt(event.getX(), event.getY()));
            commandInput = new TextField();
            commandStatus = new Label("Digite o nome do golpe e pressione Enter");
            commandPanel = createCommandPanel();
            wordPromptManager = new FightWordManager(VIEW_WIDTH, VIEW_HEIGHT);
            typingInputBox = new TypingInputBox();
            StackPane.setAlignment(typingInputBox, Pos.BOTTOM_CENTER);
            StackPane.setMargin(typingInputBox, new Insets(0, 0, 22, 0));

            StackPane gameSurface = new StackPane(canvas, wordPromptManager, typingInputBox);
            gameSurface.setMinSize(VIEW_WIDTH, VIEW_HEIGHT);
            gameSurface.setPrefSize(VIEW_WIDTH, VIEW_HEIGHT);
            gameSurface.setMaxSize(VIEW_WIDTH, VIEW_HEIGHT);
            gameSurface.setScaleX(VIEW_SCALE);
            gameSurface.setScaleY(VIEW_SCALE);
            gameSurface.setPickOnBounds(true);
            getChildren().add(gameSurface);
        }

        private VBox createCommandPanel() {
            commandInput.setPromptText("Digite um golpe: jab, direto, cruzado, gancho, uppercut, defesa");
            commandInput.setPrefWidth(590);
            commandInput.setMaxWidth(590);
            commandInput.setStyle("""
                    -fx-background-color: rgba(7, 12, 24, 0.82);
                    -fx-border-color: rgba(90, 180, 255, 0.72);
                    -fx-border-width: 2;
                    -fx-border-radius: 8;
                    -fx-background-radius: 8;
                    -fx-text-fill: white;
                    -fx-prompt-text-fill: #92b7de;
                    -fx-highlight-fill: #ffd84a;
                    -fx-highlight-text-fill: #08163a;
                    -fx-font: 16px 'Consolas';
                    -fx-padding: 12 16 12 16;
                    """);

            commandStatus.setTextFill(MENU_SELECTED_YELLOW);
            commandStatus.setFont(Font.font("Consolas", FontWeight.BOLD, 14));
            commandStatus.setStyle("""
                    -fx-background-color: transparent;
                    -fx-border-width: 0;
                    -fx-padding: 6 12 6 12;
                    """);

            commandInput.setOnAction(event -> executeTypedCommand());
            commandInput.textProperty().addListener((observable, oldValue, newValue) -> {
                if (findCommand(newValue) != null) {
                    executeTypedCommand();
                }
            });

            VBox panel = new VBox(8, commandInput, commandStatus);
            panel.setAlignment(Pos.BOTTOM_CENTER);
            panel.setPadding(new Insets(14, 22, 16, 22));
            panel.setPickOnBounds(false);
            panel.setMaxWidth(642);
            panel.setStyle("""
                    -fx-background-color: transparent;
                    -fx-border-width: 0;
                    """);
            StackPane.setAlignment(panel, Pos.BOTTOM_CENTER);
            return panel;
        }

        private void startFight(int difficultyIndex, String typingPlaceholder) {
            this.difficultyIndex = Math.max(0, Math.min(2, difficultyIndex));
            typingInputBox.setPlaceholder(typingPlaceholder);
            typingInputBox.clear();
            typingInputBox.setVisible(true);
            typingInputBox.setManaged(true);
            resetFight();
            startCountdown();
            render();
            ensureTimer();
            lastFrame = 0;
            timer.start();
            Platform.runLater(typingInputBox::requestFocus);
        }

        private void stopFight() {
            if (timer != null) {
                timer.stop();
            }
            keys.clear();
            pressed.clear();
            lastFrame = 0;
            countdownTimeLeft = 0;
            goMessageTimeLeft = 0;
            fightStarted = false;
            selectedEndOption = 0;
            wordPromptManager.stop();
            typingInputBox.clear();
            typingInputBox.setVisible(false);
            typingInputBox.setManaged(false);
            setCommandPanelVisible(false);
        }

        private void ensureTimer() {
            if (timer != null) {
                return;
            }

            timer = new AnimationTimer() {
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
        }

        private boolean handleKeyPressed(KeyEvent event) {
            if (fightOver) {
                return handleEndMenuKey(event);
            }

            if (typingInputBox.handleKeyPressed(event)) {
                handleTypedMoveMatch();
                return true;
            }

            if (commandInput.isFocused()) {
                if (event.getCode() == KeyCode.ESCAPE) {
                    requestFocus();
                    event.consume();
                    return true;
                }
                return false;
            }

            if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.BACK_SPACE) {
                return false;
            }

            if (keys.add(event.getCode())) {
                pressed.add(event.getCode());
            }
            event.consume();
            return true;
        }

        private void handleKeyReleased(KeyEvent event) {
            keys.remove(event.getCode());
        }

        private void executeTypedCommand() {
            String typed = commandInput.getText();
            if (isResetCommand(typed)) {
                resetFight();
                startCountdown();
                commandStatus.setText("Luta reiniciada");
                commandInput.clear();
                return;
            }

            if (!fightStarted) {
                commandStatus.setText("Aguarde o Go para lutar");
                commandInput.selectAll();
                return;
            }

            Action command = findCommand(typed);
            if (command == null) {
                commandStatus.setText("Golpe desconhecido: " + typed.trim());
                commandInput.selectAll();
                return;
            }

            if (fightOver && command != Action.IDLE) {
                commandStatus.setText("Luta encerrada. Digite R para reiniciar.");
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

            return HelloApplication.class.getResourceAsStream(resourcePath);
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

        private Font loadPixelFont(double size) {
            try (InputStream stream = HelloApplication.class.getResourceAsStream(FONT_RESOURCE_PATH)) {
                if (stream == null) {
                    return Font.font("Press Start 2P", FontWeight.BOLD, size);
                }

                Font font = Font.loadFont(stream, size);
                if (font != null) {
                    return font;
                }
            } catch (IOException exception) {
                return Font.font("Press Start 2P", FontWeight.BOLD, size);
            }

            return Font.font("Press Start 2P", FontWeight.BOLD, size);
        }

        private void resetFight() {
            player = new Fighter(PLAYER_START_X, true, PLAYER_ATTACK_SPEED);
            rival = new Fighter(RIVAL_START_X, false, rivalAttackSpeed());
            rival.aiCooldown = rivalAttackCooldownBase();
            roundTime = 99;
            displayedPlayerHealth = player.health;
            displayedRivalHealth = rival.health;
            fightOver = false;
            fightStarted = false;
            selectedEndOption = 0;
            damagePopups.clear();
            typingInputBox.clear();
            typingInputBox.setVisible(true);
            typingInputBox.setManaged(true);
            setCommandPanelVisible(false);
            commandStatus.setText("Dificuldade: " + difficultyLabel() + " | Digite jab, direto, gancho, uppercut ou defesa");
        }

        private void startCountdown() {
            countdownTimeLeft = START_COUNTDOWN_SECONDS;
            goMessageTimeLeft = 0;
            fightStarted = false;
            commandInput.clear();
            setCommandPanelVisible(false);
            wordPromptManager.stop();
            updateCountdownStatus();
        }

        private void setCommandPanelVisible(boolean visible) {
            commandPanel.setVisible(visible);
            commandPanel.setManaged(visible);
            commandInput.setDisable(!visible);
            if (!visible) {
                commandInput.clear();
            }
        }

        private void handleTypedMoveMatch() {
            if (!fightStarted || !wordPromptManager.matchesCurrentWord(typingInputBox.getTypedText())) {
                return;
            }

            applyWordPromptDamageToRival();
            if (rival.health <= 0) {
                finishFight();
                return;
            }

            typingInputBox.clear();
            wordPromptManager.advanceToNextWord();
            Platform.runLater(typingInputBox::requestFocus);
        }

        private void applyWordPromptDamageToRival() {
            rival.health = Math.max(0, rival.health - WORD_PROMPT_DAMAGE);
        }

        private double rivalAttackSpeed() {
            return switch (difficultyIndex) {
                case 0 -> RIVAL_ATTACK_SPEED_EASY;
                case 2 -> RIVAL_ATTACK_SPEED_HARD;
                default -> RIVAL_ATTACK_SPEED_MEDIUM;
            };
        }

        private double rivalAttackCooldownBase() {
            return switch (difficultyIndex) {
                case 0 -> RIVAL_ATTACK_COOLDOWN_EASY;
                case 2 -> RIVAL_ATTACK_COOLDOWN_HARD;
                default -> RIVAL_ATTACK_COOLDOWN_MEDIUM;
            };
        }

        private double rivalMovementFactor() {
            return switch (difficultyIndex) {
                case 0 -> RIVAL_SPEED_FACTOR_EASY;
                case 2 -> RIVAL_SPEED_FACTOR_HARD;
                default -> RIVAL_SPEED_FACTOR_MEDIUM;
            };
        }

        private String difficultyLabel() {
            return switch (difficultyIndex) {
                case 0 -> "Easy";
                case 2 -> "Difficult";
                default -> "Medium";
            };
        }

        private void update(double delta) {
            if (pressed.contains(KeyCode.R)) {
                resetFight();
                startCountdown();
                return;
            }

            if (updateStartCountdown(delta)) {
                player.update(delta);
                rival.update(delta);
                return;
            }

            if (!fightOver) {
                roundTime = Math.max(0, roundTime - delta);
                updatePlayer(delta);
                updateRival(delta);
                player.update(delta);
                rival.update(delta);
                updateDisplayedHealth(delta);
                updateDamagePopups(delta);
                resolveAttack(player, rival);
                resolveAttack(rival, player);
                keepInsideRing();
                if (player.health <= 0 || rival.health <= 0 || roundTime <= 0) {
                    finishFight();
                }
            } else {
                player.update(delta);
                rival.update(delta);
                updateDisplayedHealth(delta);
                updateDamagePopups(delta);
            }
        }

        private void updateDisplayedHealth(double delta) {
            displayedPlayerHealth = approach(displayedPlayerHealth, player.health, HEALTH_BAR_ANIMATION_SPEED * delta);
            displayedRivalHealth = approach(displayedRivalHealth, rival.health, HEALTH_BAR_ANIMATION_SPEED * delta);
        }

        private double approach(double current, double target, double maxChange) {
            if (Math.abs(target - current) <= maxChange) {
                return target;
            }

            return current + Math.signum(target - current) * maxChange;
        }

        private void finishFight() {
            if (fightOver) {
                return;
            }

            fightOver = true;
            selectedEndOption = 0;
            keys.clear();
            pressed.clear();
            commandInput.clear();
            setCommandPanelVisible(false);
            wordPromptManager.stop();
            typingInputBox.clear();
            typingInputBox.setVisible(false);
            typingInputBox.setManaged(false);
            commandStatus.setText("Escolha uma opcao");
            requestFocus();
        }

        private boolean handleEndMenuKey(KeyEvent event) {
            if (event.getCode() == KeyCode.UP) {
                selectedEndOption = Math.max(0, selectedEndOption - 1);
                event.consume();
                return true;
            }

            if (event.getCode() == KeyCode.DOWN) {
                selectedEndOption = Math.min(1, selectedEndOption + 1);
                event.consume();
                return true;
            }

            if (event.getCode() == KeyCode.ENTER || event.getCode() == KeyCode.SPACE) {
                executeEndMenuOption(selectedEndOption);
                event.consume();
                return true;
            }

            if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.BACK_SPACE) {
                returnToDifficulty.run();
                event.consume();
                return true;
            }

            event.consume();
            return true;
        }

        private void updateEndMenuSelection(double mouseX, double mouseY) {
            if (!fightOver) {
                return;
            }

            int optionIndex = endOptionIndexAt(mouseX, mouseY);
            if (optionIndex >= 0) {
                selectedEndOption = optionIndex;
            }
        }

        private void executeEndMenuOptionAt(double mouseX, double mouseY) {
            if (!fightOver) {
                return;
            }

            int optionIndex = endOptionIndexAt(mouseX, mouseY);
            if (optionIndex >= 0) {
                selectedEndOption = optionIndex;
                executeEndMenuOption(optionIndex);
            }
        }

        private int endOptionIndexAt(double mouseX, double mouseY) {
            double buttonX = endOptionX();
            for (int index = 0; index < 2; index++) {
                double buttonY = endOptionY(index);
                if (mouseX >= buttonX && mouseX <= buttonX + END_MENU_BUTTON_WIDTH
                        && mouseY >= buttonY && mouseY <= buttonY + END_MENU_BUTTON_HEIGHT) {
                    return index;
                }
            }
            return -1;
        }

        private void executeEndMenuOption(int optionIndex) {
            if (optionIndex == 0) {
                resetFight();
                startCountdown();
                return;
            }

            returnToDifficulty.run();
        }

        private boolean updateStartCountdown(double delta) {
            if (countdownTimeLeft > 0) {
                countdownTimeLeft = Math.max(0, countdownTimeLeft - delta);
                if (countdownTimeLeft == 0) {
                    goMessageTimeLeft = GO_MESSAGE_SECONDS;
                    commandStatus.setText("Go");
                } else {
                    updateCountdownStatus();
                }
                return true;
            }

            if (goMessageTimeLeft > 0) {
                goMessageTimeLeft = Math.max(0, goMessageTimeLeft - delta);
                if (goMessageTimeLeft == 0) {
                    fightStarted = true;
                    setCommandPanelVisible(false);
                    wordPromptManager.restart();
                    commandStatus.setText("Dificuldade: " + difficultyLabel() + " | Digite jab, direto, gancho, uppercut ou defesa");
                    Platform.runLater(typingInputBox::requestFocus);
                }
                return true;
            }

            return false;
        }

        private void updateCountdownStatus() {
            commandStatus.setText("Prepare-se: " + currentCountdownText());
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
            rival.aiCooldown = Math.max(0, rival.aiCooldown - delta);
            if (rival.isLocked()) {
                return;
            }

            double distance = Math.abs(player.x - rival.x);
            if (player.isAttacking() && distance < 210 && random.nextDouble() < 0.08) {
                rival.start(Action.BLOCK);
                if (rival.aiCooldown <= 0) {
                    rival.aiCooldown = rivalAttackCooldownBase();
                }
                return;
            }

            if (distance > 185) {
                double direction = rival.x > player.x ? -rivalMovementFactor() : rivalMovementFactor();
                rival.x += rival.speed * delta * direction;
                rival.start(Action.WALK);
                return;
            }

            if (rival.aiCooldown <= 0) {
                rival.start(random.nextDouble() < 0.68 ? Action.JAB : Action.CROSS);
                rival.aiCooldown = rivalAttackCooldownBase();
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
                addDamagePopup(defender, damage);
                if (defender.health <= 0) {
                    defender.start(Action.DOWN);
                }
                attacker.attackLanded = true;
            }
        }

        private void addDamagePopup(Fighter defender, int damage) {
            double popupX = clamp(defender.x + (random.nextDouble() * 42.0 - 21.0), RING_LEFT + 45, RING_RIGHT - 45);
            double popupY = GROUND_Y - 210 - random.nextDouble() * 34.0;
            damagePopups.add(new DamagePopup("-" + damage + "hp", popupX, popupY));
        }

        private void updateDamagePopups(double delta) {
            for (int index = damagePopups.size() - 1; index >= 0; index--) {
                DamagePopup popup = damagePopups.get(index);
                popup.update(delta);
                if (popup.isDone()) {
                    damagePopups.remove(index);
                }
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
            drawDamagePopups();

            if (isStartMessageVisible()) {
                drawStartBanner();
            } else if (fightOver) {
                drawEndBanner();
            }
        }

        private void drawArena() {
            if (arenaBackground != null && !arenaBackground.isError()) {
                drawCoverImage(arenaBackground);
                return;
            }

            gc.setFill(Color.rgb(10, 12, 16));
            gc.fillRect(0, 0, VIEW_WIDTH, VIEW_HEIGHT);

            gc.setFill(Color.rgb(38, 45, 53));
            gc.fillPolygon(
                    new double[]{95, 865, 805, 155},
                    new double[]{480, 480, 305, 305},
                    4
            );

            gc.setStroke(Color.rgb(211, 55, 62));
            gc.setLineWidth(4);
            gc.strokeLine(130, 350, 830, 350);
            gc.strokeLine(112, 392, 848, 392);
            gc.strokeLine(98, 435, 862, 435);
        }

        private void drawCoverImage(Image image) {
            double sourceWidth = image.getWidth();
            double sourceHeight = image.getHeight();
            double scale = Math.max(VIEW_WIDTH / sourceWidth, VIEW_HEIGHT / sourceHeight);
            double drawWidth = sourceWidth * scale;
            double drawHeight = sourceHeight * scale;
            double drawX = (VIEW_WIDTH - drawWidth) / 2;
            double drawY = (VIEW_HEIGHT - drawHeight) / 2;

            gc.drawImage(image, drawX, drawY, drawWidth, drawHeight);
        }

        private void drawHud() {
            drawHealthBar(44, 28, 340, displayedPlayerHealth, Color.rgb(223, 47, 58));
            drawHealthBar(VIEW_WIDTH - 384, 28, 340, displayedRivalHealth, Color.rgb(55, 136, 228));

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font("Consolas", FontWeight.BOLD, 30));
            String timerText = String.format("%02d", (int) Math.ceil(roundTime));
            gc.fillText(timerText, VIEW_WIDTH / 2 - 18, 54);

            gc.setFont(Font.font("Consolas", FontWeight.BOLD, 18));
            gc.fillText("PLAYER", 44, 22);
            gc.fillText("RIVAL", VIEW_WIDTH - 108, 22);
        }

        private void drawHealthBar(double x, double y, double width, double health, Color color) {
            gc.setFill(Color.rgb(7, 8, 10, 0.88));
            gc.fillRoundRect(x - 4, y - 4, width + 8, 25, 7, 7);
            gc.setFill(Color.rgb(63, 65, 72));
            gc.fillRoundRect(x, y, width, 17, 5, 5);
            gc.setFill(color);
            gc.fillRoundRect(x, y, width * clamp(health, 0, 100) / 100.0, 17, 5, 5);
        }

        private void drawDamagePopups() {
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFont(Font.font("Consolas", FontWeight.BOLD, 28));
            for (DamagePopup popup : damagePopups) {
                double progress = popup.elapsed / DamagePopup.LIFETIME;
                double drawY = popup.y - progress * 44.0;
                double opacity = Math.max(0, 1.0 - progress);

                gc.setFill(Color.rgb(0, 0, 0, opacity * 0.78));
                gc.fillText(popup.text, popup.x + 2, drawY + 2);
                gc.setFill(Color.rgb(255, 49, 65, opacity));
                gc.fillText(popup.text, popup.x, drawY);
            }
            gc.setTextAlign(TextAlignment.LEFT);
        }

        private boolean isStartMessageVisible() {
            return countdownTimeLeft > 0 || goMessageTimeLeft > 0;
        }

        private String currentCountdownText() {
            if (countdownTimeLeft > 0) {
                return String.valueOf((int) Math.ceil(countdownTimeLeft));
            }
            return "Go";
        }

        private void drawStartBanner() {
            gc.setFill(Color.rgb(0, 0, 0, 0.50));
            gc.fillRect(0, 0, VIEW_WIDTH, VIEW_HEIGHT);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFill(countdownTimeLeft > 0 ? Color.WHITE : MENU_SELECTED_YELLOW);
            gc.setFont(Font.font("Consolas", FontWeight.BOLD, countdownTimeLeft > 0 ? 96 : 84));
            gc.fillText(currentCountdownText(), VIEW_WIDTH / 2, VIEW_HEIGHT / 2);
            gc.setTextAlign(TextAlignment.LEFT);
        }

        private void drawEndBanner() {
            gc.setFill(Color.rgb(0, 0, 0, 0.62));
            gc.fillRect(0, 0, VIEW_WIDTH, VIEW_HEIGHT);
            gc.setTextAlign(TextAlignment.CENTER);

            double boxX = endBoxX();
            double boxY = endBoxY();
            drawEndBox(boxX, boxY);
            drawShadowedText(endTitleText(), VIEW_WIDTH / 2, boxY + 82, endTitleFont, MENU_SELECTED_YELLOW);
            drawEndMenuButton(0, endOptionText(0));
            drawEndMenuButton(1, endOptionText(1));
            gc.setTextAlign(TextAlignment.LEFT);
        }

        private void drawEndBox(double boxX, double boxY) {
            for (int index = 5; index >= 1; index--) {
                gc.setStroke(Color.rgb(255, 216, 74, 0.06 * index));
                gc.setLineWidth(index * 3);
                gc.strokeRoundRect(boxX, boxY, END_BOX_WIDTH, END_BOX_HEIGHT, 12, 12);
            }

            gc.setFill(Color.rgb(8, 24, 58, 0.88));
            gc.fillRoundRect(boxX, boxY, END_BOX_WIDTH, END_BOX_HEIGHT, 10, 10);
            gc.setStroke(MENU_SELECTED_YELLOW);
            gc.setLineWidth(4);
            gc.strokeRoundRect(boxX, boxY, END_BOX_WIDTH, END_BOX_HEIGHT, 10, 10);
        }

        private String endTitleText() {
            if (rival.health <= 0 && player.health > 0) {
                return "VIT\u00d3RIA";
            }

            return "DERROTA";
        }

        private String endOptionText(int optionIndex) {
            if (optionIndex == 0) {
                return "TENTAR NOVAMENTE";
            }
            return "VOLTAR PARA DIFICULDADES";
        }

        private double endBoxX() {
            return (VIEW_WIDTH - END_BOX_WIDTH) / 2.0;
        }

        private double endBoxY() {
            return (VIEW_HEIGHT - END_BOX_HEIGHT) / 2.0;
        }

        private double endOptionX() {
            return (VIEW_WIDTH - END_MENU_BUTTON_WIDTH) / 2.0;
        }

        private double endOptionY(int optionIndex) {
            return endBoxY() + 142 + optionIndex * (END_MENU_BUTTON_HEIGHT + END_MENU_BUTTON_GAP);
        }

        private void drawEndMenuButton(int optionIndex, String label) {
            boolean active = optionIndex == selectedEndOption;
            double buttonX = endOptionX();
            double buttonY = endOptionY(optionIndex);

            gc.setFill(active ? Color.rgb(255, 216, 74, 0.16) : Color.rgb(5, 14, 36, 0.72));
            gc.fillRoundRect(buttonX, buttonY, END_MENU_BUTTON_WIDTH, END_MENU_BUTTON_HEIGHT, 8, 8);
            if (active) {
                gc.setStroke(MENU_SELECTED_YELLOW);
                gc.setLineWidth(3);
                gc.strokeRoundRect(buttonX, buttonY, END_MENU_BUTTON_WIDTH, END_MENU_BUTTON_HEIGHT, 8, 8);
            }

            drawShadowedText(label, VIEW_WIDTH / 2, buttonY + 36, endOptionFont, active ? MENU_SELECTED_YELLOW : Color.WHITE);
        }

        private void drawShadowedText(String text, double x, double y, Font font, Color fill) {
            gc.setFont(font);
            gc.setFill(Color.BLACK);
            gc.fillText(text, x - 2, y - 2);
            gc.fillText(text, x + 2, y - 2);
            gc.fillText(text, x - 2, y + 2);
            gc.fillText(text, x + 2, y + 2);
            gc.fillText(text, x - 2, y);
            gc.fillText(text, x + 2, y);
            gc.fillText(text, x, y - 2);
            gc.fillText(text, x, y + 2);
            gc.setFill(fill);
            gc.fillText(text, x, y);
        }

        private void drawEndMenuGlove() {
            double buttonX = (VIEW_WIDTH - END_MENU_BUTTON_WIDTH) / 2.0;
            double buttonY = endOptionY(selectedEndOption);
            double gloveWidth = MENU_GLOVE_WIDTH;
            double gloveHeight = MENU_GLOVE_HEIGHT;
            double gloveX = buttonX - MENU_GLOVE_FRAME_GAP - gloveWidth;
            double gloveY = buttonY + (END_MENU_BUTTON_HEIGHT - gloveHeight) / 2.0;

            if (endMenuGloveImage != null && !endMenuGloveImage.isError()) {
                gc.drawImage(endMenuGloveImage, gloveX, gloveY, gloveWidth, gloveHeight);
                return;
            }

            gc.setFill(MENU_SELECTED_YELLOW);
            gc.fillOval(gloveX + 8, gloveY + 8, gloveWidth - 16, gloveHeight - 16);
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(3);
            gc.strokeOval(gloveX + 8, gloveY + 8, gloveWidth - 16, gloveHeight - 16);
        }

        private double clamp(double value, double min, double max) {
            return Math.max(min, Math.min(max, value));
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

        private static final class DamagePopup {
            private static final double LIFETIME = 0.90;

            private final String text;
            private final double x;
            private final double y;
            private double elapsed;

            private DamagePopup(String text, double x, double y) {
                this.text = text;
                this.x = x;
                this.y = y;
            }

            private void update(double delta) {
                elapsed += delta;
            }

            private boolean isDone() {
                return elapsed >= LIFETIME;
            }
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

    private static final class MenuOption {
        private final int index;
        private final String textKey;
        private final StackPane root;
        private final Text mainText;
        private final Rectangle selectedFrame;
        private final List<Text> textLayers;
        private final Runnable action;

        private MenuOption(int index, String textKey, StackPane root, Text mainText, Rectangle selectedFrame, List<Text> textLayers, Runnable action) {
            this.index = index;
            this.textKey = textKey;
            this.root = root;
            this.mainText = mainText;
            this.selectedFrame = selectedFrame;
            this.textLayers = textLayers;
            this.action = action;
        }
    }

    private static final class LocalizedText {
        private final String key;
        private final String prefix;
        private final String suffix;
        private final Text text;

        private LocalizedText(String key, String prefix, String suffix, Text text) {
            this.key = key;
            this.prefix = prefix;
            this.suffix = suffix;
            this.text = text;
        }
    }

    private static final class OptionRow {
        private final int index;
        private final StackPane root;
        private final Rectangle selectedFrame;
        private final List<Text> highlightedTexts = new ArrayList<>();

        private OptionRow(int index, StackPane root, Rectangle selectedFrame, Text... highlightedTexts) {
            this.index = index;
            this.root = root;
            this.selectedFrame = selectedFrame;
            for (Text text : highlightedTexts) {
                this.highlightedTexts.add(text);
            }
        }
    }

    private static final class StepButton {
        private final int rowIndex;
        private final int buttonIndex;
        private final StackPane root;
        private final Rectangle frame;
        private final Text text;

        private StepButton(int rowIndex, int buttonIndex, StackPane root, Rectangle frame, Text text) {
            this.rowIndex = rowIndex;
            this.buttonIndex = buttonIndex;
            this.root = root;
            this.frame = frame;
            this.text = text;
        }
    }

    private static final class DifficultyCard {
        private final int index;
        private final String labelKey;
        private final StackPane root;
        private final Rectangle background;
        private final Text titleText;
        private final Text subtitleText;
        private final HBox starsRow;

        private DifficultyCard(int index, String labelKey, StackPane root, Rectangle background, Text titleText, Text subtitleText, HBox starsRow) {
            this.index = index;
            this.labelKey = labelKey;
            this.root = root;
            this.background = background;
            this.titleText = titleText;
            this.subtitleText = subtitleText;
            this.starsRow = starsRow;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
