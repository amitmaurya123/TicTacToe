import java.util.UUID;

public class Cell {
    private String id;
    private PlayingPiece playingPiece;

    public Cell(){
        this.id = UUID.randomUUID().toString().substring(0,4);
        playingPiece = new PlayingPiece(PieceType.$);
    }

    public PlayingPiece getPlayingPiece() {
        return playingPiece;
    }

    public void setPlayingPiece(PlayingPiece playingPiece) {
        this.playingPiece = playingPiece;
    }
}
