package heap;

import java.util.ArrayList;

public class priorityqueue<T> {

	private ArrayList<Element<T>> heap; // element is T type

	public priorityqueue() {
		// TODO Auto-generated constructor stub

		heap = new ArrayList<>();
	}

	
	public static void helper(int arr[], int i, int k) {

		int parent = 0;
		int max = 0;

		while (true) { 

			max = parent;
			int leftchild = 2 * parent + 1;
			int rightchild = 2 * parent + 2;

			if (leftchild < k && arr[leftchild] < arr[max]) {
				max = leftchild;
			}
			if (rightchild < k && arr[rightchild] < arr[max]) {
				max = rightchild;
			}

			if (max == parent)
				break;

			int temp = arr[parent];
			arr[parent] = arr[max];
			arr[max] = temp;
			parent = max;

		}

	}

	public static int[] inplaceHeapSort(int arr[]) {
		/*
		 * Your class should be named Solution Don't write main(). Don't read input, it
		 * is passed as function argument. Change in the given input itself. Taking
		 * input and printing output is handled automatically.
		 */

		int n = arr.length;

		for (int i = (n / 2) - 1; i >= 0; i--) {

			downhipify(arr, i, n);
		}

		for (int i = n - 1; i >= 0; i--) {
			int temp = arr[0];
			arr[0] = arr[i];
			arr[i] = temp;
			downhipify(arr, 0, i);
		}

		return arr;

	}

	private static void downhipify(int arr[], int i, int n) {

		int parent = i;
		int max = i;

		while (true) {

			max = parent;
			int leftchild = 2 * parent + 1;
			int rightchild = 2 * parent + 2;

			if (leftchild < n && arr[leftchild] < arr[max]) {
				max = leftchild;
			}
			if (rightchild < n && arr[rightchild] < arr[max]) {
				max = rightchild;
			}

			if (max == parent)
				break;

			int temp = arr[parent];
			arr[parent] = arr[max];
			arr[max] = temp;
			parent = max;
		}

	}

	public void insert(T value, int priority) {
		Element<T> e = new Element(value, priority);
		heap.add(e); // add will put element into the last positon of index

		int childIndex = heap.size() - 1;
		int parentIndex = (childIndex - 1) / 2;

		while (childIndex > 0) {
			if (heap.get(childIndex).priority < heap.get(parentIndex).priority) {

				Element temp = heap.get(childIndex);
				heap.set(childIndex, heap.get(parentIndex)); // childOndex me parentIndex ka Value
				heap.set(parentIndex, heap.get(parentIndex));
				childIndex = parentIndex;
				parentIndex = (childIndex - 1) / 2;
			} else {
				return;
			}
		}

	}

	public T getMin() throws priorityQueueException {
		if (isEmpty()) {
			throw new priorityQueueException();
		}

		return heap.get(0).value; // element.value will be given

	}

	public T removMin() throws priorityQueueException {

		if (isEmpty()) {
			throw new priorityQueueException();
		}
		// save the ans
		T ans = heap.get(0).value;

		// put last element
		heap.set(0, heap.get(heap.size() - 1));

		heap.remove(heap.size() - 1);

		int parent = 0;

		int left = 2 * parent + 1;
		int right = 2 * parent + 1;

		while (left < heap.size() - 1) {

			int smallest = parent;

			if (heap.get(left).priority < heap.get(smallest).priority) {
				smallest = left;
			}

			if (heap.get(right).priority < heap.get(smallest).priority) {
				smallest = right;
			}

			if (smallest == parent) {
				break;
			}

			// swap
			Element<T> temp = heap.get(parent); // 0th
			heap.set(parent, heap.get(smallest)); // 0th pare smallest
			heap.set(smallest, temp);

			parent = smallest;

		}
		return ans;
	}

	public int size() {
		return heap.size();

	}

	public boolean isEmpty() {
		if (size() == 0)
			return true;

		return false;

	}

}
