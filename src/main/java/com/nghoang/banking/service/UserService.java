package com.nghoang.banking.service;

import com.nghoang.banking.dto.AccountInfo;
import com.nghoang.banking.dto.ApiResponse;
import com.nghoang.banking.dto.request.*;
import com.nghoang.banking.dto.response.BankResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface UserService {
    BankResponse createAccount(UserRequest request);
    BankResponse updateAccount(UserUpdateRequest request);
    ApiResponse<List<AccountInfo>> getAllUsers();

    BankResponse balanceEnquiry();
    BankResponse nameEnquiry(EnquiryRequest request);

//    ApiResponse<AccountInfo> nameEnquiryTest(EnquiryRequest request);

    BankResponse credit(CreditRequest request);
    BankResponse debit(DebitRequest request);
    BankResponse transfer(TransferRequest request);

    ApiResponse<Page<AccountInfo>> findAll(Pageable pageable);

//    Page<ApiResponse<AccountInfo>> findByEmail(String email, Pageable pageable);


}
