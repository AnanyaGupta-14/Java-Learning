package Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class P3CommonElement {
    public static void main(String[] args) {
        int[] a = {3, 4, 2, 2, 4};
        int[] b = {3, 2, 2, 7};

        ArrayList<Integer> ans = new ArrayList<>();
        int i=0, j=0;
        int n= a.length;
        int m = b.length;
        Arrays.sort(a);
        Arrays.sort(b);
        while(i<n && j<m){
            if(a[i]==b[j]){
                ans.add(a[i]);
                i++;
                j++;
            }
            else if(a[i]>b[j]){
                j++;
            }
            
            else{
                i++;
            }
        }
        
        Collections.sort(ans);
        System.out.println(ans);
    }
}
