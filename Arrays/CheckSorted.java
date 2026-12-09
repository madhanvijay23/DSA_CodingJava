public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Array Size: ");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++) {
        nums[i] = sc.nextInt();
    }
    System.out.println();
    boolean Sorted = true;
    for (int i = 1; i < n; i++) {
        if(nums[i-1]>nums[i]){
            Sorted = false;
            break;
        }
    }
    if(Sorted){
        System.out.println("Array is Sorted");
    }
    else{
        System.out.println("Array is Not Sorted");
    }
    System.out.println();
    
}