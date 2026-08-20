package Sorting;

public class SelectionSort2 {
    public static void main(String[] args) {
        int[] arr = {-5, -2, 6, 7, 2, 0, 7, 2};
        int n = arr.length;
        print(arr);

        for(int i=n-1; i>=0; i--){
            int max = Integer.MIN_VALUE;
            int maxdex = -1;
            for(int j=i; j>=0; j--){
                if(arr[j]>max){
                    max = arr[j];
                    maxdex= j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[maxdex];
            arr[maxdex] = temp;
        }


        print(arr);
    }

    public static void print(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}


