class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Character> st=new Stack<>();

        for(int i=0;i<num.length();i++){
            char current=num.charAt(i);
        
        while(!st.isEmpty() && k>0 && st.peek()>current){

                st.pop();
                k--;
            }
            st.push(current);
        }


    //handle remaining k

    while(k>0 && !st.isEmpty()){

        st.pop();
        k--;
    }

     //move stack items into string

     StringBuilder sb=new StringBuilder();

     while(!st.isEmpty()){

        sb.append(st.pop());
     }

     sb.reverse();
      

        
        while(sb.length()>1 && sb.charAt(0)=='0'){

            sb.deleteCharAt(0);
        }

        return sb.length()==0?"0":sb.toString();
        
    }

}
