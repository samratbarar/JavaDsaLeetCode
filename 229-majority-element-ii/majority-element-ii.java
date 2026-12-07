class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int minFreq = nums.length / 3;
        int count1 = 0, count2 = 0;
        int ele1 = -1, ele2 = -1;

        for (int num : nums) {
            if (ele1 == num) {
                count1++;
            } else if (ele2 == num) {
                count2++;
            } else if (count1 == 0) {
                ele1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                ele2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        int actualFreq1 = 0, actualFreq2 = 0;

        for (int num : nums) {
            if (num == ele1) {
                actualFreq1++;
            }

            if (num == ele2) {
                actualFreq2++;
            }
        }

        if (actualFreq1 > minFreq) {
            ans.add(ele1);
        }

        if (actualFreq2 > minFreq && ele1 != ele2) {
            ans.add(ele2);
        }

        return ans;
    }
}