package Sorting;
import java.util.ArrayList;

public class P7FirstAndLastOccurence{
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 5, 5, 5, 67, 123, 125};
        int k = 5;
        
        System.out.println(find(a, k));
    }

    public static ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        
        int lo = 0;
        int hi = arr.length -1;
        int index = -1;

        while(lo<=hi){
            int mid = (lo + hi)/2;
            if(arr[mid]>x) hi = mid -1;
            else if (arr[mid]<x) lo = mid +1;
            else{
                index = mid;
                hi = mid -1;
            }
        }
        
        ans.add(index);
        
        lo = 0;
        hi = arr.length -1;
        int ind = -1;

        while(lo<=hi){
            int mid = (lo + hi)/2;
            if(arr[mid]>x) hi = mid -1;
            else if (arr[mid]<x) lo = mid +1;
            else{
                ind = mid;
                lo = mid +1;
            }
        }
        
        ans.add(ind);
        
        return ans;
    }
}
