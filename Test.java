public class Test {
    public static void main(String[] args) {
        // Step 1: Create initial StringBuilder
        StringBuilder sb = new StringBuilder("Hello, World!");
        System.out.println("Initial String: " + sb);

        // Step 2: Use delete() to remove "World"
        // "World" starts at index 7 and ends before index 12
        sb.delete(7, 12);
        System.out.println("After delete(): " + sb);

        // Step 3: Use deleteCharAt() to remove comma at index 5
        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt(): " + sb);
    }
}
