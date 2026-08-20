package Sorting;
import java.util.Arrays;
//Find kth smallest element when duplicates are present
public class P6KthSmallestII {
  public static void main(String[] args) {
    int[] arr = {5,1,4,4,2,1,1,7};
    int k = 3;

    Arrays.sort(arr);

    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }

    System.out.println();
    System.out.print(k+"th smallest integer is: ");
    int a = arr[0];
    for(int i =1; i<arr.length; i++){
        if(arr[i]!=a){
            k--;
            a = arr[i];
        }
        if(k==1){
            break;
        }
    }
    System.out.println(a);
  }     
}
