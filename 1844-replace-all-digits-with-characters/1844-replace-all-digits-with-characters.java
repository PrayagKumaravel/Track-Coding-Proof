class Solution {
    public String replaceDigits(String s) {
        StringBuilder pr=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                pr.append(s.charAt(i)+"");
                continue;
            }
            pr.append(shift(s.charAt(i-1),s.charAt(i)-'0')+"");
        }
        return pr.toString();
    }
    public char shift(char ch,int n){
        return (char)(ch+n);
    }
}