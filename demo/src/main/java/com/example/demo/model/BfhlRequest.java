package com.example.demo.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

    public class BfhlRequest {
        String fullName = "john_doe";
        String email = "john@xyz.com";
        String rollNumber = "ABCD123";
        String userIdNo = "17091999";
        String userId = fullName + "_" + userIdNo;
        private List<String> data;

        public String getFull_name() { return fullName; }
        public void setFull_name(String full_name) { this.fullName = full_name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getCollege_roll_number() { return rollNumber; }
        public void setCollege_roll_number(String college_roll_number) { this.rollNumber = college_roll_number; }

        public List<String> getData() { return data; }
        public void setData(List<String> data) { this.data = data;}
    }
