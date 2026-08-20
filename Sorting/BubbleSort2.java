package Sorting;
//Apply bubble sort in reverse order
public class BubbleSort2 {
    public static void main(String[] args) {
        int[] arr={-5, -2, 6, 7, 2, 0, 7, 2};
        int n = arr.length;
        print(arr);

         for(int j=0; j<=n-1;j++){
            int swaps = 0;
            for(int i=0; i<n-1-j; i++){
            if(arr[i]<arr[i+1]){
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
                swaps++;
            }
            }
            if(swaps==0) break;
            print(arr);
        }

        System.out.println("Sortted array:");
        print(arr);
        
    }

    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    }

