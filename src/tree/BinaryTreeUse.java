package tree;
import java.util.*;

public class BinaryTreeUse {
	

	
	public static BinaryTreeNode<Integer>takeInputBetter(boolean isRoot,int parentData, boolean isLeft) {
		if(isRoot) {
		System.out.print("Enter the root ");
		}else {
			if(isLeft) {
				System.out.print("Enter left child of " + parentData);
			}else {
			System.out.print("Enter right child of " + parentData);
			}
		}
		
		Scanner sc = new Scanner(System.in);
		int rootdata = sc.nextInt();
		
		if(rootdata == -1)
			return null;
		
		BinaryTreeNode<Integer>root = new BinaryTreeNode<Integer>(rootdata);
		BinaryTreeNode<Integer>leftchild = takeInputBetter(false,rootdata,true);
		BinaryTreeNode<Integer>rightchild = takeInputBetter(false,rootdata,false);
		root.left = leftchild;   //build the parent-child relationships.
		root.right = rightchild;	//build the parent-child relationships.	
		return root;
		
	}
	public static BinaryTreeNode<Integer>takeInput() {
		
		Scanner sc = new Scanner(System.in);
		int rootdata = sc.nextInt();
		
		if(rootdata== -1)
			return null;
		
		BinaryTreeNode<Integer>root = new BinaryTreeNode<>(rootdata);
		BinaryTreeNode<Integer>leftchild = takeInput();
		BinaryTreeNode<Integer>rightchild = takeInput();
		
		root.left = leftchild;   //build the parent-child relationships.
		root.right = rightchild;	//build the parent-child relationships.	
		
		return root;
		
	}
	
	
	
public static void printtree(BinaryTreeNode<Integer>root) {
	
	if(root == null)
		return;
		
		System.out.print(root.data+" ");
		
		if(root.left != null)
			System.out.print("L :"+root.left.data+" ");
		
		if(root.right != null)
			System.out.print("R :"+root.right.data+" ");
		
		System.out.println();
				
		 printtree(root.left);
		 printtree(root.right);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		BinaryTree<Integer>root = new BinaryTree<>(1);

		
//		BinaryTree<Integer>rootlft = new BinaryTree<>(2);
//		BinaryTree<Integer>rootright = new BinaryTree<>(3);
//		
//		
//		 root.left = rootlft;
//		 root.right = rootright;
//		
//		 BinaryTree<Integer>tworight = new BinaryTree<>(4);
//		 BinaryTree<Integer>twoleft = new BinaryTree<>(5);
//		 
//		 rootlft.left    = tworight;
//		 rootright.right = twoleft;
//		 
		BinaryTreeNode<Integer>root = takeInputBetter(true,0,true);
		 printtree(root);
		
	}

}
