import java.util.Scanner;
public class Aphabet{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");

        int n = sc.nextInt();
        for (int i = 0; i < n; i++){
            for (char j = 'A'; j <=i+'A'; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}