class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        
          List<Integer> num = new ArrayList<>();
          String text=x+"";

          for(int i=0;i<words.length;i++){
                if(words[i].contains(text)){
                    num.add(i);
                }
          }

          return num;
    }
}