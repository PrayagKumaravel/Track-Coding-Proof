class Solution {
    public List<String> generateParenthesis(int n) {
        //can add closing only when i have more poening
        //2n size
        List<String> pr=new ArrayList<>();
        recurse(2*n,0,0,new StringBuilder(),pr);
        return pr;
    }
    public void recurse(int n,int opened,int closed,StringBuilder temp,List<String> pr){
        if(n==0){
            if(opened==closed){
                pr.add(new StringBuilder(temp).toString());
            }
            return;
        }
        temp.append('(');
        recurse(n-1,opened+1,closed,temp,pr);
        temp.deleteCharAt(temp.length()-1);
        if(closed<opened){
            temp.append(')');
            recurse(n-1,opened,closed+1,temp,pr);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}