public class Operators {
    public static void main(String args[]){
        // 算術演算子
        int a = 10;
        int b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        // 比較演算子
        int x = 5;
        int y = 10;
        System.out.println(x == y);
        System.out.println(x != y);
        System.out.println(x > y);
        System.out.println(x < y);

        // 論理演算子
        boolean isAdult = true;
        boolean hasLicense = false;
        System.out.println(isAdult && hasLicense);
        System.out.println(isAdult || hasLicense);
        System.out.println(!isAdult);
    }
}
