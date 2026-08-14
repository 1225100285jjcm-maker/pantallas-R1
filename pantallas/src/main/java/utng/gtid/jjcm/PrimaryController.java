package utng.gtid.jjcm;

import java.util.Arrays;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class PrimaryController {

    private static final String SONG_STYLE =
            "-fx-background-color: transparent; -fx-background-radius: 10px; "
            + "-fx-border-color: transparent; -fx-border-radius: 10px; -fx-border-width: 2.5px; "
            + "-fx-padding: 0 16 0 20; -fx-cursor: hand; -fx-focus-color: transparent; "
            + "-fx-faint-focus-color: transparent;";
    private static final String SELECTED_SONG_STYLE =
            "-fx-background-color: rgba(27, 38, 83, 0.28); -fx-background-radius: 10px; "
            + "-fx-border-color: #d92fc8; -fx-border-radius: 10px; -fx-border-width: 2.5px; "
            + "-fx-padding: 0 16 0 20; -fx-cursor: hand; "
            + "-fx-effect: dropshadow(gaussian, rgba(214, 42, 199, 0.32), 5, 0.1, 0, 0); "
            + "-fx-focus-color: transparent; -fx-faint-focus-color: transparent;";
    private static final String UTILITY_STYLE =
            "-fx-background-color: transparent; -fx-text-fill: #39ddd8; "
            + "-fx-font-size: 32px; -fx-cursor: hand;";
    private static final String ACTIVE_UTILITY_STYLE =
            "-fx-background-color: transparent; -fx-text-fill: #70fff8; -fx-font-size: 32px; "
            + "-fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(57, 221, 216, 0.60), 6, 0.25, 0, 0);";

    @FXML private TextField searchField;
    @FXML private Label artistLabel;
    @FXML private Label currentTimeLabel;
    @FXML private Label totalTimeLabel;
    @FXML private Slider progressSlider;
    @FXML private Button playPauseButton;
    @FXML private Button repeatButton;
    @FXML private Button shuffleButton;
    @FXML private Button song1Button;
    @FXML private Button song2Button;
    @FXML private Button song3Button;
    @FXML private Button song4Button;
    @FXML private Button song5Button;

    private List<Button> songButtons;
    private boolean playing = true;
    private boolean repeatActive = true;
    private boolean shuffleActive;
    private int selectedSongIndex;

    @FXML
    private void initialize() {
        songButtons = Arrays.asList(song1Button, song2Button, song3Button, song4Button, song5Button);
        progressSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                currentTimeLabel.setText(formatTime(newValue.intValue())));
    }

    @FXML
    private void togglePlayback() {
        playing = !playing;
        playPauseButton.setText(playing ? "\u2161" : "\u25B6");
    }

    @FXML private void selectSong1() { selectSong(song1Button, 220); }
    @FXML private void selectSong2() { selectSong(song2Button, 162); }
    @FXML private void selectSong3() { selectSong(song3Button, 210); }
    @FXML private void selectSong4() { selectSong(song4Button, 227); }
    @FXML private void selectSong5() { selectSong(song5Button, 198); }

    private void selectSong(Button selectedButton, int durationInSeconds) {
        songButtons.forEach(button -> button.setStyle(SONG_STYLE));
        selectedButton.setStyle(SELECTED_SONG_STYLE);
        selectedSongIndex = songButtons.indexOf(selectedButton);
        progressSlider.setMax(durationInSeconds);
        progressSlider.setValue(0);
        totalTimeLabel.setText(formatTime(durationInSeconds));
        playing = true;
        playPauseButton.setText("\u2161");
    }

    private String formatTime(int seconds) {
        return String.format("%02d:%02d", seconds / 60, seconds % 60);
    }

    @FXML
    private void toggleRepeat() {
        repeatActive = !repeatActive;
        repeatButton.setStyle(repeatActive ? ACTIVE_UTILITY_STYLE : UTILITY_STYLE);
    }

    @FXML
    private void toggleShuffle() {
        shuffleActive = !shuffleActive;
        shuffleButton.setStyle(shuffleActive ? ACTIVE_UTILITY_STYLE : UTILITY_STYLE);
    }

    @FXML
    private void previousTrack() {
        moveSelection(-1);
    }

    @FXML
    private void nextTrack() {
        moveSelection(1);
    }

    private void moveSelection(int offset) {
        int next = (selectedSongIndex + offset + songButtons.size()) % songButtons.size();
        int[] durations = {220, 162, 210, 227, 198};
        selectSong(songButtons.get(next), durations[next]);
    }

    @FXML
    private void search() {
        String query = searchField.getText().trim();
        artistLabel.setText(query.isEmpty() ? "Selena Gomez" : query);
    }

    @FXML private void goHome() { }
    @FXML private void showMusic() { }
    @FXML private void showPlaylist() { }
    @FXML private void signOut() { }
    @FXML private void showMore() { }
    @FXML private void showMixer() { }
}
