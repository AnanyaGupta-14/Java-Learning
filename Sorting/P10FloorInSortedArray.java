package Sorting;

public class P10FloorInSortedArray {
    public static void main(String[] args) {
        int[] arr = {1,2,8,10,10,12,19};
        int x = 11;
        int a = findFloor(arr, x);
        System.out.println(a);
    }

    public static int findFloor(int[] arr, int x) {
        // code here
        int lo = 0;
        int hi = arr.length -1;
        int index = -1;
        
        while(lo<=hi){
            int mid =(lo+hi)/2;
            if(arr[mid]>x) hi = mid-1;
            else if(arr[mid]<=x) {
                index = mid;
                lo = mid +1;
            }
        }
        return index;
    }
}
