package assignment6;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ColorOperations {

    public static void main(String[] args) {
        List<String> colors = Arrays.asList("Red", "orange", "Yellow", "green", "Blue", "indigo", "Violet");

        // 1. Create a list of colors in Uppercase and lowercase
        System.out.println("--- Uppercase and Lowercase Colors ---");
        List<String> uppercaseColors = colors.stream()
                                             .map(String::toUpperCase)
                                             .collect(Collectors.toList());
        System.out.println("Uppercase Colors: " + uppercaseColors);

        List<String> lowercaseColors = colors.stream()
                                             .map(String::toLowerCase)
                                             .collect(Collectors.toList());
        System.out.println("Lowercase Colors: " + lowercaseColors);
        System.out.println();

        // 2. Create a list of colors less than "m" in ascending order
        System.out.println("--- Colors Alphabetically Before 'm' ---");
        List<String> colorsBeforeM = colors.stream()
                                           .filter(color -> Character.toLowerCase(color.charAt(0)) < 'm')
                                           .sorted()
                                           .collect(Collectors.toList());
        System.out.println("Colors before 'm': " + colorsBeforeM);
        System.out.println();

        // 3. Create a list of colors with 5 alphabets or less in ascending order
        System.out.println("--- Colors with 5 or Fewer Alphabets ---");
        List<String> shortColors = colors.stream()
                                         .filter(color -> color.length() <= 5)
                                         .sorted()
                                         .collect(Collectors.toList());
        System.out.println("Colors with <= 5 alphabets: " + shortColors);
    }
}
