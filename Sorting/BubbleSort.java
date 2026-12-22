public class BubbleSort{
    public static void main(String args[]){
        int[] nums = {20,40,50,10,30};
        for (int i = 1; i <= nums.length -1; i++){
            for (int j = 1; j <= nums.length -i; j++){
                if(nums[j-1]>nums[j]){
                    int temp = nums[j-1];
                    nums[j-1] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        for (int i = 0; i<nums.length; i++){
            System.out.print(nums[i]+" ");
        }
    }
}