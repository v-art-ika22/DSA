class Solution {
    public int minDeletion(String s, int k) {
       int[]arr=new int[26];
       for(int i=0;i<s.length();i++){
          arr[s.charAt(i)-'a']++;
       }
       Arrays.sort(arr);
       ArrayList<Integer> list = new ArrayList();
       for(int i:arr){
        if(i!=0){
            list.add(i);
        }
       }
       int ans=0;
       int extra = list.size()-k;
       if(extra==0){
        return 0;
       }
       else{
        for(int i=0;i<extra;i++){
           ans+=list.get(i);
        }
       }
       return ans;
    }
}