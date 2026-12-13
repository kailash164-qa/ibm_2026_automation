package coding;

public class CountDigit {
	public static int countDigits(int num) {
		int count = 0;

		while (num != 0) {
			num = num / 10;
			count++;
		}

		return count;
	}

	public static void printFibonacci(int n) {
		int a = 0, b = 1;

		for (int i = 1; i <= n; i++) {
			System.out.print(a + " ");
			int c = a + b;
			a = b;
			b = c;
		}
	}

	static void swap(int a, int b) {
		a = a ^ b;
		b = a ^ b;
		a = a ^ b;
		System.out.println(a + "<-->" + b);
	}

	public static void swapAndPrint(int a, int b) {
		int temp = a;
		a = b;
		b = temp;

		System.out.println(a + "<-->" + b);
	}

	public static void swapWithoutThirdVariable(int a, int b) {

		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println(a + "<-->" + b);
	}

	static int reverseNumber(int num) {
		int rev = 0;
		while (num != 0) {
			rev = rev * 10 + num % 10;
			num /= 10;
		}
		return rev;
	}

	static boolean isPalindrome(int num) {
		int temp = num, rev = 0;
		while (num != 0) {
			rev = rev * 10 + num % 10;
			num /= 10;
		}
		return temp == rev;
	}

	static boolean isArmstrong(int num) {
		int temp = num, sum = 0;
		while (num != 0) {
			int d = num % 10;
			sum += d * d * d;
			num /= 10;
		}
		return temp == sum;
	}

	

	

	
	static int factorial(int n) {
		int fact = 1;
		for (int i = 1; i <= n; i++) {
			fact *= i;
		}
		return fact;
	}
	

	public static boolean isPerfectNumber(int num) {
		int sum = 0;

		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				sum += i;
			}
		}
		return sum == num;
	}

	public static boolean isStrongNumber(int num) {
		int sum = 0, temp = num;

		while (num != 0) {
			int digit = num % 10;
			sum += factorial(digit);
			num /= 10;
		}
		return sum == temp;
	}

	public static boolean isNeon(int num) {
		int square = num * num;
		int sum = 0;

		while (square > 0) {
			sum += square % 10;
			square /= 10;
		}

		return sum == num;
	}
	
	
	static int fibonacciRec(int n) {
		if (n <= 1)
			return n;
		return fibonacciRec(n - 1) + fibonacciRec(n - 2);
	}
	
	
	static int sumOfDigits(int num) {
		int sum = 0;
		while (num != 0) {
			sum += num % 10;
			num /= 10;
		}
		return sum;
	}

	public static int sumOfDigitsFromString(String str) {
		int sum = 0;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (Character.isDigit(ch)) {
				sum += ch - '0';
			}
		}
		return sum;
	}

	public static int sumUsingRegex(String str) {
		int sum = 0;
		String digits = str.replaceAll("[^0-9]", "");

		for (char ch : digits.toCharArray()) {
			sum += ch - '0';
		}
		return sum;
	}
	
	
	
	
	
	
	
	
	
	
	

	public static int largestOfThree(int a, int b, int c) {
		if (a >= b && a >= c) {
			return a;
		} else if (b >= a && b >= c) {
			return b;
		} else {
			return c;
		}
	}
	
	
	static boolean isPrime(int n) {
		if (n <= 1)
			return false;
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0)
				return false;
		}
		return true;
	}

	public static void checkEvenOdd(int num) {
		if (num % 2 == 0) {
			System.out.println(num + " is Even");
		} else {
			System.out.println(num + " is Odd");
		}
	}

	static void printStars(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}



	public static int decimalToBinary(int num) {
		int binary = 0;
		int place = 1;

		while (num != 0) {
			int remainder = num % 2;
			binary = binary + remainder * place;
			place = place * 10;
			num = num / 2;
		}
		return binary;
	}

//	int num = 25;
//	String octal = Integer.toOctalString(num);
//	System.out.println(octal);

	public static double calculatePower(double base, double exponent) {
		return Math.pow(base, exponent);
	}

	// Reusable method
	public static boolean isLeapYear(int year) {
		return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
	}

	public static double calculateSI(double p, double r, double t) {
		return (p * r * t) / 100;
	}

	public static double calculateCI(double p, double r, double t, int n) {
		return p * Math.pow((1 + (r / (100 * n))), (n * t)) - p;
	}

	public static void main(String[] args) {

		System.out.println("Simple Interest = " + calculateSI(1000, 5, 2));

		System.out.println("CI = " + calculateCI(1000, 10, 2, 1));

//Neon
		int num = 9;

		if (isNeon(num))
			System.out.println(num + " is Neon Number");
		else
			System.out.println(num + " is NOT Neon Number");
//Leap Year

		int year = 2024;

		if (isLeapYear(year)) {
			System.out.println(year + " is a Leap Year");
		} else {
			System.out.println(year + " is NOT a Leap Year");
		}
//Sum of digit

		String str = "1bc34";
		int sum = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (Character.isDigit(ch)) {
				sum = sum + ch - '0';
			}

		}
		System.out.println(sum);

		// GCD LOGIC

		int a = 20, b = 30;
		int gcd = 1;

		for (int i = 1; i <= a && i <= b; i++) {
			if (a % i == 0 && b % i == 0) {
				gcd = i;
			}
		}

		System.out.println("GCD = " + gcd);

	}

}
