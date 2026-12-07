class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int len = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        HashSet<ArrayList<Integer>> listSet = new HashSet<>(); 
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < len - 2; i++) {
            set = new HashSet<>();

            for (int j = i + 1; j < len; j++) {
                int thirdNum = -1 * (nums[i] + nums[j]);
                if (set.contains(thirdNum)) {
                    ArrayList<Integer> list = new ArrayList<>();

                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(thirdNum);

                    Collections.sort(list);

                    listSet.add(list);
                }
                    
                set.add(nums[j]);
            }
        }

        for (ArrayList<Integer> list : listSet) {
            ans.add(list);
        }

        return ans;
    }
}