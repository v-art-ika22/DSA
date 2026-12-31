class Solution {
    public int findCenter(int[][] edges) {
        //calculate everyone's indegree
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[i].length;j++)
            map.put(edges[i][j],map.getOrDefault(edges[i][j],0)+1);
        }
        int ans=0;
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue()==map.size()-1){
                ans = entry.getKey();
                break;
            }
        }
        return ans;

    }
}