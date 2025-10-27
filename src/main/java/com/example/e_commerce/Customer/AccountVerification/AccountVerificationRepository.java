package com.example.e_commerce.Customer.AccountVerification;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountVerificationRepository extends JpaRepository<AccountVerification, String> {
    AccountVerification findByToken(String token);
}
