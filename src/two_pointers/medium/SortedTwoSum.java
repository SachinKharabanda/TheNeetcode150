package two_pointers.medium;

public class SortedTwoSum {

    public int[] twoSum(int[] numbers, int target) {

        int j = numbers.length - 1;
        final int MAX = numbers[j];
        final int MIN = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            int search = target - numbers[i];

            if (search >= MIN && search <= MAX) {

                while (numbers[j] >= search) {

                    if (numbers[j] == search) {
                        return new int[] {i+1, j+1};
                    }

                    j--;
                }

            }

        }

        return null;

    }

}
