package tree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.ArrayList;
public class BinaryTreeQuestions {
	
	public static void replaceWithLargerNodesSum(BinaryTreeNode<Integer> root) {
                                                   
		help(root,0);
		printLevelWise(root);
		
	}

	public static int help(BinaryTreeNode<Integer> root,int sum){


		if(root == null)
		return sum;

		sum = help(root.right,sum);
		sum += root.data;
		root.data = sum;	
		sum = help(root.left,sum);	
		
		return sum;
		
	}
	
	public static void rootToLeafPathsSumToK(BinaryTreeNode<Integer> root, int k) {
		ArrayList<Integer>path = new ArrayList<>();
		helper(root,path,0,k);

	}

	private static void helper(BinaryTreeNode<Integer> root,ArrayList<Integer>path,int sum,int k) {

		if(root == null)
		return;

		path.add(root.data);
		sum+=root.data;

		if(sum == k){
			if(root.left == null && root.right == null)
			for(int value : path){
				System.out.print(value+" ");
			}
			System.out.println();
		}
         
		 helper(root.left,path,sum,k);
		 helper(root.right,path,sum,k);

		 path.remove(path.size() -1);
	}

	
	public static void insertDuplicateNode(BinaryTreeNode<Integer> root) {
		//Your code goes here
		 if(root == null)
		 return;
		 
//      BinaryTreeNode<Integer>Droot = root;

		 BinaryTreeNode<Integer>oldLeft = root.left;
		  BinaryTreeNode<Integer>duplicate = new BinaryTreeNode<>(root.data);

		  root.left = duplicate; //rot ka left pointing to duplicat
		  duplicate.left = oldLeft;  // dupliacte ka left pointing to oldleft
	
		  
		 insertDuplicateNode(oldLeft);	
		 insertDuplicateNode(root.right);

		}
	
	public static int DiameterTree(BinaryTreeNode<Integer> root)
	{

		if (root == null)
			return 0;

		int leftDmter = DiameterTree(root.left);
		int rightDmter = DiameterTree(root.right);
		int rootDmter = height(root.left) + height(root.right);
		
		return Math.max(rootDmter,Math.max(leftDmter,rightDmter));
	}

	public static boolean BalancedOrNot(BinaryTreeNode<Integer> root) {

		if (root == null) {
//			System.out.println(true);
			return true;
		}

		int h1 = height(root.left);
		int h2 = height(root.right);

		if (Math.abs(h1 - h2) > 1) {
			// System.out.println(false);
			return false;
		}

		return BalancedOrNot(root.left) && BalancedOrNot(root.right);

	}

	public static BinaryTreeNode<Integer> deleteLeafNode(BinaryTreeNode<Integer> root) {

		if (root == null)
			return null;

		if (root.left == null && root.right == null) {
			root = null;
			return root;
		}
		root.left = deleteLeafNode(root.left);
		root.right = deleteLeafNode(root.right);

		return root;
	}

	public static int numLeavesCodingNinga(BinaryTreeNode<Integer> root) {

		if (root == null) {
			return 0;
		}

		if (root.left == null && root.right == null) {
			return 1;
		}

		return numLeavesCodingNinga(root.left) + numLeavesCodingNinga(root.right);
	}

	public static void printAtDepthKCodingNinga(BinaryTreeNode<Integer> root, int k) {

		if (root == null) {
			return;
		}

		if (k == 0) {
			System.out.println(root.data);
			return;
		}

		printAtDepthKCodingNinga(root.left, k - 1);
		printAtDepthKCodingNinga(root.right, k - 1);
	}

	public static void PrintNodeAt_Depth_K(BinaryTreeNode<Integer> root, int k) {
		HelperPrintNodeK(root, k, 1);
	}

	public static void HelperPrintNodeK(BinaryTreeNode<Integer> root, int k, int i) {

		if (root == null)
			return;

		if (i == k) {
			System.out.print(root.data + " ");
		}

		if (root.left != null) {
			HelperPrintNodeK(root.left, k, i + 1);

		}
		if (root.right != null) {
			HelperPrintNodeK(root.right, k, i + 1);
		}

	}

	public static int NoofLeafNode(BinaryTreeNode<Integer> root) {

		if (root == null)
			return 0;

		int ans = 0;
		int a = 0;
		int b = 0;

		if (root.left == null && root.right == null) {
			ans++;
		}

		if (root.left != null) {

			a += NoofLeafNode(root.left);
		}
		if (root.right != null) {
			b += NoofLeafNode(root.right);

		}

		return ans + a + b;

	}

	public static BinaryTreeNode<Integer> NodeWithLargestData(BinaryTreeNode<Integer> root) {

		if (root == null)
			return null;

		BinaryTreeNode<Integer> max = root;

		if (root.left != null) {
			BinaryTreeNode<Integer> Lf = NodeWithLargestData(root.left);
			if (max.data < Lf.data)
				max = Lf;

		}
		if (root.right != null) {
			BinaryTreeNode<Integer> Rg = NodeWithLargestData(root.right);
			if (max.data < Rg.data)
				max = Rg;
		}

		return max;

	}

	public static void printNodesWithoutSibling(BinaryTreeNode<Integer> root) {
		// Your code goes here

		if (root == null)
			return;

		if (root.left != null && root.right == null)
			System.out.print(root.left.data + " ");

		if (root.left == null && root.right != null)
			System.out.print(root.right.data + " ");

		if (root.left != null) {
			printNodesWithoutSibling(root.left);
		}
		if (root.right != null) {
			printNodesWithoutSibling(root.right);
		}
	}

	public static void changeToDepthTree(BinaryTreeNode<Integer> root) {
		// Your code goes here

		helper(root, 0);
	}

	public static void helper(BinaryTreeNode<Integer> root, int i) {

		if (root == null)
			return;

		root.data = i;

		if (root.left != null) {
			helper(root.left, i + 1);

		}
		if (root.right != null) {
			helper(root.right, i + 1);
		}

		return;

	}

	public static int height(BinaryTreeNode<Integer> root) {

		if (root == null)
			return 0;

		int h1 = 0;
		int h2 = 0;

		if (root.left != null) {
			h1 = height(root.left);
		}
		if (root.right != null) {
			h2 = height(root.right);
		}

		return 1 + Math.max(h1, h2);
	}

	public static void postOrder(BinaryTreeNode<Integer> root) {
		// Your code goes here

		if (root == null)
			return;

		// System.out.print(root.data+" ");

		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.data + " ");

		return;
	}

	public static void printLevelWise(BinaryTreeNode<Integer> root) {

		if (root == null)
			return;

		Queue<BinaryTreeNode<Integer>> q = new LinkedList<>();
		q.add(root);

		while (!q.isEmpty()) {
			BinaryTreeNode<Integer> front = q.poll();
			System.out.print(front.data + ":");

			if (front.left == null) {
				System.out.print("L:-1,");
			} else {
				q.add(front.left);
				System.out.print("L:" + front.left.data + ",");
			}

			if (front.right == null) {
				System.out.print("R:-1");
			} else {
				q.add(front.right);
				System.out.print("R:" + front.right.data);
			}
			System.out.println();
		}
	}

	public static BinaryTreeNode<Integer> levelwiseInput() {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter  root");
		int rootdata = sc.nextInt();

		if (rootdata == -1)
			return null;

		BinaryTreeNode<Integer> root = new BinaryTreeNode<>(rootdata);

		Queue<BinaryTreeNode<Integer>> q = new LinkedList<>(); // q is having nodes inside it
		q.add(root);

		while (!q.isEmpty()) {
			BinaryTreeNode<Integer> front = q.poll();
			System.out.println("enter leftchild of front  :" + front.data + "= ");

			int left = sc.nextInt();
			if (left != -1) {
				BinaryTreeNode<Integer> leftchild = new BinaryTreeNode<>(left);
				front.left = leftchild;
				q.add(leftchild);
			}

			System.out.println("enter rightchild of front  :" + front.data + " = ");
			int right = sc.nextInt();
			if (right != -1) {
				BinaryTreeNode<Integer> rightchild = new BinaryTreeNode<>(right);
				front.right = rightchild;
				q.add(rightchild);
			}
		}
		return root;

	}

	public static int noOfNodes(BinaryTreeNode<Integer> root) {
		if (root == null)
			return 0;
		int leftChild = noOfNodes(root.left);
		int rightChild = noOfNodes(root.right);

		return 1 + leftChild + rightChild;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);

		BinaryTreeNode<Integer> rootlft = new BinaryTreeNode<>(2);
		BinaryTreeNode<Integer> rootright = new BinaryTreeNode<>(3);

		root.left = rootlft;
		root.right = rootright;

		BinaryTreeNode<Integer> tworight = new BinaryTreeNode<>(9);
		BinaryTreeNode<Integer> twoleft = new BinaryTreeNode<>(5);

		rootlft.left = tworight;
		rootright.right = twoleft;

		// BinaryTree<Integer>root2 = levelwiseInput();

		// BinaryTreeUse.printtree(root2);
//		printLevelWise(root);
//		postOrder(root);
//		changeToDepthTree(root);
//		printLevelWise(root);
//		
//		printNodesWithoutSibling(root);

//		System.out.println(NodeWithLargestData(root).data);
//		System.out.println(NoofLeafNode(root))

		
//		PrintNodeAt_Depth_K(root,2);
//		BinaryTree<Integer>newroot = deleteLeafNode(root);
//		printLevelWise(newroot);
//		 
//		System.out.println(BalancedOrNot(root));
//		System.out.println(DiameterTree(root));
//		insertDuplicateNode(root);
//		printLevelWise(root);
//		rootToLeafPathsSumToK(root,9);
		replaceWithLargerNodesSum(root);
		
		
		

	}
}
