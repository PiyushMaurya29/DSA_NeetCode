class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();
        int result = 0;
        int left=0, right=0;

        while(right < nums.length){
            while(!minDeque.isEmpty() && nums[minDeque.peekLast()]>=nums[right]){
                minDeque.pollLast();
            }
            minDeque.offerLast(right);
            while(!maxDeque.isEmpty() && nums[maxDeque.peekLast()]<=nums[right]){
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            while(nums[maxDeque.peekFirst()]-nums[minDeque.peekFirst()] > limit){
                if(maxDeque.peekFirst() == left) maxDeque.pollFirst();
                if(minDeque.peekFirst() == left) minDeque.pollFirst();
                left++;
            }
            result = Math.max(result, right-left+1);
            right++;
        }
        return result;



        // Deque<Integer> minDeque = new ArrayDeque<>();
        // Deque<Integer> maxDeque = new ArrayDeque<>();

        // int result = 0;
        // int left = 0;
        // for(int right=0 ; right<nums.length ; right++){
        //     while(!minDeque.isEmpty() && nums[minDeque.peekLast()]>=nums[right]){
        //         minDeque.pollLast();
        //     }
        //     minDeque.offerLast(right);
        //     while(!maxDeque.isEmpty() && nums[maxDeque.peekLast()]<=nums[right]){
        //         maxDeque.pollLast();
        //     }
        //     maxDeque.offerLast(right);

        //     while(nums[maxDeque.peekFirst()]-nums[minDeque.peekFirst()]>limit){
        //         if(maxDeque.peekFirst()==left) maxDeque.pollFirst();
        //         if(minDeque.peekFirst()==left) minDeque.pollFirst();
        //         left++;
        //     }
        //     result = Math.max(result, right-left+1);
        // }
        // return result;




        // int n = nums.length;
        // int result = 0;
        // TreeMap<Integer, Integer> map = new TreeMap<>();
        // int left = 0;
        // for(int right=0 ; right<n ; right++){
        //     map.put(nums[right], map.getOrDefault(nums[right], 0)+1);
        //     while(map.lastKey()-map.firstKey() > limit){
        //         map.put(nums[left], map.get(nums[left])-1);
        //         if(map.get(nums[left]) == 0){
        //             map.remove(nums[left]);
        //         }
        //         left++;
        //     }
        //     result = Math.max(result, right-left+1);
        // }
        // return result;




        // int n = nums.length;
        // int result = 0;
        // TreeMap<Integer, Integer> map = new TreeMap<>();
        // int left=0, right=0;
        // while(right < n){
        //     map.put(nums[right], map.getOrDefault(nums[right], 0)+1);
        //     while(map.lastKey()-map.firstKey() > limit){
        //         map.put(nums[left], map.get(nums[left])-1);
        //         if(map.get(nums[left]) == 0){
        //             map.remove(nums[left]);
        //         }
        //         left++;
        //     }
        //     result = Math.max(result, right-left+1);
        //     right++;
        // }
        // return result;




        // int n = nums.length;
        // int result = 0;
        // for(int i=0 ; i<n ; i++){
        //     int min = nums[i];
        //     int max = nums[i];
        //     for(int j=i ; j<n ; j++){
        //         min = Math.min(min, nums[j]);
        //         max = Math.max(max, nums[j]);

        //         if(max-min > limit) break;
        //         result = Math.max(result, j-i+1);
        //     }
        // }
        // return result;
    }
}