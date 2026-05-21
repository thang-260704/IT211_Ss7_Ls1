# Phân tích bài toán

## Vấn đề hiện tại

TransactionService đang tự thực hiện việc đo thời gian bằng cách sử dụng:

- System.currentTimeMillis()
- Biến startTime
- Biến endTime

Logic này được lặp lại ở nhiều phương thức khác nhau.

## Nguyên tắc thiết kế bị vi phạm

### Single Responsibility Principle (SRP)

Một lớp chỉ nên có một trách nhiệm duy nhất.

TransactionService có hai trách nhiệm:

1. Xử lý nghiệp vụ thanh toán.
2. Ghi log hiệu năng.

Điều này vi phạm SRP.

### Code Tangling

Logic nghiệp vụ và logic ghi log bị trộn lẫn trong cùng phương thức.

Code trở nên khó đọc và khó bảo trì.

### Code Duplication

Mỗi phương thức đều phải sao chép:

- startTime
- endTime
- công thức tính thời gian

gây lặp mã.

## Giải pháp

Sử dụng Spring AOP với @Around Advice.

Aspect sẽ tự động:

- đo thời gian thực thi
- lấy tên phương thức
- in log hiệu năng

TransactionService chỉ còn chứa logic nghiệp vụ.