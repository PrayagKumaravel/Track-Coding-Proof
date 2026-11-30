class Solution {
    public String longestPalindrome(String s) {
        //assuming every char as middle of palindrom..and start expanding
        //there two possibility of palisnform length - odd, even
        //if odd both left and right pointert startsfrom same middle
        //or left start st first mid which is current char, ierght starts ta second mid which is mid+1th char
        //this reduces complecixity vbeacuse for evenry index i will to 2nb times to in total it s n^2 ..buyt if i genearrte and check palindrtome status/...iots n^3
        //so generating palindrome is better than generating all and cehcking palindrome
        int max=0;
        String ans="";
        for(int i=0;i<s.length();i++){
            String odd=generatepalindrome(s,i,i);
            String even=generatepalindrome(s,i,i+1);
            if(odd.length()>even.length()){
                if(odd.length()>max){
                    max=odd.length();
                    ans=odd;
                }
            }
            else{
                if(even.length()>max){
                    max=even.length();
                    ans=even;
                }
            }
        }
        return ans;
    }
    public String generatepalindrome(String s,int i,int j){
        if(j==s.length()){//over flow when ;last element is i
            return "";
        }
        while(i>=0 && j<s.length()){
            if(s.charAt(i)!=s.charAt(j)){
                return s.substring(i+1,j);
            }
            i--;
            j++;
        }
        return s.substring(i+1,j);
    }
}