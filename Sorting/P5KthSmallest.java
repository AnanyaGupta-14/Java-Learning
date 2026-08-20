package Sorting;

public class P5KthSmallest {
    public static void main(String[] args) {
        int arr[] =  {10, 5, 4, 3, 48, 6, 2, 33, 53, 10};
        int k = 4;
        int ans = kthSmallest(arr, k);
        System.out.print(k+"th Smallest integer in the given array is: ");
        System.out.println(ans);
    }

    public static int kthSmallest(int[] arr, int k) {
        // Code here
        int n = arr.length;
        for(int i=0; i<k; i++){
            int min = Integer.MAX_VALUE;
            int mindex = -1;
            for(int j=i; j<n; j++){
                if(arr[j]<min){
                    min = arr[j];
                    mindex= j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[mindex];
            arr[mindex] = temp;
        }
        return  arr[k-1];
    }
}
