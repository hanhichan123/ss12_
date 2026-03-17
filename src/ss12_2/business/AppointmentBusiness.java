package ss12_2.business;

import ss12_2.entity.Appointment;

import java.util.*;
import java.util.stream.Collectors;


public class AppointmentBusiness {
    private static final List<Appointment> appointmentList = new ArrayList<>();

    // Thêm lịch hẹn mới
    public static void addAppoitment(Scanner sc) {
        Appointment appointment = new Appointment();
        appointment.inputData(sc);
        appointmentList.add(appointment);
    }
    // Hiển thị danh sách lịch hẹn khám (sắp xếp theo ngày hẹn tăng dần) sử dụng Comparator.comparing()

    public static void displayAppoitmemnt() {
        appointmentList.stream().sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    //Tìm kiếm theo tên bệnh nhân
    /*
        Sử dụng stream().filter()
        Trả về danh sách kết quả hoặc thông báo không tìm thấy
     */
    public static void searchAppoitmentByName(Scanner sc) {
        System.out.println("Nhập vào tên cần tìm : ");
        String name = sc.nextLine().toLowerCase();
        List<Appointment> result = appointmentList.stream()
                .filter(a -> a.getPatientName().toLowerCase().contains(name))
                .collect(Collectors.toList());

        if (name.isEmpty()) {
            System.err.println("Không tìm thấy tên !");
        } else {
            result.forEach(System.out::println);
        }
    }
    //Cập nhật lịch hẹn theo mã lịch hẹn
    /*
    Cho phép cập nhật các thông tin: tên bệnh nhân, số điện thoại, ngày hẹn, bác sĩ
    Sử dụng Optinal và ifPresentOrElse() để xử lý an toàn
     */
    public static void updateAppointment(Scanner sc) {
        System.out.println("Nhập mã lịch hẹn cần cập nhật : ");
        String appointmentId =  sc.nextLine();

        Optional<Appointment> opt = appointmentList.stream()
                .filter(a-> a.getAppointmentId().equals(appointmentId)).findFirst();
        opt.ifPresentOrElse(appointment -> {
            System.out.println("Tên mới : ");
            appointment.setPatientName(sc.nextLine());
            System.out.println("Số điện thoại mới : ");
            appointment.setPhoneNumber(sc.nextLine());
            System.out.println("Ngày hẹn mới : (dd/MM/yyyy)");
            appointment.setAppointmentDate(java.time.LocalDate.parse(sc.nextLine()));
            System.out.println("Tên bác sĩ mới : ");
            appointment.setDoctor(sc.nextLine());

        },() -> System.err.println("Không tìm thấy lịch hẹn !!!"));

    }

    /*
    Xóa lịch hẹn theo mã lịch hẹn
    Xác nhận trước khi xóa (Nhập Y/N)
     */
    public static void deleteAppointment(Scanner sc) {
        System.out.println("Nhập mã lịch hẹn muốn xóa : ");
        String appointmentId = sc.nextLine();
        Optional<Appointment> opt = appointmentList.stream()
                .filter(a-> a.getAppointmentId().equals(appointmentId)).findFirst();
        opt.ifPresentOrElse(appointment -> {
            System.out.println("Xác nhận xóa (Y ỏ N");
            String confirm =  sc.nextLine();
            if (confirm.equals(appointment.getAppointmentId())) {
                appointmentList.remove(appointment);
                System.out.println("Xóa thành công !");
            }
        }, () -> System.out.println("Không tìm thấy mã cần xóa !"));
    }

    /*
    * Thống kê
        Tổng số lịch hẹn
        Số lịch hẹn theo từng bác sĩ
    */

    public static void statistics () {
        System.out.println("Tổng số lịch hẹn : " + appointmentList.size());

        Map<String, Long> map = appointmentList.stream().collect(Collectors.groupingBy(Appointment::getDoctor, Collectors.counting()));
        map.forEach((doctor, count) -> System.out.println("Bác sĩ : " + doctor + " - " + count));
    }

}
