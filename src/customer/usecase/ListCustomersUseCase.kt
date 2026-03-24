package com.example.crm.customer.usecase

import com.example.crm.customer.model.Customer
import com.example.crm.customer.service.ICustomerService

class ListCustomersUseCase(private val ICustomerService: ICustomerService) {
    fun execute(): List<Customer> {
        return ICustomerService.findAllActive()
    }
}
