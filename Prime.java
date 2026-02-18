public class Prime {

    public static void main(String[] args) {

        int num = 5;

        if(num <= 1) {
            System.out.println("Not Prime Number");
            return;
        }

        for(int i = 2; i <= num/2; i++) {
            if(num % i == 0) {
                System.out.println("Not Prime Number");
                return;
            }
        }

        System.out.println("Prime Number");
    }
}
