package Sorting;

public class BinarySearch{
    public static void main(String[] args) {
        int[] a = {-1,0,3,5,9,12};
        int target = 0;
        int ans = search(a,target);
        System.out.println(ans);
    }

    public static int search(int[] nums, int target) {
       int n = nums.length;
       int lo = 0, hi = n-1;

       while(lo<=hi){
        int mid = (lo+hi)/2;
        if(nums[mid]==target) return mid;
        else if (nums[mid]<target) lo = mid + 1;
        else hi = mid - 1;
       }
       return -1;
    }
}