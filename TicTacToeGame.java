import java.util.Scanner;

class TicTacToeGame
{
    public static char table[][] =
    {
       {' ', ' ', ' '},
       {' ', ' ', ' '},
       {' ', ' ', ' '} 
    };

    public static void main(String arg[])
    {
        Scanner scannerObj = new Scanner(System.in);
        ///////////////////////////////////////////
        int iRow = 0, iColumn = 0;
        boolean bGameEnd = false, bPlayAgain = false;
        char cCurrentPlayer = '\0';
        ///////////////////////////////////////////

        do
        {
            resetTable();
            bGameEnd = false;
            cCurrentPlayer = 'X';

            while(!bGameEnd)
            {
                printTable();
                System.out.println("player "+cCurrentPlayer+" enter your move (row[1-3] column[1-3])");
                iRow = scannerObj.nextInt() -1;
                iColumn = scannerObj.nextInt() -1 ;

                if(isValidMove(iRow, iColumn))
                {
                    table[iRow][iColumn] = cCurrentPlayer;

                    if(checkWin(cCurrentPlayer))
                    {
                        printTable();
                        System.out.println("player "+cCurrentPlayer+" wins !");
                        bGameEnd = true;
                    }
                    else if(isBoardFull())
                    {
                        printTable();
                        System.out.println("It's a draw !");
                        bGameEnd = true;
                    }
                    else
                    {
                        cCurrentPlayer = (cCurrentPlayer == 'X') ? 'O' : 'X';
                    }
                }
                else
                {
                    System.out.println("This move is inValid !! Try Again.");
                }
            }
            System.out.println("Do you want to play Again: (yes/no)");
            bPlayAgain = scannerObj.next().equalsIgnoreCase("yes");
        }
        while(bPlayAgain);
        System.out.println("Thank you for playing the 'Tic Tac Toe' Game.");
    }

    public static void resetTable()
    {
        for(int i = 0; i<3; i++)
        {
            for(int j = 0; j<3; j++)
            {
                table[i][j] =' ';
            }
        }
    }

    public static void printTable()
    {
        System.out.println("-------------");
        for(int i = 0; i<3; i++)
        {
            System.out.print("| ");
            for(int j = 0; j<3; j++)
            {
                System.out.print(table[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static boolean isBoardFull()
    {
        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 3; j++)
            {
                if(table[i][j] == ' ')
                {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isValidMove(int iRow, int iColumn)
    {
        boolean bRet = false;

        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 3; j++)
            {
                if(table[iRow][iColumn] == ' ')
                {
                    bRet = true;
                }
            }
        }
        return bRet;
    }

    // check row, column, diagonal
    public static boolean checkWin(char cPlayer)
    {
        boolean bRet = false;
        
        for(int i = 0; i<3; i++)
        {
            for(int j = 0; j<3; j++)
            {
                if(
                    (table[0][0] == cPlayer && table[1][1] == cPlayer && table[2][2] == cPlayer) || 
                    (table[0][2] == cPlayer && table[1][1] == cPlayer && table[2][0] == cPlayer) ||
                    (table[i][0] == cPlayer && table[i][1] == cPlayer && table[i][2] == cPlayer) ||
                    (table[0][j] == cPlayer && table[1][j] == cPlayer && table[2][j] == cPlayer)
                    )
                {
                    bRet = true;
                }
            }
        }
        return bRet;
    }
}