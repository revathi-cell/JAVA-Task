import java.util.Scanner;
public class Rotate {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[][]arr= new int[3][3];
        int[][] rotate = new int[3][3];
        System.out.println("Enter 9 elements:");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                rotate[j][2-i]=arr[i][j];
            }
        }
        System.out.println("Rotated matrix:");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(rotate[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}


