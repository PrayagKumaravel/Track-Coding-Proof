class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> pr=new Stack<>();
        for(int i=0;i<num.length();i++){
            while(!pr.isEmpty() && pr.peek()>num.charAt(i) && k>0){
                pr.pop();
                k--;
            }
            pr.push(num.charAt(i));
        }
        while(k>0){
            pr.pop();
            k--;
        }
        StringBuilder hr=new StringBuilder();
        while(!pr.isEmpty()){
            hr.append(pr.pop());
        }
        hr=hr.reverse();
        //remove front zeros
        int index=-1;
        for(int i=0;i<hr.length();i++){
            if(hr.charAt(i)!='0'){
                index=i;
                break;
            }
        }
        if(index==-1){
            return "0";
        }
        return hr.substring(index,hr.length()).toString();
    }
}