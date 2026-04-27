public class UC2 {
    public static void main (String[] args) {
        // Check if the user actually provided an argument
        if (args.length > 0) {
            String name = args[0];
            System.out.print("Hello, " + name + "!");
        } else {
            System.out.print("Hello, app! (No name provided)");
        }
    }
}