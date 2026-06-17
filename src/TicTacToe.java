import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TicTacToe {
    public static void main(String[] args) {
        PlayingPiece X = new PlayingPiece(PieceType.X);
        PlayingPiece O = new PlayingPiece(PieceType.O);

        User amit = new User("Amit", X);
        User bhavishya = new User("Bhavishya", O);

        Board board = Board.getInstance(3);

        Queue<User> players = new LinkedList<>();
        players.add(amit);
        players.add(bhavishya);

        board.setPlayers(players);
        board.playGame();
    }
}