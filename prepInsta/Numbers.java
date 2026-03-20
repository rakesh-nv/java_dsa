package prepInsta;

public class Numbers {
    public static void main(String[] args) {

        // hcf(36, 60);

        // lcm(12,14);

        // gcd(12, 30);

        // binaryToDecimal(101100001);

        // replaceZeroWithOne(706120678);
        isPrimNum(2);
    }

    public static void isPrimNum(int num){
        boolean isPrim = true;
        
        for(int i=2; i< Math.sqrt(num);i++){
            if(i<=1)
                isPrim= false;
            if(num % i==0){
                isPrim = false;
            }
        }
        System.out.println(isPrim);
    }

    public static void hcf(int num1, int num2) {
        int hcf = 0;
        for (int i = 1; i < Math.min(num1, num2); i++) {
            if (num1 % i == 0 && num2 % i == 0) {
                hcf = i;
            }
        }
        System.out.println(hcf);
    }

    public static void lcm(int num1, int num2) {
        int lcm = 0;
        for (int i = Math.max(num1, num2); i <= num1 * num2; i++) {

            if (i % num1 == 0 && i % num2 == 0) {
                lcm = i;
                break;
            }
        }
        System.out.println(lcm);
    }

    public static void gcd(int num1, int num2) {
        int gcd = 0;

        for (int i = 1; i <= Math.min(num1, num2); i++) {
            if (num1 % i == 0 && num2 % i == 0) {
                gcd = i;
            }
        }
        System.out.println(gcd);
    }

    public static void binaryToDecimal(int binary) {
        int dece = 0;
        int index = 0;
        while (binary > 0) {
            int rem = binary % 10;
            dece += rem * Math.pow(2, index);
            binary = binary / 10;
            index++;
        }
        System.out.println(dece);
    }

    public static void replaceZeroWithOne(int num) {

        String str =""+num;
        for(int i=0; i< str.length(); i++){
            if(str.charAt(i)== '0'){
                System.out.print('1');
                continue;
            }
            System.out.print(str.charAt(i));
        }
    }
}
