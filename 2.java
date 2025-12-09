import java.util.Scanner;

public class QuanLyDiemHocVien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double diem, tongDiem = 0, diemCaoNhat = -1, diemThapNhat = 11;
        int soHocVien = 0;
        
        while (true) {
            System.out.print("=== MENU ===\n1. Nhập điểm học viên\n2. Hiển thị thống kê\n3. Thoát\nLựa chọn của bạn: ");
            int luaChon = scanner.nextInt();
            
            if (luaChon == 1) {
                System.out.println("--- Nhập điểm học viên (nhập -1 để dừng) ---");
                while (true) {
                    System.out.print("Nhập điểm: ");
                    diem = scanner.nextDouble();
                    
                    if (diem == -1) {
                        break;
                    }
                    
                    if (diem < 0 || diem > 10) {
                        System.out.println("Điểm không hợp lệ. Nhập lại.");
                        continue;
                    }
                    
                    soHocVien++;
                    tongDiem += diem;
                    
                    if (diem > diemCaoNhat) {
                        diemCaoNhat = diem;
                    }
                    if (diem < diemThapNhat) {
                        diemThapNhat = diem;
                    }
                    
                    String hocLuc = "";
                    if (diem >= 9) {
                        hocLuc = "Xuất sắc";
                    } else if (diem >= 8) {
                        hocLuc = "Giỏi";
                    } else if (diem >= 7) {
                        hocLuc = "Khá";
                    } else if (diem >= 5) {
                        hocLuc = "Trung bình";
                    } else {
                        hocLuc = "Yếu";
                    }
                    System.out.println("Học lực: " + hocLuc);
                }
            } else if (luaChon == 2) {
                if (soHocVien == 0) {
                    System.out.println("Chưa có dữ liệu");
                } else {
                    double diemTrungBinh = tongDiem / soHocVien;
                    System.out.println("--- KẾT QUẢ ---");
                    System.out.println("Số học viên đã nhập: " + soHocVien);
                    System.out.printf("Điểm trung bình: %.2f\n", diemTrungBinh);
                    System.out.printf("Điểm cao nhất: %.2f\n", diemCaoNhat);
                    System.out.printf("Điểm thấp nhất: %.2f\n", diemThapNhat);
                }
            } else if (luaChon == 3) {
                System.out.println("Kết thúc chương trình.");
                System.exit(0);
            }
        }
    }
}
