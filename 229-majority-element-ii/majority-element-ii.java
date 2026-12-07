class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int minFreq = nums.length / 3;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > minFreq && !ans.contains(num)) {
                ans.add(num);
            }

            if (ans.size() == 2) {
                break;
            }
        }

        // for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        //     if (entry.getValue() > minFreq) {
        //         ans.add(entry.getKey());
        //     }

        //     if (ans.size() == 2) {
        //         break;
        //     }
        // }

        return ans;
    }
}