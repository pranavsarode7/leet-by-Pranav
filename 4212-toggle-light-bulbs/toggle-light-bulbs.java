class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>ans=new ArrayList<>();
        for(int num:bulbs){
            if(ans.contains(num)){
                ans.remove(Integer.valueOf(num));
            }
            else{
                ans.add(Integer.valueOf(num));
            }
        }
         Collections.sort(ans);
         return ans;
    }
}