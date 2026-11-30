class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        long ele = 1;
        
        for (int col = 1; col <= rowIndex; col++) {
            ele *= (rowIndex - col + 1); 
            ele /= col;
            ans.add((int)ele);
        }

        return ans;
    }
}