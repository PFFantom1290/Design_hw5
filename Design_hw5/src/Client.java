public class Client {
    public static void main(String[] args) {
        String[] testArray = {"S", "H", "E", "L", "L", "S", "O", "R", "T", "R", "O", "C", "K", "S"};

        System.out.println("Array before sorting:");
        for (String s : testArray) {
            System.out.print(s + " ");
        }
        System.out.println("\n");

        Shell.sort(testArray);

        System.out.println("Array after sorting:");
        for (String s : testArray) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}