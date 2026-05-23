package com.example.memlibrary;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.util.ArrayList;
import java.util.List;

public class HelloController {

    @FXML
    Button iconButton1, playButton;
    @FXML
    ImageView mainImageView;
    @FXML
    TextArea descriptionArea;
    @FXML
    VBox iconContainer;

    MediaPlayer mediaPlayer;

    private final List<MediaItem> items = new ArrayList<>();

    private MediaItem currentItem;


    @FXML
    public void initialize(){
        createItems();
        createIcons();
    }

    private void createItems() {
        items.add(new MediaItem("Штани за 40 гривень",
                "/images/40grn.png",
                "Штани за 40 гривень — український інтернет-мем, що виник у 2014 році та символізує роздратування від пошкодження чи втрати дешевої, але цінної та надійної речі. Фраза часто використовується для вираження комічної фрустрації щодо дрібних невдач у повсякденному житті, підкреслюючи економічну реальність багатьох українців, де недорогі покупки з секонд-хендів чи ринків набувають особливої ваги",
                "/audio/40grn.mp3"));
        items.add(new MediaItem("9 чи 10",
                "/images/9chi10.png",
                "Мем «9 чи 10, не чує баба» — це популярний український інтернет-мем, що базується на гумористичному аудіозаписі телефонної розмови між диспетчером поліції та літньою жінкою, яка недочуває.",
                "/audio/9chi10.mp3"));
        items.add(new MediaItem("Кровосісі",
                "/images/krivosisi.png",
                "«Кровосісі» — один із найвідоміших політичних мемів в історії незалежної України. Він виник у червні 2010 року через специфічну вимову тогочасного прем'єр-міністра Миколи Азарова, який намагався читати тексти українською мовою без належного її знання",
                "/audio/krovosisi.mp3"));
        items.add(new MediaItem("Сокіабле",
                "/images/sociable.png",
                "Слово «сокіабле» — це популярний український інтернет-мем, який виник через неправильне читання англійського слова sociable (вимовляється як «соушебл»), що означає товариський або дружелюбний",
                "/audio/40grn.mp3"));
        items.add(new MediaItem("Я не з такої сім'ї",
                "/images/meme.png",
                "Фраза «Я не з такої сім'ї, як другі. Я із багатої!» — це культовий український інтернет-мем, який став вірусним після репортажу 2016 року",
                "/audio/40grn.mp3"));
        items.add(new MediaItem("5Б",
                "/images/mamas2.png",
                "«5-Б і вчителька» — це популярний сюжет для шкільних мемів у ТікТок та YouTube Shorts, де зазвичай висміюють комічні, галасливі або абсурдні ситуації у класі. Оскільки 5-й клас є перехідним етапом (діти перейшли з початкової школи до старшої, де багато різних вчителів), у таких відео часто показують контраст між суворими викладачами та некерованими учнями",
                "/audio/40grn.mp3"));
        items.add(new MediaItem("Отдай сало",
                "/images/salo.png",
                "Мем «Отдай сало!» — це культове вірусне відео, яке з'явилося в мережі ще у 2013 році",
                "/audio/40grn.mp3"));
    }

    private void createIcons(){
        for (MediaItem item : items) {

            ImageView icon = new ImageView(new Image(getClass().getResourceAsStream(item.getImagePath())));
            icon.setFitWidth(90);
            icon.setFitHeight(60);
            icon.setPreserveRatio(true);

            Button button = new Button(item.getTitle());
            button.setGraphic(icon);
            button.setContentDisplay(ContentDisplay.TOP);
            button.getStyleClass().add("menu-button");

            button.setOnAction(event -> showItem(item));
            button.setPrefSize(120, 80);
            iconContainer.getChildren().add(button);
            button.getStyleClass().add("menu-button");

        }
    }

    private void showItem(MediaItem item) {
            currentItem = item;
            mainImageView.setImage(new Image(getClass().getResourceAsStream(item.getImagePath())));
            descriptionArea.setText(item.getDescription());

    }


    public void playAudio(ActionEvent event) {

        if (currentItem == null){
            return;
        }

        try {

            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            String audio = getClass().getResource(currentItem.getAudioPath()).toExternalForm();
            Media media = new Media(audio);
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
