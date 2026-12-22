
import java.util.Scanner;

public class HaldDiamond{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");

        int n = sc.nextInt();
        for (int i = 1; i <= 2*n - 1; i++){
            int point = i;
            if (i>n) {
                point = 2*n-i;
            }
            for (int j = 1; j <=point; j++){
                System.out.print("* ");

            }
            System.out.println();
        }
    }
}