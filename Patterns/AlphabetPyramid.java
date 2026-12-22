import java.util.Scanner;
public class AlphabetPyramid{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++){
            for (int j = 0; j < n-(i+1); j++){
                System.out.print("  ");
            }
            
            for (char k = 'A'; k < 'A'+(2*i-1); k++){
                int mid = k/2;
                int val = 1;
                if(k>mid){
                    System.out.print(k - val);
                    val++;
                }
                else{
                System.out.print(k+" ");
                }
            }
            System.out.println();
        }
    }
}