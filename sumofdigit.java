public class sumofdigit {
    public static void main(String[] args) {
        int totalSum = 0;
        for (int number = 10; number <= 950; number++) {
            if (number % 6 == 0 && number % 9 == 0) {

                totalSum += number;
            }
        }

        System.out.println("The sum of all integers between 10 and 950 that are divisible by both 6 and 9 is: " + totalSum);
    }
}
    

