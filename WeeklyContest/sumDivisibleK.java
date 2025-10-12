import java.util.HashMap;
class sumDivisibleK {
    public static int sumDivisibleByK(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int sum = 0;
        for(int i : map.keySet()) {
            if(map.get(i) % k == 0) sum+=(map.get(i)*i);
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{4,4,4,1,2,3};
        int k = 3;

        System.out.println(sumDivisibleByK(nums, k));
    }
}