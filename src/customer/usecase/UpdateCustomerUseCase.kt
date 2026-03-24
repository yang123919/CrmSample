package com.example.crm.customer.usecase

import com.example.crm.customer.model.Customer
import com.example.crm.customer.service.ICustomerService

class UpdateCustomerUseCase(private val ICustomerService: ICustomerService) {
    fun execute(customer: Customer): Customer {
        return ICustomerService.updateCustomer(customer)
    }
}
