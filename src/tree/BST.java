package tree;

public class BST {

	private BinaryTreeNode<Integer> root;
	private int size;
	
	public int BSTheight(BinaryTreeNode<Integer> root) {
		
		if(root == null)
			return 0;
		
		int h1 = BSTheight(root.left);
		int h2 = BSTheight(root.right);
		
		return 1+ Math.max(h1, h2);
		
	}
	public int height() {
		return BSTheight(root);
	}

	public static boolean isPresentHelper(BinaryTreeNode<Integer> node, int x) {
		if (node == null) {
			return false;
		}
		if (node.data == x) {
			return true;
		}
		if (x < node.data) {
			return isPresentHelper(node.left, x);
		} else {
			return isPresentHelper(node.right, x);
		}
	}

	public boolean isPresent(int x) {
		return isPresentHelper(root, x);
	}

	private static BinaryTreeNode<Integer> inserthelper(BinaryTreeNode<Integer> root, int x) {

		if (root == null) {
			BinaryTreeNode<Integer> newnode = new BinaryTreeNode<Integer>(x);
			return newnode;
		}
		if (x < root.data) {
			root.left = inserthelper(root.left, x);
		} else {
			root.right = inserthelper(root.right, x);
		}

		return root;

	}

	public void insert(int x) {
		root = inserthelper(root, x);
		size++;

	}

	public BinaryTreeNode<Integer> deleteNode(int x) {
		 root=deleteNodeHelper(root,x);
		 return root;

	}

	public BinaryTreeNode<Integer> deleteNodeHelper(BinaryTreeNode<Integer> root, int x) {
		if (root == null)
			return root;

		if (x < root.data) {
			root.left = deleteNodeHelper(root.left, x);
		} else if (x > root.data) {
			root.right = deleteNodeHelper(root.right, x);
		} 

		else if (root.left == null && root.right == null)
				return null;
			// }
		else 	if (root.left == null) {
				return root.right;
				
			} else if (root.right == null)
				return root.left;
		   else {
			
			BinaryTreeNode<Integer> node = findSucc(root.right); // find succeor
			root.data = node.data;
			
			root.right = deleteNodeHelper(root.right,node.data);
		}

		return root;
	}

	private BinaryTreeNode<Integer> findSucc(BinaryTreeNode<Integer> right) {
		// TODO Auto-generated method stub
		while (root.right != null) {
			root = root.right; // root ke right ki sabse choti value
		}
		return root;
	}

	private BinaryTreeNode<Integer> findPre(BinaryTreeNode<Integer> root) {
		// TODO Auto-generated method stub
		while (root.right != null) {
			root = root.right; // root ke left ki sabse badi value
		}
		return root;

	}

//    private static BSTDeleteReturn deleteDataHelper(BinaryTreeNode<Integer> root, int x){
//        if(root==null)
//            return new BSTDeleteReturn(null, false);
//        if(root.data<x){
//            BSTDeleteReturn outpurRight= deleteDataHelper(root.right,x);
//            root.right=outputRight.root;
//            outputRight.root= root;
//            return outpurRight;
//         }
//         if(root.data>x){
//             BSTDeleteReturn outpurLeft= deleteDataHelper(root.left,x);
//             root.left=outputLeft.root;
//             outputLeft.root= root;
//             return outpurLeft;
//          }
//
//          //0 children
//          if(root.left == null && root.right==null)
//              return new BSTDeleteReturn(null, true);
//
//          //only left child
//          if(root.left != null && root.right==null)
//              return new BSTDeleteReturn(root.left, true);
//
//          //only right child
//          if(root.left == null && root.right!=null)
//              return new BSTDeleteReturn(root.right, true);
//
//          //both children present
//          int rightMax=  largest(root.right);
//          root.data= rightMax;
//          BSTDeleteReturn outputRight= deleteDataHelper(root.right, rightMax);
//          root.right= outputRight.root;
//          return new BSTDeleteReturn(root.roght, true);
//
//
//    }
//
//    public boolean deleteData(int x){
//        BSTDeleteReturn output= deleteDataHelper(root,x);
//        root= output.root;
//        if(output.deleted){
//            size--;
//        }
//        return output.deleted;
//    }

	public int size() {
		return size;
	}

	public void printTree(BinaryTreeNode<Integer> root) {
		if (root == null)
			return;

		System.out.println(root.data);
		printTree(root.left);
		printTree(root.right);

	}

	public void printTree() {
		printTreeHelper(root);
	}

	public void printTreeHelper(BinaryTreeNode<Integer> node) {
		if (node == null) {
			return;
		}
		System.out.print(node.data + ":");
		if (node.left != null) {
			System.out.print("L " + node.left.data + ", ");
		}
		if (node.right != null) {
			System.out.print("R " + node.right.data);
		}
		System.out.println();

		printTreeHelper(node.left);
		printTreeHelper(node.right);

	}

}
