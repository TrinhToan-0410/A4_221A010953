# Báo cáo lab A4 – Máy tính và BMI

Trịnh Thanh Toàn – MSSV 221A010953 – Lớp INT421104.

## Thực hiện

Ánh xạ view sau setContentView; nút cộng/trừ dùng lambda, nhân/chia dùng listener chung phân biệt bằng if/else với id, nút Xóa dùng lớp ẩn danh. Đọc chuỗi trim, kiểm tra rỗng, bắt NumberFormatException, kiểm tra miền giá trị và chặn chia cho 0. Dùng Locale khi định dạng kết quả. BMI quy đổi chiều cao lớn hơn 3 từ cm sang mét theo hướng dẫn.

NC2: ArrayList lưu năm phép tính thành công mới nhất; lưu/khôi phục qua onSaveInstanceState. Xóa trắng xóa hai ô máy tính, lỗi nhập và dòng kết quả; giữ lịch sử. NC3: phân loại BMI có màu xanh dương, xanh lá, vàng sẫm, đỏ tương ứng thiếu cân, bình thường, thừa cân, béo phì.

## Bảng kiểm thử

Đây là kết quả mong đợi; chưa chạy thực tế, không đánh dấu Đạt thay cho kiểm thử.

| STT | Dữ liệu và thao tác | Mong đợi | Thực tế |
|---|---|---|---|
| 1 | 12 / 3 | 4,00 hoặc 4.00 tùy Locale | Chưa chạy |
| 2 | 12 / 0 | Lỗi tại B, Toast, không crash | Chưa chạy |
| 3 | A trống, bấm cộng | Lỗi tại A, chuyển focus về A | Chưa chạy |
| 4 | Dán abc vào A rồi nhân | Toast sai định dạng, không crash | Chưa chạy |
| 5 | -5.5 - 2 | -7,50 hoặc -7.50 | Chưa chạy |
| 6 | Dán 1.5.5 vào A | Toast sai định dạng | Chưa chạy |
| 7 | BMI: 60 kg, 1.70 m | 20,8; bình thường, xanh lá | Chưa chạy |
| 8 | BMI: 60 kg, 170 cm | Kết quả như trường hợp 7 | Chưa chạy |
| 9 | Chiều cao 0 | Báo lỗi, không hiện Infinity | Chưa chạy |
| 10 | Dán 1e309 vào A | Từ chối số không hữu hạn | Chưa chạy |

Kiểm tra thêm khi chạy: thực hiện sáu phép tính chỉ giữ năm dòng; xoay màn hình giữ lịch sử; BMI ở các ngưỡng 18,5 / 23 / 25 đổi phân loại đúng. Chụp tối thiểu ba ảnh trường hợp lỗi, không để con trỏ chuột trong ảnh. Video tối đa hai phút sẽ bổ sung sau.

## Câu hỏi ôn tập

1. Ba bước: ánh xạ view, gán listener, xử lý trong callback. findViewById phải sau setContentView vì khi đó cây view của Activity mới được tạo.
2. inputType hỗ trợ bàn phím và nhập liệu; dữ liệu dán, chuỗi sai định dạng hoặc giá trị ngoài miền vẫn phải kiểm tra trong mã.
3. Kiểm tra lần lượt rỗng → định dạng → miền giá trị → nghiệp vụ. Ví dụ A trống, A là abc, cân nặng âm, mẫu số bằng 0.
4. setError gắn lỗi với ô nhập cụ thể; Toast thông báo ngắn cho người dùng. Có thể kết hợp cho lỗi chia cho 0 để vừa thấy thông báo vừa xác định ô cần sửa.
5. Locale xác định quy tắc định dạng số, tránh phụ thuộc ngầm và làm rõ dấu thập phân theo thiết lập ngôn ngữ.

Kiểm tra tĩnh: 12 XML hợp lệ, các id Java cần dùng đều có trong layout. Chưa có APK chạy thử, ảnh thật, Word/PDF hoặc video.
