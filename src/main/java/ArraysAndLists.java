import java.util.ArrayList;

public class ArraysAndLists {
    public static void main(String Args[]) {
        // Array
        String[] names = {"太郎", "花子", "次郎"};
        System.out.println(names[0]);
        System.out.println(names[1]);
        System.out.println(names.length);

        for (int i = 0; i< names.length; i++) {
            System.out.println(names[i]);
        }

        // ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers.get(0));
        System.out.println(numbers.size());

        for (int i = 0; i < numbers.size(); i++){
            System.out.println(numbers.get(i));
        }
    }
}
