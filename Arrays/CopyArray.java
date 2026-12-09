public static void main(String args[]){
    Scanner sc  = new Scanner(System.in);
    System.out.print("Array Size:");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++){
        arr[i] = nums[i];
    }
    for( int x:arr){
        System.out.println(x);
    }

}