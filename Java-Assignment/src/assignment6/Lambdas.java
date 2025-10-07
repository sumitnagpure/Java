package assignment6;
import java.util.*;

public class Lambdas {
//	public int operateOnNumbers(Function func, int numbers) {
//		return func.apply(numbers);
//	}
	public static void main(String[] args) {
		// Lambda for squaring a number
		NumberOperations numberOperations = new NumberOperations();
        List<Integer> numbers = Arrays.asList(5, 7, 10);

        // 1. Calculate square of a number
        System.out.println("--- Calculating Squares ---");
        Function squareFunction = n -> n * n;
        numberOperations.operateOnNumbers(squareFunction, numbers);
        System.out.println();

        // 2. Calculate Factorial of a number
        System.out.println("--- Calculating Factorials ---");
        Function factorialFunction = n -> {
            int result = 1;
            for (int i = 1; i <= n; i++) {
                result *= i;
            }
            return result;
        };
        numberOperations.operateOnNumbers(factorialFunction, numbers);
        System.out.println();

        // 3. Print nearest even number
        System.out.println("--- Finding Nearest Even Numbers ---");
        Function nearestEvenFunction = n -> (n % 2 == 0) ? n : n + 1;
        numberOperations.operateOnNumbers(nearestEvenFunction, numbers);
		
	}

}
