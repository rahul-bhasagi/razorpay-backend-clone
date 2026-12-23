package com.razorpay.merchant.service;

import java.util.UUID;

public interface CustomerService {

    UUID findOrCreate(UUID merchatId, String email, String name, String phone);

}
