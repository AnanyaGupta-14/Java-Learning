package Sorting;

public class P8DecendingOrderBinarySearch {
    public static void main(String[] args) {
         int[] a = {90,80,70,60,50,40,30,20,10};
        int target = 40;
        int ans = search(a,target);
        System.out.println(ans);
    }

    public static int search(int[] nums, int target) {
       int n = nums.length;
       int lo = n-1, hi = 0;

       while(lo>=hi){
        int mid = (lo+hi)/2;
        if(nums[mid]==target) return mid;
        else if (nums[mid]<target) lo = mid - 1;
        else hi = mid + 1;
       }
       return -1;
    }
    
}
