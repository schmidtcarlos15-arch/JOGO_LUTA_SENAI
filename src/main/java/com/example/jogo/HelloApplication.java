package com.example.jogo;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class HelloApplication extends Application {

    private static final double WINDOW_WIDTH = 1408;
    private static final double WINDOW_HEIGHT = 768;
    private static final double MAIN_MENU_TOP_OFFSET = -70;
    private static final double MAIN_MENU_VERTICAL_SHIFT = 34;
    private static final double DIFFICULTY_CARD_WIDTH = 380;
    private static final double DIFFICULTY_CARD_HEIGHT = 240;
    private static final String MAIN_MENU_BACKGROUND = "/com/example/jogo/assets/menu-main-reference.png";
    private static final String SECONDARY_BACKGROUND = "/com/example/jogo/assets/background_ring.png";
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
        carregarImagemFundo(MAIN_MENU_BACKGROUND);
        criarMenuPrincipal();
        criarTelaDificuldade();
        criarTelaOpcoes();
        criarTelaJogoPlaceholder();
        mostrarMenuPrincipal();

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.setOnKeyPressed(this::handleKeyPress);
        scene.setOnMouseMoved(e -> handleMouseMove(e.getSceneX(), e.getSceneY()));
        scene.setOnMouseDragged(e -> handleMouseMove(e.getSceneX(), e.getSceneY()));
        scene.setOnMouseClicked(e -> root.requestFocus());

        java.net.URL cssUrl = getClass().getResource("/com/example/jogo/menu.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        primaryStage.setTitle("Box Digitor");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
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
        gamePlaceholderLayer.setPickOnBounds(false);
        gamePlaceholderLayer.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        gamePlaceholderLayer.setVisible(false);
        gamePlaceholderLayer.setManaged(false);

        Rectangle blueOverlay = new Rectangle(WINDOW_WIDTH, WINDOW_HEIGHT);
        blueOverlay.setFill(SCREEN_BLUE_OVERLAY);
        blueOverlay.setMouseTransparent(true);

        Rectangle messageFrame = new Rectangle(900, 120);
        messageFrame.setArcWidth(10);
        messageFrame.setArcHeight(10);
        messageFrame.setFill(PANEL_DARK_BLUE);
        messageFrame.setStroke(BLUE_STROKE);
        messageFrame.setStrokeWidth(4);
        messageFrame.setEffect(new DropShadow(20, Color.rgb(60, 155, 255, 0.38)));

        Text message = criarTextoLocalizado("GAME_SCREEN_COMING_SOON", 0, 0, 30, MENU_SELECTED_YELLOW);
        message.setStroke(Color.BLACK);
        message.setStrokeWidth(2);
        message.setTextAlignment(TextAlignment.CENTER);

        StackPane messageBox = new StackPane(messageFrame, message);
        messageBox.setPickOnBounds(false);

        gamePlaceholderLayer.getChildren().addAll(blueOverlay, messageBox);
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
        atualizarTelaOpcoes();
    }

    private void decreaseMusicVolume() {
        musicVolume = limitarVolume(musicVolume - 1);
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
        mostrarTelaJogoPlaceholder();
    }

    private void mostrarMenuPrincipal() {
        currentScreen = Screen.MAIN_MENU;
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
        currentScreen = Screen.DIFFICULTY;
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
        currentScreen = Screen.OPTIONS;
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

    private void mostrarTelaJogoPlaceholder() {
        currentScreen = Screen.GAME_PLACEHOLDER;
        carregarImagemFundo(SECONDARY_BACKGROUND);
        mainMenuLayer.setVisible(false);
        mainMenuLayer.setManaged(false);
        difficultyLayer.setVisible(false);
        difficultyLayer.setManaged(false);
        optionsLayer.setVisible(false);
        optionsLayer.setManaged(false);
        gamePlaceholderLayer.setVisible(true);
        gamePlaceholderLayer.setManaged(true);
        root.requestFocus();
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
