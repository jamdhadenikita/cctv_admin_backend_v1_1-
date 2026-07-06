//package com.cctv.config;
//
//import com.cctv.entity.CameraDetailEntity;
//import com.cctv.entity.CompanyEntity;
//import com.cctv.entity.DepartmentEntity;
//import com.cctv.repository.CompanyRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//
//@Component
//public class DataSeeder implements CommandLineRunner {
//
//    private final CompanyRepository repository;
//
//    public DataSeeder(com.cctv.config.CompanyRepository repository) {
//        this.repository = repository;
//    }
//
//    @Override
//    public void run(String... args) {
//        if (repository.count() > 0) return;
//
//        CompanyEntity shreeBalaji = new CompanyEntity();
//        shreeBalaji.setCompanyName("Shree Balaji Enterprises");
//        shreeBalaji.setContactPerson("Rajesh Sharma");
//        shreeBalaji.setMobileNumber("9876543210");
//        shreeBalaji.setEmail("rajesh@shreebalaji.com");
//        shreeBalaji.setAddress("Shop No. 12, MG Road, Pune");
//        shreeBalaji.setAmcStartDate(LocalDate.of(2026, 1, 1));
//        shreeBalaji.setAmcEndDate(LocalDate.of(2026, 12, 31));
//        shreeBalaji.setAmcAmount(new BigDecimal("24000"));
//        shreeBalaji.setWarrantyStartDate(LocalDate.of(2026, 1, 1));
//        shreeBalaji.setWarrantyEndDate(LocalDate.of(2028, 1, 1));
//        shreeBalaji.setVendorName("Akansha Enterprises");
//        shreeBalaji.setNotes("");
//        shreeBalaji.addDepartment(new DepartmentEntity("Security", "EMP-001"));
//        shreeBalaji.addDepartment(new DepartmentEntity("IT", "EMP-045"));
//        shreeBalaji.addCameraDetail(new CameraDetailEntity("Camera 1", 1));
//        shreeBalaji.addCameraDetail(new CameraDetailEntity("Camera 2", 1));
//
//        CompanyEntity patilTraders = new CompanyEntity();
//        patilTraders.setCompanyName("Patil Traders");
//        patilTraders.setContactPerson("Sunil Patil");
//        patilTraders.setMobileNumber("9823456712");
//        patilTraders.setEmail("sunil@patiltraders.in");
//        patilTraders.setAddress("Plot 45, MIDC, Bhosari");
//        patilTraders.setAmcStartDate(LocalDate.of(2025, 3, 15));
//        patilTraders.setAmcEndDate(LocalDate.of(2026, 3, 15));
//        patilTraders.setAmcAmount(new BigDecimal("36000"));
//        patilTraders.setWarrantyStartDate(LocalDate.of(2025, 6, 20));
//        patilTraders.setWarrantyEndDate(LocalDate.of(2026, 6, 20));
//        patilTraders.setVendorName("Hikvision");
//        patilTraders.setNotes("");
//        patilTraders.addDepartment(new DepartmentEntity("Admin", "EMP-010"));
//        patilTraders.addCameraDetail(new CameraDetailEntity("Cabin", 6));
//        patilTraders.addCameraDetail(new CameraDetailEntity("Reception", 2));
//
//        CompanyEntity greenfield = new CompanyEntity();
//        greenfield.setCompanyName("Greenfield Apartments");
//        greenfield.setContactPerson("Mrs. Anita Deshmukh");
//        greenfield.setMobileNumber("9765432109");
//        greenfield.setEmail("secretary@greenfieldapts.com");
//        greenfield.setAddress("Greenfield Society, Baner");
//        greenfield.setAmcStartDate(LocalDate.of(2026, 2, 1));
//        greenfield.setAmcEndDate(LocalDate.of(2027, 2, 1));
//        greenfield.setAmcAmount(new BigDecimal("48000"));
//        greenfield.setWarrantyStartDate(LocalDate.of(2026, 2, 1));
//        greenfield.setWarrantyEndDate(LocalDate.of(2027, 8, 1));
//        greenfield.setVendorName("Local Vendor");
//        greenfield.setNotes("");
//        greenfield.addCameraDetail(new CameraDetailEntity("Main Gate", 2));
//        greenfield.addCameraDetail(new CameraDetailEntity("Parking", 8));
//
//        repository.saveAll(List.of(shreeBalaji, patilTraders, greenfield));
//    }
//}