class Solution {
    public String[] assignUmbrella(int[] rain) {
        int aC=0;
        int bC=0;
        int n=rain.length;
        String[] ans=new String[n];
        for(int i=0;i<rain.length;i++){
            if(rain[i]==1){
                if(i<n-1 && rain[i+1]==1 && aC<=bC){
                    ans[i]="Alice";
                    aC++;
                }
                else {
                    ans[i]="Bob";
                    bC++;
                }
            }
            else{
                ans[i]="None";
            }
        }
        return ans;
    }
}