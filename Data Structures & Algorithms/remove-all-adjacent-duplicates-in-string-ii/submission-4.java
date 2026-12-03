class Solution {
    class Pair{
        char c;
        int freq;
        Pair(char c, int freq){
            this.c = c;
            this.freq = freq;
        }
    }
    public String removeDuplicates(String s, int k) {
        Stack<Pair> stack = new Stack<>();
        for(int i=0 ; i<s.length() ; i++){
            char c = s.charAt(i);
            if(stack.isEmpty() || stack.peek().c!=c){
                stack.push(new Pair(c, 1));
            }
            else{
                stack.peek().freq++;
            }

            if(stack.peek().freq == k){
                stack.pop();
            }
        }
        StringBuilder result = new StringBuilder();
        while(!stack.isEmpty()){
            char c = stack.peek().c;
            int freq = stack.pop().freq;
            for(int i=0 ; i<freq ; i++){
                result.append(c);
            }
        }
        return result.reverse().toString();



        // Stack<Pair> stack = new Stack<>();
        // for(int i=0 ; i<s.length() ; i++){
        //     char c = s.charAt(i);
        //     if(stack.isEmpty()){
        //         stack.push(new Pair(c, 1));
        //     }
        //     else if(stack.peek().c == c){
        //         stack.peek().freq++;
        //     }
        //     else{
        //         stack.push(new Pair(c, 1));
        //     }

        //     if(stack.peek().freq == k){
        //         stack.pop();
        //     }
        // }

        // StringBuilder result = new StringBuilder();
        // while(!stack.isEmpty()){
        //     char c = stack.peek().c;
        //     int freq = stack.pop().freq;
        //     for(int i=0 ; i<freq ; i++){
        //         result.append(c);
        //     }
        // }
        // return result.reverse().toString();



        // StringBuilder sb = new StringBuilder(s);
        // boolean check = true;

        // while(sb.length()>=k && check){
        //     check = false;

        //     int count = 1;
        //     for(int i=1 ; i<sb.length() ; i++){
        //         if(sb.charAt(i) == sb.charAt(i-1)){
        //             count++;
        //         }
        //         else count = 1;

        //         if(count == k){
        //             sb = new StringBuilder(sb.substring(0, i-k+1)+sb.substring(i+1, sb.length()));
        //             check = true;
        //             break;
        //         }
        //     }
        // }
        // return sb.toString();
    }
}