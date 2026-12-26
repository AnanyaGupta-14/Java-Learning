package Sorting;

public class P11MaxCountofPosNeg {
    public static void main(String[] args) {
        int[] arr  = {-3,-2,-1,0,0,1,2,3,4};
        int m = maximumCount(arr);
        System.out.println(m);
    }

    public static int maximumCount(int[] nums) {
        int lo = 0;
        int hi = nums.length;

        while(lo<hi){
            int mid = (lo+hi)/2;
            if(nums[mid]<0) lo = mid+1;
            else{
                hi = mid;
            }
        }
        int neg = lo;

        lo = 0;
        hi = nums.length;

        while(lo<hi){
            int mid = (lo+hi)/2;
            if(nums[mid]<=0) lo = mid+1;
            else hi = mid;
        }

        int pos = nums.length - lo;

        return Math.max(pos, neg);
    }
}
