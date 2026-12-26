class Solution {
    public String makeGood(String s) {
        int n=s.length();
        if(n<2)return s;
        Stack<Character> st=new Stack<>();

        for(char ch:s.toCharArray()){
            if(!st.isEmpty() && Math.abs(st.peek()-ch)==32){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char c:st){
            sb.append(c);
        }
        return sb.toString();
    }
}