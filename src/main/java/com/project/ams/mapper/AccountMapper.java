package com.project.ams.mapper;

import com.project.ams.dto.AccountDto;
import com.project.ams.entity.Account;

public class AccountMapper {

    public static AccountDto maptoAccountDto(Account account){
        return new AccountDto(
                account.getAccountNo(),
                account.getCustName(),
                account.getBalance(),
                account.getType(),
                account.getMessage(),
                account.getRateOrLimit()

        );
    }

    public static Account maptoAccount(AccountDto accountDto){
        return new Account(
                accountDto.getAccountNo(),
                accountDto.getCustName(),
                accountDto.getBalance(),
                accountDto.getType(),
                accountDto.getRateOrLimit()
        );
    }
}
