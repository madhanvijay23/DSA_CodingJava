import java.util.Scanner;
public class SymmetricPattern{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++){
            for (int j = 1; j <=i; j++){
                System.out.print(j+" ");
            }
            for (int k = 1; k <= 2*n - 2*i; k++){
                System.out.print("  ");
            }
            for (int l = 1; l <= i; l++){

                System.out.print(i - (l-1)+" ");
            }
            System.out.println();
        }
        
    }
}