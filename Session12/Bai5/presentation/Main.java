package Session12.Bai5.presentation;

import Session12.Bai5.business.PatientService;
import Session12.Bai5.model.Patient;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientService patientService = new PatientService();

        while (true) {
            System.out.println(" MENU ");
            System.out.println("1. Danh sách bệnh nhân");
            System.out.println("2. Tiếp nhận bệnh nhân mới");
            System.out.println("3. Cập nhật bệnh án");
            System.out.println("4. Xuất viện & Tính phí");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1:
                        List<Patient> list = patientService.getAllPatients();
                        for (Patient p : list) {
                            System.out.println(
                                    "Mã BN: " + p.getId()
                                            + " | Tên: " + p.getName()
                                            + " | Tuổi: " + p.getAge()
                                            + " | Khoa: " + p.getDepartment()
                            );
                        }
                        break;

                    case 2:
                        Patient patient = new Patient();

                        System.out.print("Nhập tên: ");
                        patient.setName(sc.nextLine());

                        System.out.print("Nhập tuổi: ");
                        patient.setAge(Integer.parseInt(sc.nextLine()));

                        System.out.print("Nhập khoa điều trị: ");
                        patient.setDepartment(sc.nextLine());

                        System.out.print("Nhập bệnh lý: ");
                        patient.setDisease(sc.nextLine());

                        patientService.addPatient(patient);
                        System.out.println("Thêm bệnh nhân thành công.");
                        break;

                    case 3:
                        System.out.print("Nhập ID bệnh nhân: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập bệnh lý mới: ");
                        String disease = sc.nextLine();

                        patientService.updateDisease(id, disease);
                        System.out.println("Cập nhật bệnh án thành công.");
                        break;

                    case 4:
                        System.out.print("Nhập số ngày nằm viện: ");
                        int days = Integer.parseInt(sc.nextLine());

                        double fee = patientService.calculateDischargeFee(days);
                        System.out.println("Tổng viện phí: " + fee);
                        break;

                    case 5:
                        System.out.println("Thoát chương trình.");
                        return;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (Exception e) {
                System.out.println("Có lỗi xảy ra: " + e.getMessage());
            }
        }
    }
}