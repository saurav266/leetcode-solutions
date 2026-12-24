class Solution {
    public class Pair implements Comparable<Pair>{
        char ch;
        int freq;
        Pair(char ch,int freq){
            this.ch=ch;
            this.freq=freq;
        }
        public int compareTo(Pair p){
            return this.freq-p.freq;
        }
    }
    public String frequencySort(String s) {
        char[] ch= s.toCharArray();
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<ch.length;i++){
            if(map.containsKey(ch[i])){
                int freq=map.get(ch[i]);
                map.put(ch[i],freq+1);
            }
            else map.put(ch[i],1);
        }
        PriorityQueue<Pair> pq= new PriorityQueue<>(Collections.reverseOrder());
        for(char ele:map.keySet()){
            pq.add(new Pair(ele,map.get(ele)));
        }
        String ans="";
        while(pq.size()>0){
            Pair p=pq.remove();
            char c=p.ch;
            int x=p.freq;
            for(int i=0;i<x;i++){
                ans +=c;
            }
        }
        return ans;
    }
}