class Solution {

    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        
        Arrays.sort(nums);

        for(int i = 0 ; i < nums.length ; i++){
            int sum = nums[i];
            if(nums[i]>target)break;
            List<Integer> curr = new ArrayList<>();
            curr.add(nums[i]);

            backtrack(curr,sum,nums,target,i);
        }

        return result;
    }

    public void backtrack(List<Integer> curr,int sum,int[] nums,int target,int index){
        if(sum > target){
            return;
        }
        
        if(sum == target){
            result.add(new ArrayList<>(curr));
            return;
        }
        

        for(int i = index ; i < nums.length ; i++){
            sum += nums[i];
            curr.add(nums[i]);
            backtrack(curr,sum,nums,target,i);
            sum -= nums[i];
            curr.remove(curr.size()-1);
        }
    }
}

