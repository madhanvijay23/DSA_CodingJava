public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int i = 0; i < n; i++){
        nums[i] = sc.nextInt();
    }
    System.out.println();
    int odd = 0;
    int even = 0;
    for (int i = 0; i < n; i++){
        if(nums[i]%2 == 0){
            even++;
        }
        else {
            odd++;
        }
    }
    System.out.println("count of Odd : "+odd);
    System.out.println("Count of Even : "+even);

}