class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        //since anagram excatly same length..therefore searcgin substring length==p.length()
        //track frreq..on p
        //on s for window k decrease . if hash==-1 not possible
        //or when count of hash[i]==0 is 0 then correct and as is left
        int[] hash=new int[26];
        if(p.length()>s.length()){
            return new ArrayList<>();
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<p.length();i++){
            hash[p.charAt(i)-'a']++;
        }
        boolean possible=true;
        int left=0;
        for(int i=0;i<p.length();i++){
            hash[s.charAt(i)-'a']--;
            if(hash[s.charAt(i)-'a']<0){
                possible=false;
            }
        }
        if(possible){
            ans.add(left);
        }
        for(int right=p.length();right<s.length();right++){
            possible=true;
            hash[s.charAt(left)-'a']++;
            left++;
            hash[s.charAt(right)-'a']--;
            for(int i=0;i<26;i++){
                if(hash[i]<0 || hash[i]>0){
                    possible=false;
                }
            }
            if(possible){
                ans.add(left);
            }
        }
        return ans;
    }
}