package tree;

//import QueueLinkedlist;
//import java.util.Queue;
import java.util.Scanner;

import queue.QueueEmptyException;
import queue.QueueLinkedlist;

public class GenericTree {
	public static void changeToDepthTree(BinaryTreeNode<Integer> root) {
		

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

	public static int greaterThanX(TreeNode<Integer> root, int x) throws QueueEmptyException {
		QueueLinkedlist<TreeNode<Integer>> q = new QueueLinkedlist<>();
		int count = 0;
		q.enqueue(root);
//		if(root.data > x) {
//			count++;
//		}

		while (!q.isEmpty()) {
			TreeNode<Integer> front = q.dequeue();
			if (front.data > x) {
				count++;
			}

			for (int i = 0; i < front.children.size(); i++) {
				q.enqueue(front.children.get(i));
			}

		}
		return count;
	}

	public static TreeNode<Integer> takeTnput() throws QueueEmptyException {
		Scanner s = new Scanner(System.in);
		QueueLinkedlist<TreeNode<Integer>> pendingNodes = new QueueLinkedlist<>();// empty Q
		System.out.println("Enter thr root data");
		int rootdata = s.nextInt();
		if (rootdata == -1)
			return null;

		TreeNode<Integer> root = new TreeNode<Integer>(rootdata); // arrayList
		pendingNodes.enqueue(root);

		while (!pendingNodes.isEmpty()) {
			TreeNode<Integer> front = pendingNodes.dequeue();
			System.out.println("Enter no.of children " + front.data);
			int numChild = s.nextInt();
			for (int i = 0; i < numChild; i++) {
				System.out.println("enter the " + i + "th child data for " + front.data);
				int childdata = s.nextInt();
				TreeNode<Integer> childNode = new TreeNode<>(childdata);
				front.children.add(childNode);
				pendingNodes.enqueue(childNode);
			}
		}
		return root;

	}

	public static void printTree(TreeNode<Integer> root) {
		if (root == null)
			return;

//		System.out.print(root.data + " :");
		for (int i = 0; i < root.children.size(); i++) {
			System.out.print(root.children.get(i).data + " ");
		}
		System.out.println();
		for (int i = 0; i < root.children.size(); i++) {
			TreeNode<Integer> child = root.children.get(i);
			printTree(child);
			System.out.print(child.data);
		}
	}

	public static int noOfNodes(TreeNode<Integer> root) {

		int count = 1;

		for (int i = 0; i < root.children.size(); i++) {
			count += noOfNodes(root.children.get(i));
		}
		return count;
	}

	public static int sumOfNodes(TreeNode<Integer> root) {

		int sum = root.data;

		for (int i = 0; i < root.children.size(); i++) {
			sum += sumOfNodes(root.children.get(i));
		}
		return sum;
	}

	public static void main(String[] args) throws QueueEmptyException {

		TreeNode<Integer> root = new TreeNode<>(4);
		TreeNode<Integer> node1 = new TreeNode<>(3);
		TreeNode<Integer> node2 = new TreeNode<>(2);
		TreeNode<Integer> node3 = new TreeNode<>(1);
		TreeNode<Integer> node4 = new TreeNode<>(5);
		TreeNode<Integer> node5 = new TreeNode<>(6);

		root.children.add(node1);
		root.children.add(node2);
		root.children.add(node3);

		node2.children.add(node4);
		node2.children.add(node5);

//		printTree(root);
//		System.out.println(noOfNodes(root));
//		System.out.println(sumOfNodes(root));

//		TreeNode<Integer>rot = takeTnput(root);
//		printTree(root);
//		System.out.println(greaterThanX(root,4));
		System.out.println((root));
	}

}
