class Solution {
    public int firstUniqChar(String s) {;
        int[] freq=new int[26];
        Queue<int[]> q=new LinkedList<>();

        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'a';
            freq[ch]++;
            q.offer(new int[]{ch,i});

            while(!q.isEmpty() && freq[q.peek()[0]]>1){
                q.poll();
            }
        }
        return q.isEmpty()?-1:q.peek()[1];
    }
}