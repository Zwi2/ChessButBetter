package application;


import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class Square extends StackPane {
    private int row;
    private int col;

    private ImageView iv;

    public Square(int row, int col) {
        this.row = row;
        this.col = col;
        
        //create the imageview for pieces, I well and truly have no clue why setsmooth and setcache are there
        iv = new ImageView(); 
        iv.setFitWidth(60);
        iv.setFitHeight(60);
        iv.setPreserveRatio(true);
        StackPane.setAlignment(iv, Pos.CENTER);
        iv.setSmooth(true);
        iv.setCache(true);
        getChildren().add(iv);

        setPrefSize(80, 80);

        //tile colors
        if ((row + col) % 2 == 0) {
            setStyle("-fx-background-color: #f0d9b5;");
        } else {
            setStyle("-fx-background-color: #b58863;");
        }
        
        setOnMouseClicked(e -> click(row, col));
    }


    public void setPiece(Piece piece) {
        if (piece == null) {
            iv.setImage(null);
            iv.setTranslateX(0);
            return;
        }


//        System.out.println(piece.getType() + " bounds: " +
//        	    iv.getBoundsInParent());
//        System.out.println(piece.getType() + " " + piece.getIcon().getWidth());
//        System.out.println(piece.getType() + " " + piece.getIcon().getHeight());
        //sets the image to nothing if no piece is present, sets the piece if it is
        //this is an abomination which proves that god is either not all loving, or impotent to alter the suffering taking place in his universe
        //dont touch the pawns. I resized them, I cropped them, I did everything, but these stupid pngs are always off center
                iv.setImage(piece.getIcon());
        if (piece.getType() == pieceType.PAWN) {
            iv.setTranslateX(-1.25);
        } else {
            iv.setTranslateX(0);
        }
    }

    public void highlight() {
    	//highlight color, used in Main
        setStyle("-fx-background-color: #82c882;");
    }
    public void resetSquares() {
    	//resets the tiles to their original colors, used in Main
        if ((row + col) % 2 == 0) {
            setStyle("-fx-background-color: #f0d9b5;");
        } else {
            setStyle("-fx-background-color: #b58863;");
        }
    }
    
    int row1 = -1;
    int col1 = -1;
    boolean isSelected = false;

    private void click(int row, int col) {

//        System.out.println(row + ", " + col);
        Piece clicked = Main.game.getPiece(row, col);

        if (!Main.isSelected) {
            if (clicked == null) return; //can't select empty square

            Main.row1 = row;
            Main.col1 = col;
            Main.isSelected = true;

            Main.resetColors();
            Main.highlightMoves(row, col);
        }
        else {
            Piece selected = Main.game.getPiece(Main.row1, Main.col1);

            if (clicked != null && clicked.getColor() == selected.getColor()) {
                Main.row1 = row;
                Main.col1 = col;
                Main.resetColors();
                Main.highlightMoves(row, col);
                return;
            }
          //attempt move
            if (Main.game.isValid(Main.row1, Main.col1, row, col)) {
                Main.game.move(Main.row1, Main.col1, row, col);
                Main.updateBoard();
            }

            Main.resetColors();
            Main.isSelected = false;

            //end game check
            String result = Main.game.endGame();
            if (result != null) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Game Over");
                alert.setHeaderText(null);
                alert.setContentText(result);
                alert.showAndWait();
            }
        }
    }}
    
