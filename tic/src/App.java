import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class App {
    
    static ArrayList<Integer> PlayerPositions = new ArrayList<Integer>();
    static ArrayList<Integer> cpuPositions = new ArrayList<Integer>();
    public static void main(String[] args) throws Exception {
        
        char[][] gameBoard = {{' ','|',' ','|',' '},
        {'-','+','-','+','-'},
        {' ','|',' ','|',' '},
        {'-','+','-','+','-'},
        {' ','|',' ','|',' '}};
        
        
    while(true){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter placement");
        int PlayerPos= scan.nextInt();
        while (PlayerPositions.contains(PlayerPos)|| cpuPositions.contains(PlayerPositions)) {
            System.out.println("Postion Taken");
            PlayerPos=scan.nextInt();
        }
        
      placepiece(gameBoard, PlayerPos, "player");

      String res1=checkWinner();
      if(res1.length()>0){
        System.out.println(res1);
        break;
        }

      Random rand=new Random();
      int cpuPos= rand.nextInt(9)+1;
      while (PlayerPositions.contains(cpuPos)|| cpuPositions.contains(cpuPos)) {
            cpuPos= rand.nextInt(9)+1;
        }
      placepiece(gameBoard, cpuPos, "cpu");
        printGameBoard(gameBoard);
    String res=checkWinner();
        if(res.length()>0){
        System.out.println(res);
        break;
        }
}
    }
public static void printGameBoard(char[][] gameBoard){
    for(char[] row : gameBoard){
            for (char c: row){
            System.out.print(c);
        }
    
        System.out.println( );
    }
}
public static void placepiece(char[][] gameBoard, int pos, String user){
    char symbol=' ';
    if(user.equals("player")){
        symbol='X';
        PlayerPositions.add(pos);
    }else if(user.equals("cpu")){
        symbol='O';
        cpuPositions.add(pos);
    }

 
    switch(pos)
        {
            case 1:
                 gameBoard[0][0]=symbol;
                 break;
            case 2:
                 gameBoard[0][2]=symbol;
                 break;
            case 3:
                 gameBoard[0][4]=symbol;
                 break;
            case 4:
                 gameBoard[2][0]=symbol;
                 break;
            case 5:
                 gameBoard[2][2]=symbol;
                 break;
            case 6:
                 gameBoard[2][4]=symbol;
                 break;
            case 7:
                 gameBoard[4][0]=symbol;
                 break;
            case 8:
                 gameBoard[4][2]=symbol;
                 break;
            case 9:
                 gameBoard[4][4]=symbol;
                 break;
            default:
                 break;
                 
        }
}
public static String checkWinner() {

    List topRow= Arrays.asList(1, 2, 3);
    List midRow= Arrays.asList(4, 5, 6);
    List botRow= Arrays.asList(7, 8, 9);
    List leftCOl= Arrays.asList(1, 4, 7);
    List midCol= Arrays.asList(2, 5, 8);
    List rightCol= Arrays.asList(3, 6, 9);
    List cross1= Arrays.asList(1, 5, 9);
    List cross2= Arrays.asList(7, 5, 3);


    List<List> winning = new ArrayList<List>();
    winning.add(topRow);
    winning.add(midRow);
    winning.add(botRow);
    winning.add(leftCOl);
    winning.add(midCol);
    winning.add(rightCol);
    winning.add(cross1);
    winning.add(cross2);

    for(List l: winning){
        if(PlayerPositions.containsAll(l)){
            return "YOu Win!";

        }
        else if(cpuPositions.containsAll(l)){
            return "You Lose!";
        }
        else if(PlayerPositions.size()+cpuPositions.size()==9){
            return "It's a Tie!";
        }
    }
    


    return "";
}
}
