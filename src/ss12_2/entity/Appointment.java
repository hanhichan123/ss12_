package ss12_2.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;

public class Appointment {
    private String appointmentId;
    private String patientName;
    private String phoneNumber;
    private LocalDate appointmentDate;
    private String doctor;
    private static Set<String> appointmentIds = new HashSet<>();
    private static int count = 1;

    public Appointment() {
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public static Set<String> getAppointmentIds() {
        return appointmentIds;
    }

    public static void setAppointmentIds(Set<String> appointmentIds) {
        Appointment.appointmentIds = appointmentIds;
    }


    public void inputData(Scanner sc) {

        //Mã lịch hẹn (appointmentId): Chuỗi gồm 6 ký tự không trùng lặp
        while (true) {
            System.out.println("Nhập vào mã lịch hẹn : ");
            String id =  sc.nextLine();
            if (id.length() != 6) {
                System.err.println("Mã lịch hẹn phải có 6 ký tự !");
            } else if (appointmentIds.contains(id)){
                System.err.println("Mã lịch hẹn đã tồn tại !!!");
            } else {
                this.appointmentId = id;
                appointmentIds.add(id);
                break;
            }
        }

        //Tên bệnh nhân (patientName): là một chuỗi có từ 10-50 ký tự
        while (true) {
            System.out.println("Nhập vào tên bệnh nhân : ");
            String patientName = sc.nextLine();
            if (patientName.length() <= 10 || patientName.length() >= 50) {
                System.err.println("Tên bệnh nhân phải từ 10 - 50 ký tự !");
            } else {
                this.patientName = patientName;
                break;
            }
        }

        // Số điện thoại liên hệ (phoneNumber): là một chuỗi có định dạng số điện thoại di động tại Việt Nam
        while (true) {

            System.out.println("Nhập vào số điện thoại : ");
            String phoneNumber = sc.nextLine();
            String regex = "^(03|05|07|08|09)[0-9]{8}$";
            if (!phoneNumber.matches(regex)) {
                System.err.println("Số điện thoại không hợp lệ !!!");
            } else {
                System.out.println("Số điện thoại hợp lệ !");
                this.phoneNumber = phoneNumber;
                break;
            }
        }

        //Ngày hẹn khám (appointmentDate): có kiểu dữ liệu LocalDate có định dạng dd/MM/yyyy
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            try {
                System.out.println("Nhập vào ngày tháng (dd/MM/yyyy)");
                String date = sc.nextLine();
                this.appointmentDate = LocalDate.parse(date, dtf);
                break;
            } catch (Exception e) {
                System.err.println("Sai định dạng !!!");
            }
        }

        // Bác sĩ phụ trách (doctor): là một chuỗi có tối đa 200 ký tự
        while (true) {
            System.out.println("Nhập vào tên bác sĩ : ");
            String doctor = sc.nextLine();
            if (doctor.length() > 200 ) {
                System.out.println("Vui lòng nhập vào chuỗi dưới 200 ký tự !");
            } else {
                System.out.println("Nhập vào thên bác sĩ thành công ! ");
                this.doctor = doctor;
                break;
            }
        }
    }

    @Override
    public String toString() {
        return
                "Mã lịch hẹn :'" + appointmentId + '\'' +
                ", Tên bệnh nhân : '" + patientName + '\'' +
                ", Số điện thoại : '" + phoneNumber + '\'' +
                ", Ngày hẹn : " + appointmentDate +
                ", Tên bác sĩ : " + doctor + '\'' ;
    }
}
