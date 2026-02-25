
public class Multi {

    public static void main(String[] args) {
        int twoD[][] = new int[4][5];  // 4 rows - 5 columns
        int twoDSwap[][] = new int[4][5];
        int i, j, k = 0;
        for (i = 0; i < 4; i++) {
            for (j = 0; j < 5; j++) {
                twoD[i][j] = k;
                k++;
            }
        }

        k = 0;

        for (i = 0; i < 5; i++) {
            for (j = 0; j < 4; j++) {
                twoDSwap[j][i] = k;
                k++;
            }
        }

        for (i = 0; i < 4; i++) {
            for (j = 0; j < 5; j++) {
                System.out.print(twoD[i][j] + " ");
            }
            System.out.println();
        }
       System.out.println("\nHere is swapped one \n");
        for (i = 0; i < 4; i++) {
            for (j = 0; j < 5; j++) {
                System.out.print(twoDSwap[i][j] + " ");
            }
            System.out.println();
        }
    }
}

/*
0 1 2 3 4 
5 6 7 8 9
10 11 12 13 14
15 16 17 18 19

Here is swapped one

0 4 8 12 16
1 5 9 13 17
2 6 10 14 18
3 7 11 15 19
*/