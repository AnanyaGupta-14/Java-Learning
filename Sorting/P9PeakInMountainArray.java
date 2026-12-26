package Sorting;

public class P9PeakInMountainArray {
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, 4, 5, 6, 8, 6, 2, 1};
        int a = peakIndex(arr);
        System.out.println(a);
    }

    public static int peakIndex(int[] arr){
        int n = arr.length;
        int lo = 1, hi= n-2;

        while(lo<=hi){
            int mid = (lo + hi)/2;

            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]) return mid;
            else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]) lo = mid+1;
            else hi = mid -1;
        }

        return 34958433;
    }
}
