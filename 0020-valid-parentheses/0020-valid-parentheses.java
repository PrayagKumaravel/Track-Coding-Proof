class Solution {
    public boolean isValid(String s) {
        Stack<Character> pr=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch==')'){
                if(pr.isEmpty() || pr.pop()!='('){
                    return false;
                }
            }
            else if(ch==']'){
                if(pr.isEmpty() || pr.pop()!='['){
                    return false;
                }
            }
            else if(ch=='}'){
                if(pr.isEmpty() || pr.pop()!='{'){
                    return false;
                }
            }
            else{
                pr.push(ch);
            }
        }
        return pr.isEmpty();
    }
}