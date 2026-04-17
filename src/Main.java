public class Main {
    public static void main(String[] args) {
        String q = "HELLO";
        String revq = "";

        for (int i = q.length() - 1; i >= 0; i--) {
            revq += q.charAt(i);
        }
        System.out.println("Test case 1:\n ");
        System.out.println("Original: " + q);
        System.out.println("Reversed: " + revq);

        if (q.equals(revq)) {
            System.out.println("It is a palindrome!");
        } else {
            System.out.println("Not a palindrome.");
        }
        String p = "SWIMS";
        String revp = "";

        for (int i = p.length() - 1; i >= 0; i--) {
            revp += p.charAt(i);
        }
        System.out.println("Test case 1:\n ");
        System.out.println("Original: " + p);
        System.out.println("Reversed: " + revp);

        if (p.equals(revp)) {
            System.out.println("It is a palindrome!");
        } else {
            System.out.println("Not a palindrome.");
        }
    }
}