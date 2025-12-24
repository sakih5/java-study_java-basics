public class ControlFlow {
    public static void main(String args[]){
        // if文
        int score = 85;
        if (score >= 80){
            System.out.println("合格");
        } else {
            System.out.println("不合格");
        }

        // for文
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // while文
        int count = 0;
        while (count < 3) {
            System.out.println(count);
            count++;
        }
    }
}
