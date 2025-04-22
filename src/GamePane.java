/*
Christopher Walton
Doctor Kelvin Bryant
COMP 167.001

Handles the logic of the game, like the levels, exiting of the game, and
the clicking of the cards.
 */
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;

public class GamePane extends BorderPane {

    private CardGridPane cardGridPane;
    private HBox statusPane;
    private HBox commandPane;

    private Button newGameButton;
    private Button exitButton;
    private ComboBox<String> levelSelector;
    private Label turnsLabel;
    private Label timerLabel;

    private int rows;
    private int cols;
    private int numClicks;
    private int numMatched;

    private Card clickedCardOne;
    private Card clickedCardTwo;

    private int cardSize;


    public GamePane() {
        this(100);
    }


    public GamePane(int cardSize) {
        this.cardSize = cardSize;
        setupGamePane();
    }


    private void setupGamePane() {
        cardGridPane = new CardGridPane(cardSize);
        this.setCenter(cardGridPane);

        setupStatusPane();
        setupCommandPane();

        this.setTop(commandPane);
        this.setBottom(statusPane);

        registerCardListeners();
    }


    private void setupStatusPane() {
        statusPane = new HBox(20);
        turnsLabel = new Label("Turns: 0");
        timerLabel = new Label("Time: 0s");
        statusPane.getChildren().addAll(turnsLabel, timerLabel);
    }


    private void setupCommandPane() {
        commandPane = new HBox(20);

        levelSelector = new ComboBox<>();
        levelSelector.getItems().addAll(
                "Level 1: 2x3", "Level 2: 2x4", "Level 3: 4x4",
                "Level 4: 4x6", "Level 5: 6x6", "Level 6: 8x8"
        );
        levelSelector.setValue("Level 3: 4x4");

        newGameButton = new Button("New Game");
        exitButton = new Button("Exit");


        exitButton.setOnAction(e -> System.exit(0));


        newGameButton.setOnAction(e -> newGame());

        commandPane.getChildren().addAll(levelSelector, newGameButton, exitButton);
    }


    public void newGame() {
        numClicks = 0;
        numMatched = 0;
        clickedCardOne = null;
        clickedCardTwo = null;


        String selected = levelSelector.getValue();

        switch (selected) {
            case "Level 1: 2x3" -> { rows = 2; cols = 3; }
            case "Level 2: 2x4" -> { rows = 2; cols = 4; }
            case "Level 3: 4x4" -> { rows = 4; cols = 4; }
            case "Level 4: 4x6" -> { rows = 4; cols = 6; }
            case "Level 5: 6x6" -> { rows = 6; cols = 6; }
            case "Level 6: 8x8" -> { rows = 8; cols = 8; }
            default -> { rows = 4; cols = 4; }
        }

        cardGridPane.initCards(rows, cols);
        turnsLabel.setText("Turns: 0");

        registerCardListeners();
    }


    private void registerCardListeners() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Card card = cardGridPane.getCard(r, c);
                if (card != null) {
                    card.setOnMouseClicked(event -> handleCardClick(card));
                }
            }
        }
    }


    private void handleCardClick(Card card) {
        if (card.isMatched() || card.isFlipped() || numClicks == 2) {
            return;
        }

        card.flipCard();
        numClicks++;

        if (numClicks == 1) {
            clickedCardOne = card;
        } else if (numClicks == 2) {
            clickedCardTwo = card;


            javafx.animation.PauseTransition pause = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(0.5));
            pause.setOnFinished(e -> checkForMatch());
            pause.play();
        }
    }


    private void checkForMatch() {
        if (clickedCardOne != null && clickedCardTwo != null) {
            if (clickedCardOne.getPath().equals(clickedCardTwo.getPath())) {
                clickedCardOne.setMatched();
                clickedCardTwo.setMatched();
                numMatched++;


                if (numMatched == (rows * cols) / 2) {
                    turnsLabel.setText("Turns: " + (numMatched));

                    return;
                }
            } else {
                clickedCardOne.flipCard();
                clickedCardTwo.flipCard();
            }
            clickedCardOne = null;
            clickedCardTwo = null;

            turnsLabel.setText("Turns: " + (numMatched));
        }
        numClicks = 0;
    }
}

