package com.project.ams;

import com.project.ams.service.AccountService;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling // or put at main application class
public class InterestScheduler {

    private final AccountService accountService;

    public InterestScheduler(AccountService accountService) {
        this.accountService = accountService;
    }

    // Run daily at midnight (example cron) — change as needed
    @Scheduled(cron = "0 0 0 * * ?")
    public void dailyInterest() {
        accountService.applyInterestToSavings();
    }
}
