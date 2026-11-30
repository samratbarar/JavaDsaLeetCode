class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 1; i <= numRows; i++) {
            List<Integer> list = new ArrayList<>();

            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) {
                    list.add(1);
                } else {
                    List<Integer> prevList = ans.get(ans.size() - 1);
                    list.add(prevList.get(j - 1) + prevList.get(j - 2));
                }
            }

            ans.add(list);
        }

        return ans;
    }
}