public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    System.out.print("position : ");
    int position = sc.nextInt();
    System.out.print("value : ");
    int value = sc.nextInt();
    int k = n+1;
    int[] nums = new int[k];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    for (int i = n; i > position; i--){
        nums[i] = nums[i-1];
    }
    nums[position] = value;
    for(int i = 0; i < k; i++){
        System.out.print(nums[i]);
    }

}