class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;

        int []result = new int[Math.min(len1, len2)];
        int []numbers = new int[1001];

        for(int i = 0; i < len1; i++) numbers[nums1[i]]=1;

        int j = 0;
        for(int i = 0; i < len2; i++){
            if(numbers[nums2[i]] == 1) result[j++] = nums2[i];
            numbers[nums2[i]] = 2;
        }
        
        return Arrays.copyOf(result, j);
    }
}