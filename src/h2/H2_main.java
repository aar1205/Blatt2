package h2;

public class H2_main {
	public static void main (String[]args) {
		int i = 3;
		int j = 5;
		int k = 8;
		int max = 0;
		int min = 0;
		
		if (i>j && i>k) {
			max = i;
		}
		if (j>i && j>k) {
			max = j;
		}
		if (k>i && k>j) {
			max = k;
		}
		if (i<j && i<k) {
			min = i;
		}
		if (j<i && j<k) {
			min = j;
		}
		if (k<i && k<j) {
			min = k;
		}

		
		
		System.out.println("Maximum ist " + max);
		System.out.println("Minimum ist " + min);
}
}
