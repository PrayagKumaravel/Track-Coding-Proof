class Solution {
    public List<List<String>> partition(String s) {
        //substring can be from i to n-1 , taken till j 
        //then from i=j+1 to n-1 repeats recursively untill my i goes n..base case is when incoming i reaches n..since if i is any valid ..i can frame substring...so when i goes indexoutofbounds i haev framed all valid indices...so store and return
        List<List<String>> pr=new ArrayList<>();
        recurse(0,s,new ArrayList<>(),pr);
        return pr;
    }
    public void recurse(int i,String s,List<String> curr,List<List<String>> pr){
        if(i==s.length()){
            pr.add(new ArrayList<>(curr));
            return;
        }
        StringBuilder temp=new StringBuilder();
        for(int j=i;j<s.length();j++){
            temp.append(s.charAt(j));
            if(ispalindrome(s,i,j)){
                curr.add(new StringBuilder(temp).toString());
                recurse(j+1,s,curr,pr);
                curr.remove(curr.size()-1);
            }
        }
    }
    public boolean ispalindrome(String s,int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}