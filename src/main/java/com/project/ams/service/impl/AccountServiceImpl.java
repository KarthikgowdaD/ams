package com.project.ams.service.impl;

import com.project.ams.dto.AccountDto;
import com.project.ams.entity.Account;
import com.project.ams.exception.ResourceNotFoundException;
import com.project.ams.mapper.AccountMapper;
import com.project.ams.repository.AccountRepository;
import com.project.ams.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;


   private static int accountCounter = 10000; // Starting point

    // Generate next unique account number
    private int generateAccountNumber() {
        return ++accountCounter; // always unique since we increment
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto){
        int accountNumber = generateAccountNumber();

        // double-check uniqueness (not really needed with counter, but safe)
        while (accountRepository.existsByAccountNo(accountNumber)) {
            accountNumber = generateAccountNumber();
        }

        accountDto.setAccountNo(accountNumber);

        Account account= AccountMapper.maptoAccount(accountDto);
        if(account.getType().equalsIgnoreCase("savings")){
            account.setRateOrLimit(3.0);
        } else if(account.getType().equalsIgnoreCase("current")) {
            account.setRateOrLimit(250000);        }
        account.setMessage(account.getType()+" Account created successfully!");
        Account savedAccount= accountRepository.save(account);
        return AccountMapper.maptoAccountDto(savedAccount);
    }

//    private double currentAccount(Account account) {
//    }

    private double savingsAccount(Account account) {
        double intrestRate=account.getBalance()*(account.getRateOrLimit()/100);
        double balance=account.getBalance()+intrestRate;
        return balance;
    }

    @Override
    public AccountDto getAccountById(Integer accountNo) {
        Account account=validateAccount(accountNo);

       return AccountMapper.maptoAccountDto(account);
    }

    @Override
    public String depositAmount(Integer accountNo, Double amount) {
        Account account=validateAccount(accountNo);
        try {
            account.deposit(amount);
            account.addTransaction("Deposit:+" + amount);
            accountRepository.save(account);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Deposited " + amount + " successfully!";
    }

    @Override
    public String withDrawAmount(Integer accountNo, Double amount) {
        Account account=validateAccount(accountNo);
        if(account.getBalance()<amount){
            throw new IllegalArgumentException("Insufficient balance");
        }
        account.deposit(amount);
        account.addTransaction("Withdraw:-"+amount);
       accountRepository.save(account);
        return "Withdraw " + amount + " successfully!";
    }

    @Override
    public String checkBalance(Integer accountNo) {
        Account account=validateAccount(accountNo);
        double balance=account.getBalance();
        return "Available Balance in "+accountNo+":"+balance;
    }

    @Override
    public String transfer(Integer fromAcctNo, Integer toAcctNo, Double amount) {
        Account fromAccount=validateAccount(fromAcctNo);
        Account toAccount=validateAccount(toAcctNo);
        if(amount<=0)throw new IllegalArgumentException("Invalid amount entered");
        if(fromAccount.getBalance()<amount)throw new IllegalArgumentException("Insufficient balance");
        fromAccount.setBalance(fromAccount.getBalance()-amount);
        toAccount.setBalance(toAccount.getBalance()+amount);

        fromAccount.addTransaction(amount+" transferred from "+fromAcctNo+" to "+toAcctNo);
        toAccount.addTransaction(amount+" received from "+fromAcctNo+" to "+toAcctNo);
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        return "Transaction completed successfully!";
    }

    @Override
    public List<String> getTransactionHistory(Integer accountNo) {
        Account account=validateAccount(accountNo);
        return account.getTransactionHistory();
    }

    @Override
    public String deleteAccount(Integer accountNo) {
        validateAccount(accountNo);
        accountRepository.deleteById(accountNo);
        return accountNo+" deleted successfully!";
    }

    @Override
    public List<AccountDto> listAllAccounts() {
        List<Account> accounts=accountRepository.findAll();
        return accounts.stream().map(account -> AccountMapper.maptoAccountDto(account))
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> listSorted(String by, String order) {
        Comparator<Account> comp;
        if ("name".equalsIgnoreCase(by)) {
            comp = Comparator.comparing(Account::getCustName, Comparator.nullsLast(String::compareToIgnoreCase));
        } else { // default "balance"
            comp = Comparator.comparingDouble(Account::getBalance);
        }
        if ("desc".equalsIgnoreCase(order)) comp = comp.reversed();
        return accountRepository.findAll().stream().sorted(comp).collect(Collectors.toList());
    }

    @Override
    public List<Account> applyInterestToSavings() {
        List<Account> all = accountRepository.findAll();
        List<Account> updated = new ArrayList<>();
        for (Account a : all) {
            if (a.getType().equalsIgnoreCase("savings") &&  a.getRateOrLimit() > 0) {
                double interest = a.getBalance() * (a.getRateOrLimit()/100);
                a.setBalance(a.getBalance() + interest);
                a.addTransaction("Interest applied: " + interest);
                updated.add(accountRepository.save(a));
            }
        }
        return updated;
    }


    public Account validateAccount(Integer accountNo){
        Account account=accountRepository.findById(accountNo)
                .orElseThrow(()->new IllegalArgumentException("Account is not exists with given AccountNumber:"+accountNo));

        return account;
    }


}
