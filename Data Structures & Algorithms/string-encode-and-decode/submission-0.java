class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String e : strs) {
            int size = e.length();
            sb.append(String.valueOf(size));
            sb.append("#");
            sb.append(e);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();

        int i = 0;
        while (i < str.length()) {
            int size = 0;
            while (str.charAt(i) != '#') {
                size = size * 10 + (str.charAt(i) - '0');
                i++;
            }
            i++;
            StringBuilder sb = new StringBuilder();
            while (i < i + size) {
                sb.append(str.charAt(i));
                i++;
                size--;
            }
            ans.add(sb.toString());
        }

        return ans;
    }
}
