class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] freq = new int[3];
        int resultCount = 0;
        int left = 0;
        for(int right=0 ; right<n ; right++){
            freq[s.charAt(right)-'a']++;
            while(freq[0]>0 && freq[1]>0 && freq[2]>0){
                resultCount += (n-right);
                freq[s.charAt(left)-'a']--;
                left++;
            }
        }
        return resultCount;
        


        // int n = s.length();
        // int[] freq = new int[3];
        // int resultCount = 0;
        // int left=0, right=0;

        // while(right < n){
        //     freq[s.charAt(right)-'a']++;
            
        //     while(freq[0]>0 && freq[1]>0 && freq[2]>0){
        //         resultCount += (n-right);
        //         freq[s.charAt(left)-'a']--;
        //         left++;
        //     }
        //     right++;
        // }
        // return resultCount;



        // int n = s.length();
        // int a=0, b=0, c=0;
        // int resultCount = 0;
        // int left=0, right=0;

        // while(right < n){
        //     char ch = s.charAt(right);
        //     if(ch=='a') a++;
        //     else if(ch=='b') b++;
        //     else c++;

        //     while(a>0 && b>0 && c>0){
        //         resultCount += (n-right);
        //         ch = s.charAt(left);
        //         if(ch=='a') a--;
        //         else if(ch=='b') b--;
        //         else c--;
        //         left++;
        //     }
        //     right++;
        // }
        // return resultCount;



        // int n = s.length();
        // int resultCount = 0;
        // for(int i=0 ; i<n ; i++){
        //     int[] freq = new int[3];
        //     for(int j=i ; j<n ; j++){
        //         char ch = s.charAt(j);
        //         freq[ch-'a']++;
        //         // if(freq[0]>0 && freq[1]>0 && freq[2]>0){
        //         //     resultCount++;
        //         // }
        //         if(freq[0]>0 && freq[1]>0 && freq[2]>0){
        //             resultCount += (n-j);
        //             break;
        //         }
        //     }
        // }
        // return resultCount;



        // int n = s.length();
        // int resultCount = 0;
        // for(int i=0 ; i<n ; i++){
        //     int a=0, b=0, c=0;
        //     for(int j=i ; j<n ; j++){
        //         char ch = s.charAt(j);
        //         if(ch=='a') a++;
        //         else if(ch=='b') b++;
        //         else c++;

        //         // if(a>0 && b>0 && c>0){
        //         //     resultCount++;
        //         // }
        //         if(a>0 && b>0 && c>0){
        //             resultCount += (n-j);
        //             break;
        //         }
        //     }
        // }
        // return resultCount;
    }
}
