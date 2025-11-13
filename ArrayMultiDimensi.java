public class ArrayMultiDimensi {
    public static void main(String[] args) {
        int [][] matriksA = {
            {2,3,4,7},
            {3,1,5,9},

        };
        int matriksB[][]={
            {3,4,5,7},
            {0,8,1,2}
        };
        System.out.println("matriks A");

        for (int i = 0; i < matriksA.length; i++) {
            for (int j = 0; j < matriksA[i].length; j++) {
                System.out.print(matriksA[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("matriks B");
        for (int i = 0; i < matriksB.length; i++) {
            for (int j = 0; j < matriksB[i].length; j++) {
                System.out.print(matriksB[i][j] + " ");
            }
            System.out.println();
        
    }
    for (int i = 0; i < matriksA.length; i++) {
        for (int j = 0; j < matriksA[i].length; j++) {
            System.out.print(matriksA[i][j]+ matriksB[i][j]+ "   ");
        }
    System.out.println("");
    }
    }
}