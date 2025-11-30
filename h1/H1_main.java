package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int a[] = { 1,2,3,4,5,6,7,8,9,0 }, b[] = {0,9,8,7,6,5,4,3,2,1 };
		//boolean mirror;
		//mirror = isMirrorArray(a, b);
		//System.out.println("die beiden Arrays spiegeln sich: " + mirror);
	}

	public static boolean isMirrorArray(int[] a, int[] b) {

		if (a.length != b.length) {
			return false;
		}

		for (int i = 0; i < a.length; i++) {
			if (a[i] != b[(b.length - 1) - i]) {
				return false;
			}

		}
		return true;
	}
}
