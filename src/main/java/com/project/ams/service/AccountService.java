package com.project.ams.service;

import com.project.ams.dto.AccountDto;
import com.project.ams.entity.Account;

import java.util.List;
import java.util.Map;

public interface AccountService {


    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Integer accountNo);

    String depositAmount(Integer accountNo,Double amount);

    String withDrawAmount(Integer accountNo,Double amount);

    String checkBalance(Integer accountNo);

    String transfer(Integer fromAcctNo,Integer toAcctNo,Double amount);

    List<String> getTransactionHistory(Integer accountNo);

    String deleteAccount(Integer accountNo);

    List<AccountDto> listAllAccounts();

    List<Account> listSorted(String by, String order);

    List<Account> applyInterestToSavings();
}
