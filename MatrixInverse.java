import java.util.Scanner;
public class MatrixInverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
                double[][]arr=new double[2][2];
                System.out.println("Enter 4 matrix elements:");
        for(int i=0;i<2;i++) {
            for(int j=0;j<2;j++) {
                arr[i][j]=sc.nextDouble();
            }
        }
        double det=(arr[0][0]*arr[1][1])-(arr[0][1]*arr[1][0]);
        System.out.println("Determinant="+det);
            if(det!=0) {
            System.out.println("Inverse matrix:");
            System.out.println(arr[1][1]/det+""+(-arr[0][1])/det);
            System.out.println((-arr[1][0])/det+" "+arr[0][0]/det);
        }
        else {
             System.out.println("Inverse does not exist");
        }
        sc.close();
    } 
}

