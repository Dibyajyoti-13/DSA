class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums.length == 0) return result;

        int counter = 0;
        int start = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (start + counter + 1 != nums[i]) {
                if (counter == 0) result.add(Integer.toString(start));
                else result.add(start + "->" + nums[i - 1]);
                
                start = nums[i];
                counter = 0;
            } else counter++;
        }

        if (counter == 0) result.add(Integer.toString(start));
        else result.add(start + "->" + nums[nums.length - 1]);

        return result;
    }
}
