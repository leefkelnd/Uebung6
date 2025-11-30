package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int a[]= {1,5,3,6,1};
		 int x = 3;
		 x = methode(a);
		 System.out.println(x);
	}
public static int methode(int[] a) {
	int max = -1;
	int k = a.length -1;
	for (int i = 0; i<k; i++) {
		for (int j=0; j<k; j++) {
			if (Math.abs(a[j]) > Math.abs(a[i])) {
				max = a[j];
			}
		}
	}
	return max;
}
}
// die Methode ignoriert, dass der Betrag entscheidend ist. 
// Wenn der betraglich zweitgrößte Wert also negativ ist, wird diese nicht erkannt.
// Wenn aalle Zahlen positiv sind, funktioniert die Methode