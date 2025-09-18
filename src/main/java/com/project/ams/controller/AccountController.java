package com.project.ams.controller;

import com.project.ams.dto.AccountDto;
import com.project.ams.service.AccountService;
import com.project.ams.service.QueueService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("api/accounts")
public class AccountController {

    private AccountService accountService;


    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@Valid @RequestBody AccountDto accountDto){
        if (!(accountDto.getType().equalsIgnoreCase("savings") || accountDto.getType().equalsIgnoreCase("current"))) {
            return ResponseEntity.badRequest().build(); // Invalid account type
        }
        AccountDto createAcct= accountService.createAccount(accountDto);
        return new ResponseEntity<>(createAcct,HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable("id") Integer accountNo){

        AccountDto getAccount= accountService.getAccountById(accountNo);
        return ResponseEntity.ok(getAccount);
    }

    @PostMapping("/deposit/{id}")
    public ResponseEntity<?> depositAmount(@PathVariable("id") Integer accountNo,@RequestParam double amount){
        try {
            String updated = accountService.depositAmount(accountNo, amount);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/withdraw/{id}")
    public ResponseEntity<?> withdrawAmount(@PathVariable("id") Integer accountNo,@RequestParam double amount){
        try {
            String updated = accountService.withDrawAmount(accountNo, amount);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/balance/{id}")
    public ResponseEntity<?> checkBalance(@PathVariable("id") Integer accountNo){

        String balance= accountService.checkBalance(accountNo);
        return new ResponseEntity<>(balance,HttpStatus.OK);
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transferAmount(@RequestParam Integer fromAccountNo,
                                            @RequestParam Integer toAccountNo,
                                            @RequestParam double amount){
        try {
            String updated = accountService.transfer(fromAccountNo,toAccountNo, amount);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<?> getHistory(@PathVariable Integer accountNumber) {
        return ResponseEntity.ok(accountService.getTransactionHistory(accountNumber));
    }

    @DeleteMapping("/delete/{accountNumber}")
    public ResponseEntity<?> deleteAccount(@PathVariable Integer accountNumber){
        return ResponseEntity.ok(accountService.deleteAccount(accountNumber));
    }

    @GetMapping
    public ResponseEntity<?> getAllAccounts(){
        return ResponseEntity.ok(accountService.listAllAccounts());
    }

    @GetMapping("/sort")
    public  ResponseEntity<?> sort(@RequestParam(defaultValue = "balance") String by,
                              @RequestParam(defaultValue = "asc") String order) {
        return ResponseEntity.ok(accountService.listSorted(by, order));
    }

    @PostMapping("/apply-interest")
    public ResponseEntity<?> applyInterest() {
        return ResponseEntity.ok(accountService.applyInterestToSavings());
    }


}
