public class ExceptionHandling {
    public static void main(String[] args){
        try {
            Integer[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("エラー: 配列の範囲外です");
            System.out.println("詳細: " + e.getMessage());
        }

        System.out.println("プログラムは続行されます");
    }
}
