class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        Stack<Character> tt=new Stack<>();
        StringBuilder tb=new StringBuilder();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='#'){
                st.push(s.charAt(i));
            }else{
                if(!st.isEmpty()){
                    st.pop();
                } 
            }
        }
        for(char c:st){
            sb.append(c);
        }
        for(int j=0;j<t.length();j++){
            if(t.charAt(j)!='#'){
                tt.push(t.charAt(j));
            }else{
                if(!tt.isEmpty()){
                 tt.pop();   
                }
            }
        }
        for(char ch:tt){
            tb.append(ch);
        }
        return sb.toString().equals(tb.toString());
    }
}