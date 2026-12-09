public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("ArraySize : ");
    int n = sc.nextInt();
    int[] nums1 = new int[n];
    for (int i = 0; i < n; i++){
        nums1[i] = sc.nextInt();
    }
    System.out.println();
    int[] nums2 = new int[n];
    for (int i = 0; i < n; i++){
        nums2[i] = sc.nextInt();
    }
    System.out.println();
    int[] nums3 = new int[n*2];
    for (int i = 0; i < n; i++){
        nums3[i] = nums1[i];
    }
    for (int i = 0; i < n; i++){
        nums3[i+n]  = nums2[i];
    }
    for (int x: nums3){
        System.out.print(x+" ");
    }

}