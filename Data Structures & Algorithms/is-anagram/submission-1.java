class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        
        HashMap<Character, Integer> smap = new HashMap<>();
        HashMap<Character, Integer> tmap = new HashMap<>();

        for (char c : s.toCharArray()) {
            smap.put(c, smap.getOrDefault(c, 0) + 1);
        }
        
        for (char d : t.toCharArray()) {
            tmap.put(d, tmap.getOrDefault(d, 0) + 1);
        }

        return smap.equals(tmap);
    }
}
