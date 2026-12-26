class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans= new ArrayList<>();
        boolean[] temp= new boolean[101];
        Arrays.fill(temp,false);
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            int idx=bulbs.get(i);
            if(temp[idx]==true){
                temp[idx]=false;
            }
            else if(temp[idx]==false){
                temp[idx]=true;
            }
        }
        for(int i=1;i<=100;i++){
            if(temp[i]==true){
                ans.add(i);
            }
        }
        return ans;
    }
}