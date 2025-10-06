public class ReverseString {
    static String reverse(String s) {
        return (s.length() <= 1) ? s : reverse(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println(reverse("abc"));
    }
}
