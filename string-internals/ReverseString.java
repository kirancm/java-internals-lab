import java.util.Scanner;
public class ReverseString {
    public static void main(String[] args) {
        String originalString = "hello";
        char[] arr = originalString.toCharArray();
        String reverse = "";
        for (int i=arr.length-1;i>=0;i--) {
            reverse = reverse + arr[i];
        }
        System.out.println(reverse);
    }
}