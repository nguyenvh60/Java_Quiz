# Java Quiz

Ứng dụng trắc nghiệm Java chạy trên dòng lệnh (console), dành cho người mới học lập trình.

## Tính năng

- **Làm bài trắc nghiệm:** đề mẫu gồm 3 câu thuộc các chủ đề Biến và kiểu dữ liệu, Toán tử, OOP.
- **Kiểm tra dữ liệu nhập:** nếu nhập chữ hoặc số ngoài phạm vi, chương trình yêu cầu nhập lại.
- **Phản hồi ngay:** báo đúng/sai, hiện đáp án đúng khi trả lời sai và giải thích sau mỗi câu.
- **Tổng kết:** số câu đúng, số câu sai và tỉ lệ chính xác.
- **Kiểm tra dữ liệu đề thi:** từ chối câu hỏi hoặc đề thi không hợp lệ.

## Công nghệ

- Java 17
- Maven
- JUnit 5

## Cấu trúc dự án

```
src/
├── main/java/org/example/
│   ├── Main.java                  # Khởi tạo đề thi và chạy ứng dụng
│   ├── model/
│   │   ├── Question.java          # Một câu hỏi
│   │   ├── Quiz.java              # Một đề thi
│   │   └── QuizResult.java        # Kết quả bài làm
│   ├── service/
│   │   └── QuizServicee.java      # Chấm điểm
│   └── ui/
│       └── ConsoleUI.java         # Giao tiếp với người dùng
└── test/java/
    └── QuizServiceTest.java       # Unit test cho phần chấm điểm
```

## Cách chạy

Yêu cầu: JDK 17 trở lên và Maven (hoặc IntelliJ IDEA).

```bash
git clone https://github.com/nguyenvh60/Java_Quiz.git
cd Java_Quiz
mvn compile
java -cp target/classes org.example.Main
```

Với IntelliJ IDEA: mở thư mục dự án rồi chạy lớp `org.example.Main`.

## Ví dụ

```
Cau 1/3 - [Bien va kieu du lieu]
Kieu du lieu nao dung de luu so nguyen?
1. String
2. int
3. boolean
4. char
Nhap lua chon cua ban: 2
Chinh xac!
Giai thich: int la kieu du lieu nguyen thuy dung de luu so nguyen.
```

## Kiểm thử

```bash
mvn test
```

Các trường hợp đã có test:

- Trả lời đúng tất cả.
- Trả lời đúng một phần.
- Số câu trả lời không khớp số câu hỏi.

## Thêm câu hỏi

Thêm một `Question` vào danh sách trong `Main.java`. Chỉ số đáp án đúng **bắt đầu từ 0**.

```java
new Question(
        "Vong lap nao luon chay it nhat mot lan?",
        List.of("for", "while", "do-while"),
        2,
        "do-while kiem tra dieu kien sau khi chay than vong lap.",
        "Vong lap"
)
```

## Hạn chế hiện tại

- Câu hỏi được viết cố định trong mã nguồn.
- Kết quả không được lưu sau khi thoát.
- Chương trình báo lỗi và dừng nếu luồng nhập bị đóng (Ctrl+D hoặc Ctrl+Z).

## Hướng phát triển

- Đọc câu hỏi từ file hoặc cơ sở dữ liệu.
- Xáo trộn câu hỏi và đáp án.
- Thêm cấp độ khó và chọn chủ đề.
- Lưu lịch sử làm bài và điểm cao nhất.
- Giao diện đồ họa (GUI).
