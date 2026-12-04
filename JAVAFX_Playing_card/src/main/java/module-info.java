module dimah_d_ivt_25.javafx_playing_card {
    requires javafx.controls;
    requires javafx.fxml;


    opens dimah_d_ivt_25.javafx_playing_card to javafx.fxml;
    exports dimah_d_ivt_25.javafx_playing_card;
}