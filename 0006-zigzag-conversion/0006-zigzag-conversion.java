class Solution {
    public String convert(String s, int numRows) {
        int counter=0;
        List<StringBuilder> pr=new ArrayList<>();
        boolean inc=true;
        if(numRows==1){
            return s;
        }
        for(int i=0;i<s.length();i++){
            if(inc){
                if(i<numRows){
                    pr.add(new StringBuilder(s.charAt(i)+""));
                }
                else{
                    pr.get(counter).append(s.charAt(i)+"");
                }
                counter++;
                if(counter==numRows){
                    counter=numRows-2;
                    inc=false;
                }
            }
            else{
                pr.get(counter).append(s.charAt(i)+"");
                counter--;
                if(counter==-1){
                    counter=1;
                    inc=true;
                }
            }
        }
        StringBuilder ans=new StringBuilder();
        for(StringBuilder parts:pr){
            ans.append(parts.toString());
        }
        return ans.toString();
    }
}