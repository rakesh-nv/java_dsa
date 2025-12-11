package prepInsta;

public class GettingStarted {
    public static void main(String[] args) {
        // sum of n natural number given range
        // int from = 0;
        // int to = 10;
        // System.out.println(sumOfNNatualNo(from , to));

        // // prime no or not
        // int prime = 10;
        // System.out.println("Is Prime : " + primeOrNot(prime));

        // // print the prime number at givan internval
        // int from = 1, to = 20;
        // allPrimeNumbers(from, to);

        // sum of digits of number
        // System.out.println(sumofDigits(12345));

        // revers a number
        // System.out.println(reverseANum(12345));

        // Armstromg no

        // System.out.println(armstrongNO(1634));

        // fibinochi(5);

        // factorialOfNum(5);

        // factersOfANumber(10);

        // strongNum(145);

        // perfectNumber(6);

        // perfectSquear(49);

        // automorphic(5);

        // harshad(4991);

        abundantNum(18); 

    }

    private static int sumOfNNatualNo(int from, int to) {
        int res = from;
        System.out.println(from + " " + to);
        for (int i = from; i < to; i++) {
            res += i;
        }
        return res;
    }

    private static boolean primeOrNot(int prime) {
        boolean res = true;
        if (prime < 2) {
            res = false;
        }
        for (int i = 2; i < prime / 2; i++) {
            if (prime % i == 0) {
                res = false;
                break;
            }
        }
        return res;
    }

    private static void allPrimeNumbers(int from, int to) {

        for (int i = from; i < to; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }

    }

    private static boolean isPrime(int prime) {
        boolean res = true;
        if (prime < 2)
            return false;
        for (int i = 2; i < prime / 2; i++) {
            if (prime % i == 0) {
                res = false;
                break;
            }
        }
        return res;
    }

    private static int sumofDigits(int num) {
        int sum = 0;
        while (num != 0) {
            sum += num % 10;
            num = num / 10;
        }
        return sum;
    }

    private static int reverseANum(int num) {
        int res = 0;
        while (num != 0) {
            int rem = num % 10;
            res = res * 10 + rem;
            num = num / 10;
        }
        return res;
    }

    private static boolean armstrongNO(int num) {
        int temp = num;
        int sum = 0;
        // find len of num
        int len = lenOfNum(temp);

        while (temp != 0) {
            int rem = temp % 10;
            sum = sum + (int) Math.pow(rem, len);
            temp = temp / 10;
        }
        return num == sum;
    }

    private static int lenOfNum(int num) {
        int len = 0;
        while (num != 0) {
            int rem = num % 10;
            num = num / 10;
            len++;
        }
        return len;
    }


    private static void fibinochi(int num) {
        int a = 0, b = 1;
        System.out.println(a + "," + b);
        for (int i = 2; i < num; i++) {
            int res = (i - 1) + (i - 2);
            System.out.println(res);
        }

    }

    private static int factorialOfNum(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    private static void factersOfANumber(int num) {

        for (int i = 1; i <= num; i++) {
            if ((10 % i) == 0) {
                System.out.println(i);
            }
        }
    }

    private static void strongNum(int num) {
        int temp = num;
        int res = 0;
        while (num != 0) {
            int rem = num % 10;
            res += factorialOfNum(rem);
            num = num / 10;
        }
        System.out.println(temp == res);
        System.out.println(res);
        System.out.println(temp);
    }

    private static void perfectNumber(int num) {

        int temp = num;
        int res = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                res += i;
                System.out.println(res);
            }
        }
        System.out.println(temp + " " + res);
        System.out.println(temp == res);
    }

    // private static boolean isFactor(int num){
    // boolean isfactor= false;
    // for(int i=1; i<= num; i++){
    // if(num % i == 0){

    // }

    // }
    // return isfactor;
    // }

    public static void perfectSquear(int num) {
        if (num > 0) {
            int sqr = (int) Math.sqrt(num);
            System.out.println((sqr * sqr) == num);
        }
    }

    public static void automorphic(int num) {
        int lastDigit = (num * num) % 10;
        System.out.println(lastDigit + " " + num);
        System.out.println(lastDigit == num);

    }


    public static void harshad(int num){
        int sumOfDigits = sumofDigits(num);
        System.out.println(num / sumOfDigits);

    }


    public static void abundantNum(int num){
        int sum = sumOfFactors(num);
        System.out.println(sum > num);
    }

    public static int sumOfFactors(int num){
        int sum = 0;
        for(int i=1; i<num; i++){
            if(num % i == 0){
                sum +=i;
            }
        }
        return sum;
    }
}
