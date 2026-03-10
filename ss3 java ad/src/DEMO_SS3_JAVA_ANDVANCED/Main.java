package DEMO_SS3_JAVA_ANDVANCED;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<String> nameOfStudent = new ArrayList<>();
        nameOfStudent.add("Đăng Tô Ngọc Dũng");
        nameOfStudent.add("Nguyễn Thanh Tùng");
        nameOfStudent.add("Trần Thị Khánh Huyền");
        nameOfStudent.add("Đặng Văn Thắng");

        Predicate<String> getName = (String name) -> name.startsWith("Nguyễn");

//        Function<String, String> convertName = (String name) -> name + " trai tài gái sắc";
//        nameOfStudent.stream()
//                .filter(getName)
//                .map((String name) -> {
//                    String[] split = name.split(" ");
//                    return fullName[fullName.length - 1];
//                })
//                .forEach(System.out::println);

    }
}
