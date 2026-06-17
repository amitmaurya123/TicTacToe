import java.util.UUID;

public class User {
    private String id;
    private String name;
    private PlayingPiece playingPiece;

    public User(String name, PlayingPiece playingPiece){
        id = UUID.randomUUID().toString().substring(0,4);
        this.name = name;
        this.playingPiece = playingPiece;
    }

    public void setPlayingPiece(PlayingPiece playingPiece) {
        this.playingPiece = playingPiece;
    }

    public String getId() {
        return id;
    }

    public PlayingPiece getPlayingPiece() {
        return playingPiece;
    }

    public String getName() {
        return name;
    }
}
