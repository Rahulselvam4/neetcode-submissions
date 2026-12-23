class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int major1 = -1;
        int major2 = -1;
        int count1 = 0; int count2 = 0;
        for(int i = 0; i < nums.length; i++){
            int n = nums[i];
            if(major1 == n){
                count1++;
            }
            else if(major2 == n){
                count2++;
            }
            else if(count1 == 0){
                major1 = n;
                count1++;
            }
            else if(count2 == 0){
                major2 = n;
                count2++;
            }
            
            else{
                count1--;
                count2--;
            }

        }
        count1 = 0; count2 = 0;
        for(int i = 0; i < nums.length; i++){
            if (nums[i] == major1){
                count1++;
            }
            if(nums[i] == major2){
                count2++;
            }
        }
        List<Integer> l = new ArrayList<>();
        if(count1 > nums.length / 3){
            l.add(major1);
        }
        if(count2 > nums.length / 3){
            l.add(major2);
        }

        return l;
    }
}