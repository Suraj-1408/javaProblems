class TreeNode{
    TreeNode left;
    TreeNode right;
    int val;

    TreeNode(int val){
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class covertSortedArrayToBST{
    public static TreeNode sortedArrayToBST(int[] nums){
        if(nums.length == 0){
            return null;
        }

        return buildSubTree(nums,0,nums.length-1);
    }

    public static TreeNode buildSubTree(int[] nums, int start, int end){

        if(start > end){
            return null;
        }

        int mid = start + (end-start)/2;

        TreeNode node = new TreeNode(nums[mid]);

        node.left = buildSubTree(nums, start, mid-1);
        node.right = buildSubTree(nums, mid+1, end);

        return node;
    }

    //print tree
    public static void preorder(TreeNode root){
        if(root == null) return;

        System.out.print(root.val+" ->");
        preorder(root.left);
        preorder(root.right);
    }

    //main
    public static void main(String[] args){
        int[] nums = {-10,-3,0,5,9};

        TreeNode root = sortedArrayToBST(nums);
        preorder(root);   
    }
}

