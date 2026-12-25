class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();

        for(String c:operations){
            if(!c.equals("D") && !c.equals("C") && !c.equals("+")){
                st.push(Integer.parseInt(c));
            }else if(c.equals("C")){
                st.pop();
            }else if(c.equals("D")){
                int d=st.peek();
                st.push(d*2);
            }else{
                int a=st.pop();
                int b=st.pop();
                st.push(b);
                st.push(a);
                st.push(a+b);
            }
        }
        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
}