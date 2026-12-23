class Solution {
    public String reverseVowels(String s) {
        int n=s.length();
        Set<Character> set= new HashSet<>();
        char[] v={'a','e','i','o','u', 'A','E','I','O','U'};{

        }
        String ans="";
        for(char ch:v){
            set.add(ch);
        }
        //if(n<=0) return "";
        char[] arr = s.toCharArray();
        int i=0;
        int j=n-1;
        while(i<=j){
            if(set.contains(arr[i]) && set.contains(arr[j])){
                // swap;
                char temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
            else if (!set.contains(arr[i])) {
                i++;
            } else {
                j--;
            }
        }
        return new String(arr);
    }
}