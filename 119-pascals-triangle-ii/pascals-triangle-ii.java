class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        
        for (int col = 1; col <= rowIndex + 1; col++) {
            long element = 1;

            if (col == 1 || col == rowIndex + 1) {
                element = 1;
            } else {
                int count = Math.min(col - 1, rowIndex - col + 1);

                for (int i = 0; i < count; i++) {
                    element *= (rowIndex - i);
                    element /= i+1;
                }
            }

            ans.add((int)element);
        }

        return ans;
    }
}