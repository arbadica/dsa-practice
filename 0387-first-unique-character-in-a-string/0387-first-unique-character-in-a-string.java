class Solution {
    public int firstUniqChar(String s) {
       HashMap<Character, Integer> map = new HashMap<>();

        for(Character i : s.toCharArray()) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        char k='&';
        for(Character i : s.toCharArray()) {
            if(map.get(i) ==1) {
                k=i;
                break;
            }
        }
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==k)
            return i;
        }

        return -1;
    }
}