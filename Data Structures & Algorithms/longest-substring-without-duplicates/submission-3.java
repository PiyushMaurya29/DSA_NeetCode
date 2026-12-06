class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int result = 0;
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        for(int right=0 ; right<n ; right++){
            char ch = s.charAt(right);
            if(map.containsKey(ch)){
                left = Math.max(left, map.get(ch)+1);
            }
            map.put(ch, right);

            result = Math.max(result, right-left+1);
        }
        return result;
        


        // int n = s.length();
        // int result = 0;
        // Map<Character, Integer> map = new HashMap<>();
        // int left=0, right=0;
        // while(right < n){
        //     char ch = s.charAt(right);
        //     if(map.containsKey(ch)){
        //         left = Math.max(left, map.get(ch)+1);
        //     }
        //     map.put(ch, right);

        //     result = Math.max(result, right-left+1);
        //     right++;
        // }
        // return result;



        // int n = s.length();
        // int result = 0;
        // Set<Character> set = new HashSet<>();
        // int left = 0;

        // for(int right=0 ; right<n ; right++){
        //     while(set.contains(s.charAt(right))){
        //         set.remove(s.charAt(left));
        //         left++;
        //     }
        //     set.add(s.charAt(right));
        //     // result = Math.max(result, right-left+1);
        //     result = Math.max(result, set.size());
        // }
        // return result;




        // int n = s.length();
        // int result = 0;

        // Set<Character> set = new HashSet<>();
        // int left=0, right=0;
        // while(right < n){
        //     while(set.contains(s.charAt(right))){
        //         set.remove(s.charAt(left));
        //         left++;
        //     }
        //     set.add(s.charAt(right));
        //     // result = Math.max(result, right-left+1);
        //     result = Math.max(result, set.size());

        //     right++;
        // }
        // return result;

        


        // int n = s.length();
        // int result = 0;

        // for(int i=0 ; i<n ; i++){
        //     Set<Character> set = new HashSet<>();
        //     for(int j=i ; j<n ; j++){
        //         char c = s.charAt(j);
        //         if(set.contains(c)) break;

        //         set.add(c);
        //         result = Math.max(result, j-i+1);
        //     }
        // }
        // return result;
    }
}