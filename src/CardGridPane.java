/*
Christopher Walton
Doctor Kelvin Bryant
COMP 167.001

This class handles the grid placement of each card using a Double Array of Cards,
and manages the placement of the card images.
 */

import javafx.scene.layout.GridPane;
import java.util.ArrayList;
import java.util.Collections;

public class CardGridPane extends GridPane {

    private Card[][] cards;
    private ArrayList<String> cardList;
    private final int MAXROWS = 8;
    private final int MAXCOLS = 8;
    private int currentRows;
    private int currentCols;
    private int cardSize;


    public CardGridPane() {
        this(64);
    }


    public CardGridPane(int cardSize) {
        this.cardSize = cardSize;
        this.cards = new Card[MAXROWS][MAXCOLS];
        this.cardList = new ArrayList<>();
        initializeGrid();
    }


    private void initializeGrid() {
        for (int row = 0; row < MAXROWS; row++) {
            for (int col = 0; col < MAXCOLS; col++) {
                Card card = new Card();
                card.setCardAndImageSize(cardSize, cardSize);
                cards[row][col] = card;
                this.add(card, col, row);
            }
        }
    }


    public void setCardImages() {
        int index = 0;
        for (int row = 0; row < currentRows; row++) {
            for (int col = 0; col < currentCols; col++) {
                if (index < cardList.size()) {
                    cards[row][col].setPath(cardList.get(index));
                    index++;
                }
            }
        }
    }


    public void shuffleImages() {
        Collections.shuffle(cardList);
    }


    public Card getCard(int r, int c) {
        if (r >= 0 && r < MAXROWS && c >= 0 && c < MAXCOLS) {
            return cards[r][c];
        }
        return null;
    }


    public void initCards(int rows, int cols) {
        this.currentRows = rows;
        this.currentCols = cols;

        int numPairs = (rows * cols) / 2;
        createCardImageList(numPairs);

        ArrayList<String> tempList = new ArrayList<>();
        for (String path : cardList) {
            tempList.add(path);
            tempList.add(path);
        }

        cardList = tempList;
        shuffleImages();
        setCardImages();

        for (int row = 0; row < MAXROWS; row++) {
            for (int col = 0; col < MAXCOLS; col++) {
                if (row >= rows || col >= cols) {
                    cards[row][col].setDisable(true);
                    cards[row][col].setVisible(false);
                } else {
                    cards[row][col].setDisable(false);
                    cards[row][col].setVisible(true);


                    cards[row][col].setFlipped(true);
                    cards[row][col].flipCard();
                }
            }
        }
    }



    public void createCardImageList(int size) {
        cardList.clear();
        for (int i = 1; i <= size; i++) {
            String path = "cardimages/image_" + i + ".png";
            cardList.add(path);
        }
    }


    public int getCurrentRows() {
        return currentRows;
    }

    public void setCurrentRows(int currentRows) {
        this.currentRows = currentRows;
    }

    public int getCurrentCols() {
        return currentCols;
    }

    public void setCurrentCols(int currentCols) {
        this.currentCols = currentCols;
    }
}
