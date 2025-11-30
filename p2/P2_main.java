package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 2, 3 };
		boolean wahr = true;
		wahr = pairwiseDifferent(a);
		System.out.println(wahr);
	}

	public static boolean pairwiseDifferent(int[] someNumbers) {

		int i;
		for (int i; i < (someNumbers.length); i++) {
			for (int j = i + 1; j < (someNumbers.length); j++) {
				if (someNumbers[i] == someNumbers[j]) {
					return false;
				}
			}
		}
		return true;
	}
}
