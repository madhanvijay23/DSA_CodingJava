public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    System.out.print("Target : ");
    int target = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    int index = -1;
    for (int i = 0; i < n; i++){
        if(nums[i] == target){
            index = i;
            break;
        }
    }
    System.out.println("The index of "+target+" : "+index);
}