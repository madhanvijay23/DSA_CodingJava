public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    int largest = Integer.MIN_VALUE;
    int Secondlargest = Integer.MIN_VALUE;

    for (int i = 0; i < n; i++){
        if(nums[i]>largest){
            Secondlargest = largest;
            largest = nums[i];
        }
        else if(nums[i]<largest && nums[i]>Secondlargest){
            Secondlargest  = nums[i];
        }   
    }
    if(Secondlargest == 0){
        System.out.println("No Second largest");
    }
    else{
        System.out.println("Secondlargest : "+Secondlargest);
    }
}