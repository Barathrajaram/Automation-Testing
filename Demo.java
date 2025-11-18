import java.util.Arrays;

public class Demo {

    public static void main(String[] args) {

        int num[] = { 1, 2, 8, 6, 5, 3, 7, 4 };

        Arrays.sort(num);

        int length = num.length; // to get the count
        System.out.println(length);

        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }

        System.out.println("The largest value in the array is :" + num[num.length - 1]);
        System.out.println("The second largest value in the array is :" + num[num.length - 2]);
        System.out.println("The second smallest value in the array is :" + num[1]);

        // Instance array
        String name[] = new String[5];
        name[0] = "mukesh";
        name[1] = "Prakash";
        name[2] = "Ashwant";
        name[3] = "Manikandan";
        name[4] = "Dinesh";

        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i]);
        }
    }
}
