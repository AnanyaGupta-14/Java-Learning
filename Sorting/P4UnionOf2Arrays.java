package Sorting;

import java.util.ArrayList;
import java.util.Collections;

public class P4UnionOf2Arrays {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {1, 2, 3, 6, 7};
         ArrayList<Integer> ans = new ArrayList<>();
        int n= a.length;
        int m = b.length;
        int i=0, j=0;
        
        while(i<n && j<m){
            if(a[i]==b[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1)!=a[i]){
                    ans.add(a[i]);
                }
                i++;
                j++;
            }
            
            else if(a[i]<b[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1)!=a[i]){
                    ans.add(a[i]);
                }
                i++;
            }
            
            else if(a[i]>b[j]){
                if(ans.isEmpty() || ans.get(ans.size()-1)!=b[j]){
                    ans.add(b[j]);
                }
                j++;
            }
        }
        
        while(i<n){
            if(ans.isEmpty() || ans.get(ans.size()-1)!=a[i]){
                ans.add(a[i]);
            }
            i++;
        }
        
        while(j<m){
            if(ans.isEmpty() || ans.get(ans.size()-1)!=b[j]){
                ans.add(b[j]);
            }
            j++;
        }
        
        Collections.sort(ans);
        System.out.println(ans);
    }
}
