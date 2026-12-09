public static void main(String args[]){
    Scanner sc  = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n  = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    int Min = nums[0];
    for (int i = 1; i < n; i++){
        if(nums[i]<Min){
            Min = nums[i];
        }
    }
    System.out.println("The Minimum Element of the Array : "+Min);
    
}