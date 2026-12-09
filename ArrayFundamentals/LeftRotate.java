public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    System.out.print("K : ");
    int k = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    k = k%n;
    for (int i = 0; i < k; i++){
        int temp = nums[0];
        for (int j  = 1; j < n; j++){
            nums[j-1] = nums[j];    
        }    
        nums[n-1] = temp;
    }
    for (int i = 0; i < n; i++){
        System.out.print(nums[i]+" ");
    }

}