class Solution {
    public String longestCommonPrefix(String[] strs) {
        //conditon for empty string
        if(strs==null||strs.length==0){
            return "";
        }
        for(int i=0;i<strs[0].length();i++){
            char ch=strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                //always check lenght first
                 if(i>=strs[j].length()){
                     return strs[0].substring(0,i);
                }
                //here we compare element with other index if it mismatch at anywhere
                //then return the cut part of the string
                if(strs[j].charAt(i)!=ch){
                    return strs[0].substring(0,i);
                }
               
            }
        }return strs[0]; // if all are same
    }
}
