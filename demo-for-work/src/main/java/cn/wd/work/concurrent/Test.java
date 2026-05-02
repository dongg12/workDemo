package cn.wd.work.concurrent;

import lombok.Data;

import java.util.Optional;

public class Test {
    public static void main(String[] args) {
        User user = new User();
        user.setName("456");
        System.out.println(Optional.ofNullable(user).map(User::getName).orElse("123"));
    }
}
@Data
class User{
    private String name;
}
