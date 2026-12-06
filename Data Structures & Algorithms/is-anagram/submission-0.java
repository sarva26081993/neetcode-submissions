class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        } 

        HashMap<Character,Integer> sHash = new HashMap<>();
        HashMap<Character,Integer> tHash = new HashMap<>();

        for (int i = 0 ; i < s.length() ; i++) {
                char c1 = s.charAt(i);
                char c2 = t.charAt(i);

        sHash.put(c1, sHash.getOrDefault(c1, 0) + 1);
        tHash.put(c2, tHash.getOrDefault(c2, 0) + 1);
        }

        if (sHash.equals(tHash))
            {
                return true;
            }
        else {
            return false;
        }  

    }
}
