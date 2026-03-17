package ss12_2;

import java.util.Scanner;

import static ss12_2.business.AppointmentBusiness.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ LỊCH HẸN********************");
            System.out.println("1.Thêm lịch hẹn");
            System.out.println("2.Hiển thị danh sách lịch hẹn");
            System.out.println("3.Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4.Cập nhật lịch hẹn theo mã lịch hẹn");
            System.out.println("5.Xóa lịch hẹn theo mã lịch hẹn");
            System.out.println("6.Thống kê");
            System.out.println("7. Thoát");
            System.out.println("Lựa chọn của bạn");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    addAppoitment(sc);
                    break;
                case 2:
                    displayAppoitmemnt();
                    break;
                case 3:
                    searchAppoitmentByName(sc);
                    break;
                case 4:
                    updateAppointment(sc);
                    break;
                case 5:
                    deleteAppointment(sc);
                    break;
                case 6:
                    statistics();
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.out.println("Vui lòng chọn từ 1-7");
            }

        } while (true);
    }
}
