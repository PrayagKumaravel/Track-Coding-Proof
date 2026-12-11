class Solution {
    public boolean checkValidString(String s) {
        Stack<Character> pr=new Stack<>();
        Stack<Character> hr=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='(' || ch=='*'){
                pr.push(ch);
            }
            else{
                while(!pr.isEmpty() && pr.peek()!='('){
                    hr.push(pr.pop());
                }
                if(pr.isEmpty()){
                    if(hr.isEmpty()){
                        return false;
                    }
                    hr.pop();
                }
                else{
                    pr.pop();
                }
                while(!hr.isEmpty()){
                    pr.push(hr.pop());
                }
            }
        }
        StringBuilder rem=new StringBuilder();
        while(!pr.isEmpty()){
            rem.append(pr.pop());
        }
        //pair up * to (
        //if count<0 fasle
        int count=0;
        for(int i=0;i<rem.length();i++){
            char ch=rem.charAt(i);
            if(ch=='*'){
                count++;
            }
            else{
                count--;
            }
            if(count<0){
                return false;
            }
        }
        return true;
    }
}