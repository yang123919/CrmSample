package com.example.crm.customer.service

import com.example.crm.app.Constants.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

open class PremiumCustomerServiceImpl(private val customerRepository: ICustomerRepository) : CustomerServiceImpl(customerRepository) {
    override fun createCustomer(customer: Customer): Customer {
        if (!customer.isPremium){
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_IS_NOT_PREMIUM)
        }
        return super.createCustomer(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        if (!customer.isPremium){
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_IS_NOT_PREMIUM)
        }
        return super.updateCustomer(customer)
    }

    override fun findCustomerById(id: String): Customer {
        return super.findCustomerById(id)
    }

    override fun listCustomers(): List<Customer> {
        return super.listCustomers()
    }
    override fun findAllActive(): List<Customer> {
        return super.findAllActive()
    }

}