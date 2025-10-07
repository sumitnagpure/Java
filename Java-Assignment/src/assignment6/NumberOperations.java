package assignment6;

import java.util.List;

public class NumberOperations {

    // Method to apply a function to each number in a list
    public void operateOnNumbers(Function func, List<Integer> numbers) {
        for (Integer num : numbers) {
            System.out.println("Applying function to " + num + ": " + func.apply(num));
        }
    }
}