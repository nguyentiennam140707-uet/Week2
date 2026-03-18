Sau khi setMe(p) có bao nhiêu đối tượng Person tồn tại trong bộ nhớ?
- Chỉ có 1 obj Person được tạo trong Heap
- me của obj trỏ lại chính nó

Sau dòng lệnh p = null; đối tượng Person có bị xóa ngay lập tức khỏi bộ nhớ không? Giải thích cơ chế hoạt động của Garbage Collection trong trường hợp này.
- Sau dòng lệnh p = null, obj vẫn tồn tại trong heap nhưng không còn biến nào trỏ tới nó
- Nó sẽ bị xóa nhưng không phải ngay lập tức
-> JVM kiểm tra obj đó không còn gì tham chiếu tới, do đó trở thành đối tượng bị dọn dẹp của GC

Đối tượng Person có thể được truy cập lại không? Giải thích.
- Không thể, do không còn biến nào giữ địa chỉ của obj

Vẽ sơ đồ bộ nhớ (Stack và Heap) tại 2 thời điểm: trước và sau khi p = null.
Trước khi:
STACK                   HEAP
p --------------> 
                                Person
                name = "Nam"      ^
                me ---------------|
                


Sau khi:
STACK                   HEAP
p --------------X 
                                Person
                name = "Nam"      ^
                me ---------------|
