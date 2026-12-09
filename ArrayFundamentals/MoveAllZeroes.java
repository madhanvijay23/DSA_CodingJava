import java.util.Arrays;
import java.util.Scanner;

public class MoveAllZeroes{
    static void moveZeroes(int[] nums){
        int i = 0;
        int n= nums.length;
        for (int j = 0; j < n; j++){
            if(nums[j]!=0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Array Size : ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println();
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    
    }
}