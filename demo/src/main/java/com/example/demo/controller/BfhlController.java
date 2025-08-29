package com.example.demo.controller;

import com.example.demo.model.BfhlResponse;
import com.example.demo.model.BfhlRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/")
public class BfhlController {
    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processBfhl(@RequestBody BfhlRequest request) {
        BfhlResponse resp = new BfhlResponse();
        try {
            String userId = request.getFull_name().toLowerCase() + "_" +
                    LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyyyy"));

            List<String> evenNumbers = new ArrayList<>();
            List<String> oddNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialChars = new ArrayList<>();
            int sum = 0;
            StringBuilder letters = new StringBuilder();

            for (String item : request.getData()) {
                if (item.matches("\\d+")) {
                    int num = Integer.parseInt(item);
                    if (num % 2 == 0) evenNumbers.add(item);
                    else oddNumbers.add(item);
                    sum += num;
                } else if (item.matches("[a-zA-Z]")) {
                    alphabets.add(item.toUpperCase());
                    letters.append(item);
                } else {
                    specialChars.add(item);
                }
            }

            String reversed = letters.reverse().toString();
            StringBuilder concatStrBuilder = new StringBuilder();
            for (int i = 0; i < reversed.length(); i++) {
                char c = reversed.charAt(i);
                concatStrBuilder.append(i % 2 == 0 ? Character.toUpperCase(c) : Character.toLowerCase(c));
            }

            resp.setIs_success(true);
            resp.setUser_id(userId);
            resp.setEmail(request.getEmail());
            resp.setRoll_number(request.getCollege_roll_number());
            resp.setEven_numbers(evenNumbers);
            resp.setOdd_numbers(oddNumbers);
            resp.setAlphabets(alphabets);
            resp.setSpecial_characters(specialChars);
            resp.setSum(String.valueOf(sum));
            resp.setConcat_string(concatStrBuilder.toString());

            return new ResponseEntity<>(resp, HttpStatus.OK);
        } catch (Exception e) {
            resp.setIs_success(false);
            return new ResponseEntity<>(resp, HttpStatus.UNPROCESSABLE_ENTITY);
 }}

            }
