class Solution {
    public String removeDuplicates(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        boolean check = true;

        while(sb.length()>=k && check){
            check = false;

            int count = 1;
            for(int i=1 ; i<sb.length() ; i++){
                if(sb.charAt(i) == sb.charAt(i-1)){
                    count++;
                }
                else count = 1;

                if(count == k){
                    sb = new StringBuilder(sb.substring(0, i-k+1)+sb.substring(i+1, sb.length()));
                    check = true;
                    break;
                }
            }
        }
        return sb.toString();
    }
}