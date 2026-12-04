//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner input = new Scanner(System.in);
//        char ticTacToeGame[][] = new char[3][3];
    char ticTacToeGame[][] = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
//    char ticTacToeGame[][] = {{'e', 'e', 'e'}, {'e', 'e', 'e'}, {'e', 'e', 'e'}};
    boolean ttt = true;
    int round;
    int iSize = 3;
    int jSize = 3;
    boolean human = true;
    boolean poiotionUsed;
    boolean tryAgin = true;
    boolean gamefinsh = true;
    boolean howWin = false;
    int indxRow;
    int indxCol;
    displayGameBoard(ticTacToeGame, iSize, jSize);

    while (gamefinsh) {
        if (human) {
            System.out.print("select empty row: ");
            indxRow = input.nextInt();
            System.out.print("select empty column: ");
            indxCol = input.nextInt();
        } else {
            indxRow = (int) (Math.random() * 3);
            indxCol = (int) (Math.random() * 3);
        }

        poiotionUsed = checkvalidPosition(ticTacToeGame, indxRow, indxCol);
        tryAgin = true;
        while (tryAgin) {
            if (poiotionUsed) {
                selectPosition(human, ticTacToeGame, indxRow, indxCol);
                human = !human;
                tryAgin = false;
            } else {
                tryAgin = false;
                if (human)
                    System.err.println("Select clear postion");
            }
        }
        displayGameBoard(ticTacToeGame, iSize, jSize);
        gamefinsh = gameFinshed(ticTacToeGame, iSize, jSize);
        howWin = checkHowWin(ticTacToeGame, iSize, jSize);
        if (!gamefinsh || howWin)
            break;
    }
}
//    for (int i = 0; i < 1000; i++) {
//        computerRow = (int) (Math.random() * 4);
//        computerCol = (int) (Math.random() * 4);
//        System.out.println("[" + computerRow + "][" + computerCol + "]");
//    }

//    while (poiotionUsed) {
//        System.out.println("here!!!");
//        poiotionUsed = checkPoition(ticTacToeGame, 0, 0);
//        if (!poiotionUsed)
//            break;
//    }
//        System.out.println("How many round you want to play");
//        System.out.print("enter 1 to One round or 2 to Two rounds: ");
//        while (ttt) {
//            round = input.nextInt();
//            if (round != 1 || round != 2)
//                System.out.print("input should by between 1 and 2: ");
//            if (round == 1 || round == 2) {
//                ttt = false;
//
//
//            }
//        }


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
        ticTacToe[indxRow][indxCol] = 'x';
    else
        ticTacToe[indxRow][indxCol] = 'o';
}

public boolean checkHowWin(char ticTacToe[][], int iSize, int jSize) {
    boolean playerWin = false;
    for (int i = 0; i < iSize; i++) {
        for (int j = 0; j < jSize; j++) {
            if (ticTacToe[0][0] != ' ' && ticTacToe[0][0] == ticTacToe[1][1] && ticTacToe[1][1] == ticTacToe[2][2]) {
                System.out.println("you wint: " + ticTacToe[0][0] + " " + i + " " + j);
                playerWin = true;
                break;
            }
        }
    }
    return playerWin;
}