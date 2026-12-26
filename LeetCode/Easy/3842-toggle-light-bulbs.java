class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer>s=new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
            if(!s.contains(bulbs.get(i))){
                s.add(bulbs.get(i));
            }
            else{
                s.remove(bulbs.get(i));
            }
        }
        return new ArrayList<>(new TreeSet<>(s));
    }
}