class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> nodeMap = new HashMap<>(); // nodeInteger and Node
        Set<Integer> childSet = new HashSet<>();

        for(int[] d : descriptions){
            int parent = d[0];
            int child = d[1];
            int isLeft = d[2];

            childSet.add(child);

            if(!nodeMap.containsKey(parent)){
                nodeMap.put(parent, new TreeNode(parent));
            }
            if(!nodeMap.containsKey(child)){
                nodeMap.put(child, new TreeNode(child));
            }

            if(isLeft == 1){
                nodeMap.get(parent).left = nodeMap.get(child);
            }
            else{
                nodeMap.get(parent).right = nodeMap.get(child);
            }
        }

        for(int node : nodeMap.keySet()){
            if(!childSet.contains(node)){
                return nodeMap.get(node);
            }
        }
        // return new TreeNode(-1);
        return null;




        // Map<Integer, TreeNode> nodeMap = new HashMap<>(); // nodeInteger and Node
        // Map<Integer, Integer> parentMap = new HashMap<>(); // Child Parent

        // for(int[] d : descriptions){
        //     int parent = d[0];
        //     int child = d[1];
        //     int isLeft = d[2];

        //     if(!nodeMap.containsKey(parent)){
        //         nodeMap.put(parent, new TreeNode(parent));
        //     }
        //     if(!nodeMap.containsKey(child)){
        //         nodeMap.put(child, new TreeNode(child));
        //     }

        //     parentMap.put(child, parent);

        //     if(isLeft == 1){
        //         nodeMap.get(parent).left = nodeMap.get(child);
        //     }
        //     else{
        //         nodeMap.get(parent).right = nodeMap.get(child);
        //     }
        // }

        // for(int[] d : descriptions){
        //     int parent = d[0];
        //     if(!parentMap.containsKey(parent)){
        //         return nodeMap.get(parent);
        //     }
        // }
        // // return new TreeNode(-1);
        // return null;

    }
}
