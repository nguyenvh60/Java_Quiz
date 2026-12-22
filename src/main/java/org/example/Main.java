package org.example;

import org.example.model.Question;

import java.util.List;

public class Main {
    List<Question> questions = List.of(
            new Question(
                    "Kiểu dữ liệu nào dùng để lưu số nguyên trong Java?",
                    List.of("String", "int", "boolean", "char"),
                    1,
                    "int là kiểu dữ liệu nguyên thủy dùng để lưu số nguyên.",
                    "Biến và kiểu dữ liệu"
            ),
            new Question(
                    "Kết quả của biểu thức 5 > 3 là gì?",
                    List.of("5", "3", "true", "false"),
                    2,
                    "5 lớn hơn 3 nên biểu thức trả về true.",
                    "Toán tử"
            ),
            new Question(
                    "Từ khóa nào dùng để tạo đối tượng từ một lớp?",
                    List.of("class", "new", "void", "static"),
                    1,
                    "Từ khóa new được dùng để tạo đối tượng trong Java.",
                    "OOP"
            )
    );


}