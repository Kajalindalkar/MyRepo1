package com.example.accountmanagementsystem.controller;

import com.example.accountmanagementsystem.dto.AccountDto;
import com.example.accountmanagementsystem.entity.Account;
import com.example.accountmanagementsystem.payload.ApiResponse;
import com.example.accountmanagementsystem.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor

public class MyController {


    private final AccountService accountService;

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<Account>> saveAccountData(@RequestBody AccountDto accountDto) {

        ApiResponse<Account> apiResponse = accountService.saveAccountData(accountDto);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/getData")
    public ResponseEntity<ApiResponse<List<Account>>> getAllAccountDate() {
        ApiResponse<List<Account>> allAccountData = accountService.getAllAccountData();
        return ResponseEntity.ok(allAccountData);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Account>> updateAccountData(
            @PathVariable Long id,
            @RequestBody AccountDto accountDto) {
        ApiResponse<Account> response=
                accountService.updateAccountData(id, accountDto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> deleteData(@PathVariable  long id)
    {
    ApiResponse<String> response=
            accountService.deleteData(id);

    return ResponseEntity.ok(response);

}







}
