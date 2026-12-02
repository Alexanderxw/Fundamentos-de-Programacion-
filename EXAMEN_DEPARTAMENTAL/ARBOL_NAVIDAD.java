package EXMANE_DEP;

public class ARBOL_NAVIDAD {
    public static void main(String[] args) {
        char[][] arbol = new char[10][10];

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                arbol[i][j] = ' ';
            }
        }
        arbol[0][4] = '*';
        arbol[1][3] = '*';
        arbol[1][4] = '*';
        arbol[1][5] = '*';
        arbol[2][2] = '*';
        arbol[2][3] = '*';
        arbol[2][4] = '*';
        arbol[2][5] = '*';
        arbol[2][6] = '*';
        arbol[3][3] = '*';
        arbol[3][4] = '*';
        arbol[3][5] = '*';
        arbol[4][2] = '*';
        arbol[4][3] = '*';
        arbol[4][4] = '*';
        arbol[4][5] = '*';
        arbol[4][6] = '*';
        arbol[5][1] = '*';
        arbol[5][2] = '*';
        arbol[5][3] = '*';
        arbol[5][4] = '*';
        arbol[5][5] = '*';
        arbol[5][6] = '*';
        arbol[5][7] = '*';
        arbol[6][0] = '*';
        arbol[6][1] = '*';
        arbol[6][2] = '*';
        arbol[6][3] = '*';
        arbol[6][4] = '*';
        arbol[6][5] = '*';
        arbol[6][6] = '*';
        arbol[6][7] = '*';
        arbol[6][8] = '*';
        for (int i = 7; i < 10; i++) {
            for (int j = 3; j <= 5; j++) {
                arbol[i][j] = '*';
            }
        }
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(arbol[i][j]);
            }
            System.out.println();
        }
    }
}