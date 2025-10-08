import java.util.Arrays;

public class SuccessPairs {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length;
        int m = potions.length;
        int[] pairs = new int[n];

        Arrays.sort(potions);

        for(int i = 0; i < n; i++) {
            int low = 0;
            int high = m-1;
            int val = 0;
            while(low <= high) {
                int mid = (low+high)/2;

                if((long)spells[i] * potions[mid] >= success) high = mid-1;
                else low = mid + 1;
            }
            pairs[i] = m-low;
        }

        return pairs;
    }

    public static void main(String args[]) {
        int[] spells = new int[]{1,2,3,4,5,6,7};
        int[] potions = new int[]{1,2,3,4,5,6,7};

        SuccessPairs sc = new SuccessPairs();
        int[] pairs = sc.successfulPairs(spells, potions, 25);

        for(int i=0; i<pairs.length; i++) {
            System.out.println(pairs[i]);
        }
    }
}