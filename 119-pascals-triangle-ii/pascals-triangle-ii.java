class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> prevList = new ArrayList<>();
        List<Integer> currList = new ArrayList<>();
        
        for (int i = 1; i <= rowIndex + 1; i++) {
            currList = new ArrayList<>();

            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) {
                    currList.add(1);
                } else {
                    currList.add(prevList.get(j - 1) + prevList.get(j - 2));
                }
            }

            prevList = currList;
        }

        return currList;
    }
}