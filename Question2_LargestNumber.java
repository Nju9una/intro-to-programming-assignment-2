public class Question2_LargestNumber {

    public static void main(String[] args) {

        int[] numbers = {12, 45, 23, 67, 34, 89};

        int largest = numbers[0];

        for(int i = 1; i < numbers.length; i++){

            if(numbers[i] > largest){
                largest = numbers[i];
            }

        }

        System.out.println("Largest number is: " + largest);

    }
}