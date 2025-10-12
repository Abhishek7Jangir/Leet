import java.util.HashMap;

class LongestBalancedString {
    public static int longestBalanced(String s) {

        int longest = Integer.MIN_VALUE;

        for(int j = 0; j < s.length()-1; j++) {
            HashMap<Character, Integer> map = new HashMap<>();
            for(int i = j; i < s.length(); i++) {
                
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        String s = "zzabccy";
        System.out.println(longestBalanced(s));
    }
}
