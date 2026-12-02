class Solution {
    public List<String> letterCombinations(String digits) {
        String[] hash={"","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> ans=new ArrayList<>();
        generate(0,digits,ans,new StringBuilder(),hash);
        return ans;
    }
    public void generate(int i,String digits,List<String> ans, StringBuilder temp,String[] hash){
        if(i==digits.length()){
            ans.add(temp.toString());
            return;
        }
        for(int j=0;j<hash[digits.charAt(i)-'0'-1].length();j++){
            temp.append(hash[digits.charAt(i)-'0'-1].charAt(j));
            generate(i+1,digits,ans,temp,hash);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}