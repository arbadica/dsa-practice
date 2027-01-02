
class Solution {
    public int secondHighest(String s) {

        int[] arr = new int[s.length()];
        int k = 0;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                arr[k++] = s.charAt(i) - '0';
            }
        }

        if (k == 0) return -1;

        int max1 = -1;

        for (int i = 0; i < k; i++) {
            if (arr[i] > max1) {
                max1 = arr[i];
            }
        }

        int max2 = -1;

        for (int i = 0; i < k; i++) {
            if (arr[i] != max1 && arr[i] > max2) {
                max2 = arr[i];
            }
        }

        return max2;
    }
}
