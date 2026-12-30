class Solution {
    public int countWords(String[] words1, String[] words2) {
       String[] k = words1.length <= words2.length ? words1 : words2;
        HashMap<String,Integer> map1 = new HashMap<>();
         HashMap<String,Integer> map2 = new HashMap<>();
         for(String s1 : words1){
            map1.put(s1,map1.getOrDefault(s1,0)+1);
         }
         for(String s2 : words2){
            map2.put(s2,map2.getOrDefault(s2,0)+1);
         }
         int c=0;
         for(String s : k){
            if(map1.containsKey(s)&&map2.containsKey(s)){
                if(map1.get(s)==1&&map2.get(s)==1){
                    c++;
                }
            }
         }
         return c;

    }
}