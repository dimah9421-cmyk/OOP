package dimah_d_ivt_25.javafx_playing_card;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class WindowController {
    @FXML
    private Label rand_label;
    @FXML
    private TextField texting;

    @FXML
    protected void onRandomButton() {
        Playing_card card = new Playing_card();
        String s = card.toString();
        texting.setText("Добро пожаловать " + s);
    }
}
