package Sorting;

public class P13SingleAmongDoubles {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,3,3,4,5,5,6,6};
        int m = single(arr);
        System.out.println(m);
    }

    public static int single(int[] arr) {
        if(arr.length == 1) return arr[0];
        if(arr[0]!= arr[1]) return arr[0];
        if(arr[arr.length-1]!=arr[arr.length-2]) return arr[arr.length-1];
        int lo = 0, hi = arr.length - 1;
        
        while(lo <=hi){
            int mid = lo+(hi-lo)/2;
            if(arr[mid]!=arr[mid-1] && arr[mid]!=arr[mid+1]) return arr[mid];
            int f = mid, s = mid;
            if(arr[mid]==arr[mid-1]) f = mid -1;
            else s = mid +1;
            int leftCount = f-lo;
            int rightCount = hi - s;
            if(leftCount%2 == 0) lo = s+1;
            else hi = f-1;
        }
        return 9876;
        
    }
}
