/*
Christopher Walton
Doctor Kelvin Bryant
COMP 167.001

The card class represents one card in the game. It has three states:
flipped, matched, and position
*/
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class Card extends StackPane {


    private boolean flipped;
    private boolean matched;
    private String path;
    private Image image;
    private ImageView imageView;
    private int row, col;
    private int numRows, numCols;


    public Card() {
        flipped = false;
        matched = false;
        imageView = new ImageView();
        this.getChildren().add(imageView);
    }


    public Card(String path) {
        this();
        setPath(path);
    }


    public void flipCard() {
        if (!matched) {
            flipped = !flipped;
            this.getChildren().clear();

            if (flipped) {
                this.getChildren().add(imageView);
            } else {
                Image backImage = new Image("file:cardimages/back.png");
                ImageView backImageView = new ImageView(backImage);
                backImageView.setFitWidth(imageView.getFitWidth());
                backImageView.setFitHeight(imageView.getFitHeight());
                this.getChildren().add(backImageView);
            }
        }
    }



    public void setCardAndImageSize(int width, int height) {
        this.setPrefSize(width, height);
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
    }


    public void setPath(String path) {
        this.path = path;
        this.image = new Image("file:" + path);
        this.imageView.setImage(image);
    }


    public void setMatched() {
        matched = true;
        flipped = true;
    }


    public void setGridPos(int r, int c) {
        this.row = r;
        this.col = c;
    }


    public void setGridSize(int nr, int nc) {
        this.numRows = nr;
        this.numCols = nc;
    }


    public boolean isFlipped() {
        return flipped;
    }

    public void setFlipped(boolean flipped) {
        this.flipped = flipped;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    public String getPath() {
        return path;
    }

    public Image getImage() {
        return image;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getNumRows() {
        return numRows;
    }

    public int getNumCols() {
        return numCols;
    }
}
