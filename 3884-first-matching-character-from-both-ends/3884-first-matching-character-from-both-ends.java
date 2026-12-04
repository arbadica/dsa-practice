class Solution {
    public int firstMatchingIndex(String s) {
        int k=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(s.length()-i-1)){
                k=i;
                break;
            }
        }

        return k;
    }
}