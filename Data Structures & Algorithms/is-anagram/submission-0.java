class Solution {
    String getasci(String s) {
        int[] asci = new int[26];

        for (int i = 0; i < s.length(); i++) {
            asci[s.charAt(i) - 'a']++;
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0; i<26; i++){
            if(asci[i]>0){
                for(int j=0; j<asci[i]; j++){
                    sb.append((char) ('a'+i));
                }
            }
        }
        return sb.toString();
    }
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        
        String a=getasci(s);
        String b=getasci(t);

        return a.equals(b);
    }
}
