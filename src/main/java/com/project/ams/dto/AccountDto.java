package com.project.ams.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {

    @NotNull(message = "Account Number cannot be Null")
    private int accountNo;
    @NotNull(message = "Customer Name cannot be Null")
    @NotBlank(message = "Customer Name cannot be Blank")
    private String custName;
    @Min(value = 0,message = "Balance cannot be negative")
    private double balance;
    @NotNull(message = "Type cannot be Null")
    private String type;
    private String message;
    private double rateOrLimit;


}
