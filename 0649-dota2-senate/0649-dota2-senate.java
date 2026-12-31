class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Integer> r=new ArrayDeque<>();
        Deque<Integer> d=new ArrayDeque<>();
        int n=senate.length();
        for(int i=0;i<n;i++){
            if(senate.charAt(i)=='R'){
                r.offer(i);
            }else{
                d.offer(i);
            }
        }
        while(!r.isEmpty() && !d.isEmpty()){
            int ri=r.poll();
            int di=d.poll();
            if(ri<di)r.offer(ri+n);
            else d.offer(di+n);
        }
        return r.isEmpty()? "Dire":"Radiant";
    }
}