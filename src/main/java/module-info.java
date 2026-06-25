module com.example.jogo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.prefs;
    requires java.desktop;
    requires mp3spi;
    requires jlayer;
    requires tritonus.share;


    opens com.example.jogo to javafx.fxml;
    exports com.example.jogo;
}
