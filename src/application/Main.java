package application;
	

import java.awt.Point;
import java.util.List;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;


public class Main extends Application {
	private static Square[][] boardSquares = new Square[8][8];
    public static void highlightMoves(int row, int col) {

        List<Point> moves = game.getSafeMoves(row, col);

        for (Point p : moves) {
            boardSquares[p.x][p.y].highlight();
        }
    }
    public static int row1 = -1;
    public static int col1 = -1;
    public static boolean isSelected = false;
    static Game game = new Game();
   
    public static void updateBoard() {
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                boardSquares[i][j].setPiece(game.getPiece(i, j));
            }
        }
    }
    public static void resetColors() {
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                boardSquares[i][j].resetSquares();
            }
        }
    }
    

	@Override
	public void start(Stage primaryStage) {
				
		try {
			BorderPane root = new BorderPane();
			GridPane board = new GridPane();
			
			for (int row = 0; row < 8; row++) {
			    for (int col = 0; col < 8; col++) {
			        Square square = new Square(row, col);
			        board.add(square, col, row);
			        boardSquares[row][col] = square;
			    }
			}
//			Image image = new Image("file:src/application/pieces/debug.png");
			Image image = new Image(
				    getClass().getResource("/application/pieces/icon.jpg").toExternalForm()
				);
			primaryStage.getIcons().add(image);
			
			root.setCenter(board);
			Scene scene = new Scene(root,640,640);
			primaryStage.setScene(scene);
			primaryStage.show();
			
			updateBoard();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
