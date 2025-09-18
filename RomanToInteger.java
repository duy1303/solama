import java.util.Scanner;
import java.util.HashMap;



public class RomanToInteger {
    
    // Hàm chuyển chữ số La Mã sang số nguyên
    public static int romanToInt(String s) {
        // Tạo HashMap để lưu giá trị các ký tự
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int total = 0;    // Kết quả cuối cùng
        int prev = 0;     // Giá trị ký tự trước đó

        // Duyệt từ phải qua trái
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);      // Lấy ký tự hiện tại
            int value = map.get(c);    // Lấy giá trị của ký tự đó

            // Nếu nhỏ hơn ký tự trước thì trừ, ngược lại thì cộng
            if (value < prev) {
                total -= value;
            } else {
                total += value;
            }

            prev = value; // Cập nhật ký tự trước
        }

        return total;
    }

    // Hàm main để nhập từ bàn phím
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số La Mã: ");
        String roman = scanner.nextLine().toUpperCase(); // Đổi thành chữ hoa

        int result = romanToInt(roman);

        System.out.println("Số nguyên tương ứng: " + result);
    }
}
