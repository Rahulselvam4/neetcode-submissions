class Solution {
    public int maxSubArray(int[] nums) {
        int maxend = 0;
        int answer = Integer.MIN_VALUE;
        for(int n : nums){
            maxend = Math.max(n , n + maxend);
            answer = Math.max(answer , maxend);
        }
        return answer;
    }
}
