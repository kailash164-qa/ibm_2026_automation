package coding;

public class PrimeNumber {

	public static void main(String[] args) {

		int num = 2;

		boolean isPrime = true;

		if (num <= 1) {
			isPrime = false;

		} else {

			for (int i = 2; i < num / 2; i++) {

				if (num % i == 0) {
					isPrime = false;
					break;
				}

			}
		}

		if (isPrime) {
			System.out.println("prime num:" + num);
		} else {
			System.out.println("not a prime num:" + num);
		}

	}

}
