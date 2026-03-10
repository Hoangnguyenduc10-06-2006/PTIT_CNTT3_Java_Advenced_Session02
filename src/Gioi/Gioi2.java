package Gioi;

import java.util.ArrayList;
import java.util.List;

public class Gioi2 {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();

        users.add(new User("U001","dức"));
        users.add(new User("U002","đức1"));
        users.add(new User("U003","ức2"));
        users.add(new User("U004","đưc3"));

        users.stream()
                .map(User::getName)
                .forEach(System.out::println);
    }
}
