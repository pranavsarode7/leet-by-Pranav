class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;

        for (int n : nums) {
            if (set.contains(n)) {
                ans ^= n;
                set.remove(n);
            } else {
                set.add(n);
            }
        }

        return ans;
    }
}