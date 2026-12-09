import java.util.Scanner;
public static void main(String args[]){
    Scanner sc  = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    for (int i = 0; i < n-1; i++){
        for (int j = 1; j < n-i; j++){
            if(nums[j-1]<nums[j]){
                int temp = nums[j-1];
                nums[j-1]= nums[j];
                nums[j] = temp;
            }
        }
    }
    for (int i = 0; i < n; i++){
        System.out.print(nums[i]+" ");
    }


}