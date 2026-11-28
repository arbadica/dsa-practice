class Solution {
    public int maxProduct(int n) {
        ArrayList<Integer> arr = new ArrayList<Integer>();

        while(n!=0){
            arr.add(n%10);
            n=n/10;
        }

        Collections.sort(arr,Comparator.reverseOrder());

        return arr.get(0)*arr.get(1);
    }
}