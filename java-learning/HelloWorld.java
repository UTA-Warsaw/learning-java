public class HelloWorld {
    public String getMessage() {
        return "Hello, Piotr! Welcome to Java 🚀";
    }

    public static void main(String[] args) {
        HelloWorld app = new HelloWorld();
        System.out.println(app.getMessage());
    }
}
