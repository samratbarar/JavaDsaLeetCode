class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int minFreq = nums.length / 3;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (ans.size() == 2) {
                break;
            }

            if (map.get(num) > minFreq && ans.isEmpty()) {
                ans.add(num);
            } else if (map.get(num) > minFreq && ans.get(0) != num) {
                ans.add(num);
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