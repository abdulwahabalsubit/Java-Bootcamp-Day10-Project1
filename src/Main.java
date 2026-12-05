//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner input = new Scanner(System.in);
//        char ticTacToeGame[][] = new char[3][3];
    char ticTacToeGame[][] = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};

    boolean gameIsRun = true;
    int round = 0;
    int iSize = 3;
    int jSize = 3;
    int totalX = 0;
    int totalO = 0;
    int XWin = 0;
    int OWin = 0;
    boolean human = true;
    boolean poiotionUsed;
    boolean tryAgin = true;
    boolean gamefinsh = true;
    boolean howWin = false;
    int indxRow;
    int indxCol;
    System.out.print("How many round you want play enter [1] or [3]: ");
    while (true) {
        round = input.nextInt();
        if (round == 1 || round == 3)
            break;
        else
            System.out.print("your input should be [1] or [3]: ");
    }
    displayGameBoard(ticTacToeGame, iSize, jSize);
    for (int i = 0; i < round; i++) {
        while (gamefinsh) {
            if (human) {
                while (true) {
                    System.out.print("select empty row: ");
                    indxRow = input.nextInt();
                    System.out.print("select empty column: ");
                    indxCol = input.nextInt();
                    if ((indxRow >= 0 && indxRow <= 2) && (indxCol >= 0 && indxCol <= 2))
                        break;
                    else
                        System.out.println("your input should be between [0] and [2]: ");
                }
            } else {
                indxRow = (int) (Math.random() * 3);
                indxCol = (int) (Math.random() * 3);
            }
            System.out.println();
            poiotionUsed = checkvalidPosition(ticTacToeGame, indxRow, indxCol);
            tryAgin = true;
            while (tryAgin) {
                if (poiotionUsed) {
                    selectPosition(human, ticTacToeGame, indxRow, indxCol);
                    human = !human;
                    tryAgin = false;
                } else {
                    tryAgin = false;
                    if (human) {
                        System.err.println("Select empty position");
                        System.out.println();
                    }
                }
            }

            displayGameBoard(ticTacToeGame, iSize, jSize);
            gamefinsh = gameFinshed(ticTacToeGame, iSize, jSize);
            howWin = checkHowWin(ticTacToeGame, round, XWin, OWin);
//        howWin = checkHowWin(ticTacToeGame, iSize, jSize);
            if (!gamefinsh || howWin) {
                resetGame(ticTacToeGame, iSize, jSize);
                human = true;
                if (round == 3 )
                    System.out.println("new round!!");
                break;
            }
        }
    }
}


public void displayGameBoard(char ticTacToe[][], int iSize, int jSize) {
    for (int i = 0; i < iSize; i++) {
        for (int j = 0; j < jSize; j++) {
            System.out.print("[" + ticTacToe[i][j] + "]");
        }
        System.out.println();
    }
    System.out.println("-----------------------------------");
}

public boolean checkvalidPosition(char[][] ticTacToe, int indx1, int indx2) {
    if (ticTacToe[indx1][indx2] == ' ')
        return true;
    else
        return false;
}

public boolean gameFinshed(char[][] ticTacToe, int iSize, int jSize) {
    int availablePostion = 0;

    for (int i = 0; i < iSize; i++) {
        for (int j = 0; j < jSize; j++) {
            if (ticTacToe[i][j] == ' ')
                availablePostion++;
        }
    }
    if (availablePostion > 0)
        return true;
    else
        return false;
}

public void selectPosition(boolean human, char ticTacToe[][], int indxRow, int indxCol) {
    if (human)
        ticTacToe[indxRow][indxCol] = 'X';
    else
        ticTacToe[indxRow][indxCol] = 'O';
}

public boolean checkHowWinOld(char ticTacToe[][], int iSize, int jSize) {
    boolean playerWin = false;

    for (int i = 0; i < iSize; i++) {
        for (int j = 0; j < jSize; j++) {
            if (ticTacToe[0][0] != ' ' && ticTacToe[0][0] == ticTacToe[1][1] && ticTacToe[1][1] == ticTacToe[2][2]) {
                System.out.println("you the winner: " + ticTacToe[0][0] + " " + i + " " + j);
                playerWin = true;
                break;
            }
        }
    }
    return playerWin;
}


public boolean checkHowWin(char ticTacToe[][], int round, int XWin, int OWin) {
    boolean playerWin = false;
    char winnerIs = ' ';
    for (int i = 0; i < 3; i++) {
        if (ticTacToe[i][0] != ' ' && ticTacToe[i][0] == ticTacToe[i][1] && ticTacToe[i][1] == ticTacToe[i][2]) {
            winnerIs = ticTacToe[i][0];
            System.out.println(ticTacToe[i][0] + " you the winner");
            playerWin = true;
            if (round == 3 && winnerIs == 'X')
                XWin++;
            else if (round == 3 && winnerIs == 'O')
                OWin++;
            break;
        }
        if (ticTacToe[0][i] != ' ' && ticTacToe[0][i] == ticTacToe[1][i] && ticTacToe[1][i] == ticTacToe[2][i]) {
            winnerIs = ticTacToe[0][i];
            System.out.println(ticTacToe[0][i] + " you the winner");
            playerWin = true;
            if (round == 3 && winnerIs == 'X')
                XWin++;
            else if (round == 3 && winnerIs == 'O')
                OWin++;
            break;
        }
        if (ticTacToe[0][0] != ' ' && ticTacToe[0][0] == ticTacToe[1][1] && ticTacToe[1][1] == ticTacToe[2][2]) {
            winnerIs = ticTacToe[0][0];
            System.out.println(ticTacToe[0][0] + " you the winner");
            playerWin = true;
            if (round == 3 && winnerIs == 'X')
                XWin++;
            else if (round == 3 && winnerIs == 'O')
                OWin++;
            break;
        }
        if (ticTacToe[0][2] != ' ' && ticTacToe[0][2] == ticTacToe[1][1] && ticTacToe[1][1] == ticTacToe[2][0]) {
            winnerIs = ticTacToe[0][2];
            System.out.println(ticTacToe[0][2] + " you the winner");
            playerWin = true;
            if (round == 3 && winnerIs == 'X')
                XWin++;
            else if (round == 3 && winnerIs == 'O')
                OWin++;
            break;
        }
    }

    if ((XWin > 1 || OWin > 1) && round > 2) {
        System.out.println("X: " + XWin);
        System.out.println("O: " + OWin);
    }
    return playerWin;
}

public void resetGame(char ticTacToe[][], int iSize, int jSize) {
    for (int i = 0; i < iSize; i++) {
        for (int j = 0; j < jSize; j++) {
            ticTacToe[i][j] = ' ';
        }
    }
}