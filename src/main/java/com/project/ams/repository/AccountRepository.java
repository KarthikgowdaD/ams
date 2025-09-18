package com.project.ams.repository;

import com.project.ams.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository  extends JpaRepository<Account,Integer> {
    boolean existsByAccountNo(int accountNo);
}



