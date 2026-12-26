class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map =  new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i:bulbs){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue()%2!=0){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}