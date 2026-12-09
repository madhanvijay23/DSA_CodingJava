import java.util.Scanner;
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    int maxi = Integer.MIN_VALUE;
    for (int i = 0;  i < n; i++){
        if(nums[i]>maxi){
            maxi = nums[i];
        }
    }
    System.out.print("The Maximum element of thr array : "+maxi);
}