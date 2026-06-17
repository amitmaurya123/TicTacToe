import java.util.UUID;

public class PlayingPiece {
    private String id;
    private PieceType pieceType;

    public PlayingPiece(PieceType pieceType){
        id = UUID.randomUUID().toString().substring(0,4);
        this.pieceType = pieceType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public PieceType getPieceType() {
        return pieceType;
    }

    public void setPieceType(PieceType pieceType) {
        this.pieceType = pieceType;
    }
}
