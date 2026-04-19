# Phân tích vấn đề trong report.jsp

| # | Vị trí                                   | Loại vấn đề                    | Mô tả chi tiết hậu quả                                                                                                                                                                        |
| - | ---------------------------------------- | ------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1 | `<%! private int requestCounter = 0; %>` | Race Condition / Thread-unsafe | Biến khai báo ở cấp JSP (servlet instance) → dùng chung cho tất cả request. Nhiều user truy cập đồng thời sẽ gây sai lệch dữ liệu (increment không đồng bộ), thậm chí lỗi cạnh tranh dữ liệu. |
| 2 | `<%= sv.getFullName() %>`                | XSS (Cross-Site Scripting)     | In trực tiếp dữ liệu ra HTML mà không escape → nếu tên chứa script (`<script>...</script>`) sẽ bị thực thi trên trình duyệt → nguy cơ bảo mật nghiêm trọng.                                   |
| 3 | `<%= sv.getScore()%>;`                   | Syntax/Output lỗi              | Dư dấu `;` → khi render sẽ hiển thị sai (ví dụ: `92;`). Không gây crash nhưng làm sai giao diện và thể hiện code kém chuẩn.                                                                   |
| 4 | Khối scriptlet `for + if/else`           | Vi phạm MVC (Logic trong View) | Đưa toàn bộ logic xếp loại vào JSP → View không còn “thuần hiển thị”. Khó bảo trì, khó test, frontend/backend bị phụ thuộc lẫn nhau.                                                          |
| 5 | `<%@ page import="..." %>` + scriptlet   | Code smell / Legacy JSP        | Lạm dụng scriptlet Java trong JSP (Java code trong view) → khó đọc, khó debug, không theo best practice hiện đại (nên dùng JSTL/EL hoặc Thymeleaf).                                           |
| 6 | `request.getAttribute(...)`              | Coupling chặt với Servlet API  | JSP phụ thuộc trực tiếp vào request scope → giảm tính abstraction của MVC. Nếu đổi framework/view engine sẽ phải sửa nhiều.                                                                   |
| 7 | Comment `<%-- LỖI: ... --%>`             | Nhầm lẫn loại comment          | JSP comment không render ra HTML, nhưng nếu dùng sai (HTML comment) có thể lộ thông tin nhạy cảm ra client. Đây là điểm dễ gây lỗi nếu dev không phân biệt rõ.                                |

---

## Tóm gọn

Trang JSP này vi phạm nhiều nguyên tắc:

* Không thread-safe
* Không an toàn bảo mật (XSS)
* Trộn logic vào View
* Code khó bảo trì

Cách đúng:

* Đưa logic sang Controller/Service
* Dùng JSTL/EL (`${...}`)
* Escape dữ liệu đầu ra
* Không dùng biến toàn cục trong JSP
