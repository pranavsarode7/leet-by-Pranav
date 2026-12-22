class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>(map.values());

        Collections.sort(list);

        int ans = 0;
        int len = map.size();

        for (int i = 0; i < len - k; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}