package application;

import javafx.scene.image.Image;
import java.io.InputStream;

public enum pieceType {

    KING("/application/pieces/white_king.png", "/application/pieces/black_king.png"),
    QUEEN("/application/pieces/white_queen.png", "/application/pieces/black_queen.png"),
    ROOK("/application/pieces/white_rook.png", "/application/pieces/black_rook.png"),
    BISHOP("/application/pieces/white_bishop.png", "/application/pieces/black_bishop.png"),
    KNIGHT("/application/pieces/white_knight.png", "/application/pieces/black_knight.png"),
    PAWN("/application/pieces/white_pawn.png", "/application/pieces/black_pawn.png");

    private final Image whiteImage;
    private final Image blackImage;

    pieceType(String whitePath, String blackPath) {
        this.whiteImage = loadImage(whitePath);
        this.blackImage = loadImage(blackPath);
    }

    private Image loadImage(String path) {
        InputStream stream = getClass().getResourceAsStream(path);

        if (stream == null) {
            throw new RuntimeException("image not found: " + path +
                "\nmake sure it exists in your resources folder.");
        }

        return new Image(stream);
    }

    public Image getImage(pieceColor color) {
        return (color == pieceColor.WHITE) ? whiteImage : blackImage;
    }
}