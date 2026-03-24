package com.example.crm.customer.usecase

import com.example.crm.customer.model.Customer
import com.example.crm.customer.service.ICustomerService

class FindCustomerByIdUseCase(private val ICustomerService: ICustomerService) {
    fun execute(id: String): Customer? {
        return ICustomerService.findCustomerById(id)
    }

}
