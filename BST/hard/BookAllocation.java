public class BookAllocation {
    public static int countStudent(int[] nums, int pages) {
        int n = nums.length;
        int studentCount = 1;
        int pagesRange = 0;

        for(int i = 0; i < n; i++) {
            if(pagesRange + nums[i] <= pages) {
                pagesRange += nums[i];
            }
            else {
                studentCount++;
                pagesRange = nums[i];
            }
        }

        return studentCount;
    }

    public int findPages(int[] nums, int m) {
        int n = nums.length;
        if(m > n) return -1;
        int low = Integer.MIN_VALUE;
        int high = 0;

        for(int i = 0; i < n; i++) {
            low = (low > nums[i])? low : nums[i];
            high += nums[i];
        }

        while (low <= high) {
            int mid = (low + high) / 2;

            int studentCount = countStudent(nums, mid);
            if(studentCount > m) low = mid+1;
            else high = mid-1;
        }

        return low;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{15, 17, 20};
        int m = 2;

        BookAllocation obj = new BookAllocation();
        System.out.println(obj.findPages(nums, m));
    }
}
