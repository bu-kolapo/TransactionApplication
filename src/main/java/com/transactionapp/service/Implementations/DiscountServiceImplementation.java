package com.transactionapp.service.Implementations;

import com.transactionapp.TransactionType;
import com.transactionapp.dto.CustomerRequest;
import com.transactionapp.model.Customer;
import com.transactionapp.service.DiscountService;
import org.springframework.stereotype.Service;

@Service
public class DiscountServiceImplementation  implements DiscountService {

    public Double calculateDiscount(Customer customer, TransactionType type, double amount, int monthlyTxnCount) {
        if (type == TransactionType.AIRTIME) {
            return 0.0; // No discount on airtime
        }

        double discount = 0.0;


        boolean isBusiness = customer.getCustomerType().equalsIgnoreCase("BUSINESS");
        boolean isRetail = customer.getCustomerType().equalsIgnoreCase("RETAIL");
        boolean isLoyal = customer.getYearsAsCustomer() > 4;

        if(isBusiness  && amount > 150000 && monthlyTxnCount >= 3) {
            discount = 0.27;
        } else if (isRetail && amount > 50000 && monthlyTxnCount >= 3) {
            discount = 0.18;
        }

        if (isLoyal && monthlyTxnCount < 3) {
            discount = Math.max(discount, 0.10);
        }
        return discount;





















    }
}
