package day01;

import java.util.Locale;

public class JavaBasicsPractice {
    public static void main(String[] args) {
        String baseURL = "Https://www.saucedemo.com/";
        int maxRetries = 3;
        boolean isHeadless = false;
        double loadTimeSeconds = 1.45;

        System.out.println("Testing: " + baseURL + " | Retries: " + maxRetries);
        if (loadTimeSeconds > 2.0) {
            System.out.println("WARN:Slow page load");
        } else {
            System.out.println("Pass: Page loaded within SLA");
        }
        String[] testUsers = {"standard_user", "locked_out_user", "problem_user"};
        for (int i = 0; i < testUsers.length; i++) {
            System.out.println("Row " + (i + 1) + ": " + testUsers[i]);
        }
        boolean result = isValidTitle("Swag Labs", "Swag Labs");
        System.out.println("Title matches: " + result);
        reverseString("Selenium");
        countVowels("Automation");
        findMax(new int[]{12,45,7,89,23});
    }

    public static boolean isValidTitle(String actual, String expected) {
        return actual.equals(expected);
    }
    public static void reverseString(String input)
    {
        String result="";
        for(int i=input.length()-1;i>=0;i--)
        {
            result+=input.charAt(i);
        }
        System.out.println(result);
    }
    public static void countVowels(String input)
    {
        int count=0;
        input=input.toLowerCase();
        for(int i=0;i<input.length();i++)
        {
            char ch=input.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                count++;
            }
        }
        System.out.println(count);
    }
    public static void findMax(int[] numbers)
    {
        int max_number=0;
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]>max_number)
            {
                max_number=numbers[i];
            }
        }
        System.out.println(max_number);
    }
}
