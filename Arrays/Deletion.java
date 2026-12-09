import java.util.Scanner;
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize :");
    int n = sc.nextInt();
    System.out.print("target :");
    int target = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    for(int i = target+1; i < n; i++){
        nums[i-1] = nums[i]; 
    }
    n--;
    for(int i = 0; i < n; i++){
        System.out.print(nums[i] +" ");
    }

}