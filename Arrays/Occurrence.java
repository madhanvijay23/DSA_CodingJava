public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.print("target : ");
    int target = sc.nextInt();
    System.out.println();
    int count  = 0;
    for (int i = 0; i < n; i++){
        if(nums[i]==target){
            count++;
        }
    }
    System.out.println("The Count of "+target+" : "+count);
}