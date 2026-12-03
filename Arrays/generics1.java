// create a List<String> of three names. print its size, then each name with a for loop and get(i)

import java.util.List;
import java.util.ArrayList;

public class generics1 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Hedy");
        System.out.println(names.size());
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }
    }

}
