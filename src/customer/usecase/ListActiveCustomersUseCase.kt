package com.example.crm.customer.usecase

import com.example.crm.customer.model.Customer
import com.example.crm.customer.service.ICustomerService

class ListActiveCustomersUseCase(private val ICustomerService: ICustomerService) {
    fun execute(): List<Customer> {
        return ICustomerService.listCustomers()
    }
}
