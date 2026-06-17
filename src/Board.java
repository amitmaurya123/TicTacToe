import java.util.*;

public class Board {
    private int sizeOfBoard;
    private List<List<Cell>> board;

    public void setPlayers(Queue<User> players) {
        this.players = players;
    }

    private Queue<User> players;

    private static Board instance;

    private Board(int sizeOfBoard) {
        this.sizeOfBoard = sizeOfBoard;
        this.board = new ArrayList<>();
        this.players = new LinkedList<>();

        for (int i=0;i<sizeOfBoard;i++){
            List<Cell> row = new ArrayList<>();
            for(int j=0; j<sizeOfBoard; j++) {
                row.add(new Cell());
            }
            board.add(row);
        }
    }

    public static Board getInstance(int sizeOfBoard){
        if(instance == null){
            instance = new Board(sizeOfBoard);
        }
        return instance;
    }

    public void playGame(){
        Scanner sc = new Scanner(System.in);
        int cnt = 0;
        int i, j;
        while (cnt < sizeOfBoard*sizeOfBoard){
            User currentPlayer = players.peek();
            players.poll();
            do {
                System.out.println(currentPlayer.getName() + " turn");
                System.out.println("Please enter your position: ");
                i = sc.nextInt();
                j = sc.nextInt();
            } while (setPlayingPiece(i, j, currentPlayer) == false);
            printBoard();
            if(checkForWin(i,j,currentPlayer)) break;

            players.add(currentPlayer);
            cnt++;
            if(cnt == sizeOfBoard*sizeOfBoard) {
                System.out.println("GAME DRAW!!");
            }
        }
    }

    public boolean setPlayingPiece(int i, int j, User user){
        PlayingPiece playingPiece = user.getPlayingPiece();

        if(i < 0 || i > sizeOfBoard || j < 0 || j > sizeOfBoard) {
            System.out.println("Not a valid position ---> " + i + " , " + j);
            return false;
        }

        if(board.get(i).get(j).getPlayingPiece().getPieceType() == PieceType.$){
            board.get(i).get(j).setPlayingPiece(playingPiece);
            System.out.println("Piece ----> " + playingPiece.getPieceType().name() + " placed at ---> " + i + " , " + j);
            return true;
        }
        System.out.println("Not empty position ---> " + i + " , " + j);
        return false;
    }

    private void printBoard(){
        System.out.println("----------------------------------");
        for(int i=0; i<sizeOfBoard; i++){
            for(int j=0; j<sizeOfBoard; j++){
                PlayingPiece playingPiece = board.get(i).get(j).getPlayingPiece();
                String placeholder = "";
                if(playingPiece.getPieceType() != PieceType.$){
                    placeholder = playingPiece.getPieceType().name();
                }

                System.out.print(placeholder + "  ");
            }
            System.out.println();
        }
        System.out.println("----------------------------------");
    }

    private boolean checkForWin(int i, int j, User user) {
        PlayingPiece playingPiece = user.getPlayingPiece();
        if(checkRowForWin(i,playingPiece) || checkColForWin(j,playingPiece) ||
                checkRightToLeftDiagForWin(playingPiece) || checkLeftToRightDiagForWin(playingPiece)) {
            System.out.println("Player " + user.getName() + " won the game!!!");
            return true;
        }
        return false;
    }

    private boolean checkRightToLeftDiagForWin(PlayingPiece playingPiece) {
        for(int i=0; i<sizeOfBoard; i++){
            if(!board.get(i).get(sizeOfBoard-1-i).getPlayingPiece().getPieceType().equals(playingPiece.getPieceType())) return false;
        }
        return true;
    }

    private boolean checkLeftToRightDiagForWin(PlayingPiece playingPiece) {
        for(int i=0; i<sizeOfBoard; i++){
            if(!board.get(i).get(i).getPlayingPiece().getPieceType().equals(playingPiece.getPieceType())) return false;
        }
        return true;
    }

    private boolean checkColForWin(int j, PlayingPiece playingPiece) {
        for(int i=0;i<sizeOfBoard;i++){
            if(!board.get(i).get(j).getPlayingPiece().getPieceType().equals(playingPiece.getPieceType())) return false;
        }
        return true;
    }

    private boolean checkRowForWin(int i, PlayingPiece playingPiece) {
        for(int j=0;j<sizeOfBoard;j++){
            if(!board.get(i).get(j).getPlayingPiece().getPieceType().equals(playingPiece.getPieceType())) return false;
        }
        return true;
    }


}
