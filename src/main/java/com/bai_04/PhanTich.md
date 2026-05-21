Phân tích xử lý ngoại lệ

| Tiêu chí                  | @RestControllerAdvice       | @AfterThrowing 
| Phạm vi hoạt động         | Tầng Controller/Web         | Tầng Service/AOP 
| Mục đích chính            | Trả HTTP Response lỗi       | Theo dõi và ghi log lỗi 
| Can thiệp JSON Response   | Có                          | Không 
| Tùy chỉnh status code     | Có                          | Không 
| Ghi log ngầm              | Không tối ưu                | Rất phù hợp  
| Tách biệt nghiệp vụ       | Tốt                         | Tốt 
| Ẩn StackTrace khỏi client | Có                          | Không trực tiếp 

Kết luận
- @RestControllerAdvice dùng để xử lý HTTP Response trả về cho Frontend.
- @AfterThrowing dùng để Audit log hoặc ghi log nội bộ bí mật.
- Kết hợp cả hai sẽ giúp:
    - Client nhận JSON lỗi chuẩn
    - Hệ thống vẫn lưu log chi tiết để debug
    - Không làm rối tầng Service bằng try-catch