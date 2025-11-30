package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i = 3;
		i = squared(5);
		System.out.println(i);
	}

	public static int squared(int x) {
		x = (x + 1) * (x + 1);
		return x;
	}

}