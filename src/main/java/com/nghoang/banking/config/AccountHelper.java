package com.nghoang.banking.config;

import com.nghoang.banking.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AccountHelper {
    public String buildAccountName(User user) {
        String name = user.getFirstName() + " " + user.getLastName();
        String other = user.getOtherName();
//        return name + " " + Objects.toString(other, " ").trim(); //thừa dấu cách nếu other name là null
        return (other == null || other.isBlank()) ? name : name + " " + other
                .trim();
    }
}
