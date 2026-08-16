package CodingNinga;

public class practice {
	public static void main(String[] args) {
		int arr1[] = { 1, 3, 4, 5, 6, 7, 8, 9 };
		int arr2[] = { 3, 1, 5, 6, 9, 7, 4, 8 };
		int sum = (arr1.length > arr2.length ? arr1.length : arr2.length) + 1;
		int out[] = new int[sum];

		// res(arr1, arr2, out);
		// su(arr1);
		// truplet(arr2,10);
		// selectionSort(arr2);
		//truplet(arr2, 10);
		//trup(arr2, 16);
        // print(arr2);
		

	}

	public static void print(int ar[]) {
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i] + " ");
		}
	}

	public static void res(int arr1[], int arr2[], int out[]) {

		int i = arr1.length - 1;
		int j = arr2.length - 1;
		// int k =out.length -1;
		// int div = 0;
		int r = 0;
		int sum = 0;
		int cry = 0;
		int k = out.length - 1;

		while (i >= 0 && j >= 0) {

			sum = (arr1[i] + arr2[j]) + cry;
			r = sum % 10;
			out[k] = r;
			cry = sum / 10;
			i--;
			j--;
			k--;
		}

		while (i >= 0) {

			sum = (arr1[i]) + cry;

			r = sum % 10;

			out[k] = r;
			cry = sum / 10;
			i--;
			k--;
		}

		while (j >= 0) {

			sum = (arr2[j]) + cry;

			r = sum % 10;
			out[k] = r;
			cry = sum / 10;
			j--;
			k--;
		}
		if (cry > 0)
			out[k] = cry;

		return;
	}

	public static void su(int arr[]) {
		for (int i = 1; i < arr.length; i++) {
			arr[i] = arr[i - 1] + arr[i];
		}

	}

	public static void selectionSort(int arr[]) {
		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}

	public static void truplet(int arr[], int nums) {
		selectionSort(arr);
		int i = 0;
		int[] store = new int[3];
		for (; i < arr.length; i++) {

			if (i > 0 && arr[i] == arr[i - 1])
				continue;

			int j = i + 1, k = arr.length - 1;
			while (j < k) {
				int sum = arr[i] + arr[j] + arr[k];

				if (sum < nums) {
					j++;
				}

				if (sum > nums) {
					k--;
				}

				else if (sum == nums) {
					store = new int[] { arr[i], arr[j], arr[k] };

					j++;
					k--;
				}
				while (j < k && arr[j] == arr[j - 1]) {
					j++;
				}

			}
		}
		print(store);
	}

	public static void trup(int arr[], int num) {
		int n = arr.length;
		int count = 0;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				for (int k = j + 1; k < n; k++) {
					int sum = arr[i] + arr[j] + arr[k];
					if (sum == num)
						count++;
				}
			}
		}
        System.out.print(count);
	}
}
