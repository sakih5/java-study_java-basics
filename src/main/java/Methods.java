public class Methods {
    public static void main(String[] args) {
        // ここでメソッドを呼び出す
        sayHello();
        greet("太郎");
        int result = add(5,3);
        System.out.println(result);
    }

    public static void sayHello() {
        System.out.println("Hello!");
    }

    public static void greet(String name) {
        System.out.println("こんにちは" + name + "さん！");
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
