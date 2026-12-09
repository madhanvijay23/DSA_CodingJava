import java.util.Arrays;
import java.util.Scanner;
public class LeftRotatebyReverse{
    static void reverse(int[] nums, int start, int end) {
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("Arraysize : ");
    int n = sc.nextInt();
    System.out.print("K : ");
    int k = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    k = k%n;
    
    reverse(nums,0,k-1);
    reverse(nums, k,n-1);
    reverse(nums,0,n-1);
    

    System.out.print(Arrays.toString(nums));

}
}
