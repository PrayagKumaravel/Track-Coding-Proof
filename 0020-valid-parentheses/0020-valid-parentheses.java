class Solution {
    public boolean isValid(String s) {
        //()) (])cases
        Stack<Integer> pr=new Stack<>();
        int[] hash=new int[256];
        hash[')']='(';
        hash[']']='[';
        hash['}']='{';
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i);
            if(hash[ch]==0){
                pr.push(ch);
                continue;
            }
            //what if the stack is empty, while im reading closings..then its clarly seen its false

            if(pr.isEmpty()){
                return false;
            }
            if(hash[ch]!=pr.peek()){
                return false;
            }
            pr.pop();
        }
        return pr.isEmpty();
    }
}