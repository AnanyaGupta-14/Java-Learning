package Sorting;

public class P14ArrangingCoins {
    public static void main(String[] args) {
        int n = 8;
        int a = arrangeCoins(n);
        System.out.println(a);

    }

    public static int Sqrt(long n) {
        if(n==0) return 0;
        long lo=1, hi =n;
        while(lo<=hi){
            long mid = lo + (hi - lo)/2;
            if(mid == n/mid) return (int)mid;
            else if (mid<n/mid) lo = mid +1;
            else hi = mid -1;
        }
        return (int)hi;
    }
    public static int arrangeCoins(int n) {
       long m = (long) n;
       return (Sqrt(8*m+1)-1)/2;
    }
}

