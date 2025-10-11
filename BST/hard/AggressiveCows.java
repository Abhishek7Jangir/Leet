import java.util.Arrays;

public class AggressiveCows {

    public static boolean canPlaceCow(int[] stalls, int diff, int k) {
        int n = stalls.length;
        int countPlaced = 1;
        int lastPos = stalls[0];

        for(int i = 1; i < n; i++) {
            if(stalls[i] - lastPos >= diff) {
                countPlaced++;
                lastPos = stalls[i];
            }
            if(countPlaced >= k) return true;
        }

        return false;
    }

    public static int aggressiveCows(int[] stalls, int k) {
        Arrays.sort(stalls);
        int n = stalls.length;

        int max_dif = stalls[n-1] - stalls[0];

        int low = 1;
        int high = max_dif;

        while(low <= high) {
            int mid = (low + high)/2;

            if(canPlaceCow(stalls, mid, k)) low = mid+1;
            else high = mid-1;
        }

        return high;
    }

    public static void main(String[] args) {
        int[] stalls = {10, 1, 2, 7, 5};
        int k = 3;
        int ans = aggressiveCows(stalls, k);
        System.out.println("The maximum possible minimum distance is: " + ans);
    }
}
