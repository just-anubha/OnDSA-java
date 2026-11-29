class Solution {
    public String largestOddNumber(String num) {

        int start=0;
        int end=num.length()-1;

       for(int i=end;i>=start;i--){
       

       if(num.charAt(i)%2!=0){

        return num.substring(0,i+1);

       }

         
       }

       return "";
        
    }
}