package TicTacToe;
import java.util.*;

public class Game {
    public static int winner(char a[][]){
        int count=0;
        for(int i=0;i<3;i++){
            int x=0;
            int o=0;
            for(int j=0;j<3;j++){
                if(a[i][j]=='o'){
                    o++;
                }
                if(a[i][j]=='x'){
                    x++;
                }
            }
            count+=(x+o);
            if(x==3){
                return 0;
            }
            if(o==3){
                return 1;
            }
        }
        for(int i=0;i<3;i++){
            int x=0;
            int o=0;
            for(int j=0;j<3;j++){
                if(a[j][i]=='o'){
                    o++;
                }
                if(a[j][i]=='x'){
                    x++;
                }
            }
            if(x==3){
                return 0;
            }
            if(o==3){
                return 1;
            }
        }
        if(a[0][0]=='x'&&a[1][1]=='x'&&a[2][2]=='x'){
            return 0;
        }
        if(a[0][0]=='o'&&a[1][1]=='o'&&a[2][2]=='o'){
            return 1;
        }
        return -count;
    }
    public static boolean check(char a[][],int r,int c){
        if(r>=0&&r<3&&c>=0&&c<3&&a[r][c]=='\u0000'){
            return true;
        }
        return false;
    }
    public static void game(char a[][],int f,String n1,String n2){
        Scanner sc=new Scanner(System.in);
        if(f==0){
            System.out.println(n1+" turn to play");
        }
        else{
            System.out.println(n2+" turn to play");
        }
        System.out.println("Please enter the cell row and column");
        int row=sc.nextInt();
        int col=sc.nextInt();
        boolean check=check(a,row-1,col-1);
        if(!check){
            System.out.println("Invalid cell");
            System.out.println("Please enter the correct cell");
            game(a,f,n1,n2);
        }
        else{
            a[row-1][col-1]=(f==0)?'x':'o';
            System.out.print("+---+---+---+");
            System.out.println();
            for(int i=0;i<3;i++){
                System.out.print("|");
                for(int j=0;j<3;j++){
                    System.out.print(" ");
                    System.out.print((a[i][j]!='\u0000')?a[i][j]:" ");
                    System.out.print(" |");
                }
                System.out.println();
                System.out.println("+---+---+---+");
            }
            int win=winner(a);
            //System.out.println(win+" winner");
            if(win==0||win==-9){
                System.out.println("The Winner is "+n1);
                return;
            }
            else if(win==1){
                System.out.println("The Winner is "+n2);
                return;
            }
            else {
                game(a,1-f,n1,n2);
            }
        }
    }
    public static void ins(){
        System.out.println("-> Player 1 will start the Game first turn.");
        System.out.println("-> You can choose any cell in the Toe board.");
        System.out.println("-> The choosen cell must be in the Toe board and it should be empty.");
        System.out.println("-> The game winner is declared based on this:\n 1.if one player has all cells in same column or row or diagonal.");
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter player 1 Name:");
        String n1=sc.next();
        System.out.println("please enter player 2 Name:");
        String n2=sc.next();
        System.out.println("Do you want the instructions: 1.Yes 2.No");
        int ins=sc.nextInt();
        if(ins==1){
            ins();
        }
        while(true){
        System.out.println("Excited to Play the Game");
        System.out.println("Type start...");
        String s=sc.next();
        char a[][]=new char[3][3];
        int f=0;
        if(s.equals("start")){
            game(a,f,n1,n2);
            System.out.println("Want to play one more Game: Type Yes or No");
            String next=sc.next();
            if(next.equals("No")){
                break;
            }
        }
        else{
            System.out.println("Try again");
        }
     }
    }
}
