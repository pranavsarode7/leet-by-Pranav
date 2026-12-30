class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        for(String str:arr){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        int c=0;
        for(String a:arr){
            if(map.get(a)==1){
                c++;
            }
            if(c==k){
                return a;
            }
        }
        return "";
    }
}