class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        Map<Integer,Integer> map = new HashMap<>();
        int m= op.length;
        for(int i=m-1;i>=0;i--){

            map.put(op[i][0],map.getOrDefault(op[i][1],op[i][1]));

            
        }

        for(int i=0;i<nums.length;i++){
            nums[i] = map.getOrDefault(nums[i],nums[i]);
        }
        return nums;
    }
}
