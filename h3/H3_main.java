package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//int[] a = { 1,2,3 }, b = { 2,3,1 };
		//boolean gleichheit;
		//gleichheit = compareArraysVal(a, b);
		//System.out.println("die beiden Arrays sind gleich: " + gleichheit);
	}

	public static boolean compareArraysVal(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		int k = 0, l = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (a[i] == a[j]) {
					k += 1;
				}
				if (a[i] == b[j]) {
					l += 1;
				}
			}
			if (k != l) {
				return false;
			}

		}
		return true;

	}
}
