class Solution {
    public int secondHighest(String s) {
        int c=0;int max=-1;int[]arr=new int[10];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
              arr[ch-'0']=1;
            }

        }
      for(int i=arr.length-1;i>=0;i--){
        if(arr[i]==1){
            c++;
        }
        if(c==2){
            max=i;
            break;
        }
      }
        return max;
    }
}