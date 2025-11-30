package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] a = { 1, 2, 3, 4, 5 }, b = { 1, 2, 3, 4, 5 };
		//boolean gleichheit;
		//gleichheit = compareArrays(a, b);
		//System.out.println("die beiden Arrays sind gleich: " + gleichheit);
	}

	public static boolean compareArrays(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		for (int i = 0; i < a.length; i++) {
			if (a[i] != b[i]) {
				return false;
			}
		}
		return true;
	}
}
