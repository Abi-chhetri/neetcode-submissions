class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            String asci = getAsci(s);
            if (map.containsKey(asci)) {
                List<String> curr = map.get(asci);
                curr.add(s);
                map.put(asci, curr);
            } else {
                List<String> nl = new ArrayList<>();
                nl.add(s);
                map.put(asci, nl);
            }
        }

        for (Map.Entry<String, List<String>> e : map.entrySet()) {
            ans.add(e.getValue());
        }
        return ans;
    }

    String getAsci(String s) {
        int[] asci = new int[26];

        for (char e : s.toCharArray()) {
            asci[e - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (asci[i] > 0) {
                for (int j = 0; j < asci[i]; j++) {
                    sb.append((char) ('a' + i));
                }
            }
        }

        return sb.toString();
    }
}
