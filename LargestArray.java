package Task6Array;

public class LargestArray {
	public static void main(String[] args) {

		int arr[] = {40, 10, 80, 25, 5};

		int max = arr[0];

		for (int i = 1; i < arr.length; i++) {

			if (arr[i] > max) {
				max = arr[i];
			}
		}

		System.out.println("Max = " + max);
	}
}
