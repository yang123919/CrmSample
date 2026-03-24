package com.example.crm.customer.service

import com.example.crm.app.Constants.CRMConstants
import com.example.crm.customer.model.Customer
import com.example.crm.customer.model.CustomerStatus
import com.example.crm.customer.repository.ICustomerRepository

class PremiumCustomerServiceImpl(private val customerRepository: ICustomerRepository) : ICustomerService {
    override fun createCustomer(customer: Customer): Customer {
        validateCustomer(customer)
        return customerRepository.create(customer)
    }

    override fun updateCustomer(customer: Customer): Customer {
        validateCustomer(customer)
        return customerRepository.update(customer)
    }

    override fun findCustomerById(id: String): Customer {
        val existingCustomer = customerRepository.findById(id)
        if(existingCustomer == null){
            throw IllegalArgumentException("Customer with customer Id $id does not exist")
        }
        return existingCustomer
    }

    override fun listCustomers(): List<Customer> {
        return customerRepository.findAll()
    }
    override fun findAllActive(): List<Customer> {
        return customerRepository.findAllActive()
    }

    private fun validateCustomer(customer: Customer) {
        require(customer.id.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_ID_REQUIRED }
        require(customer.name.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_NAME_REQUIRED }
        require(customer.phone.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_PHONE_REQUIRED }
        require(customer.email.isNotBlank()) { CRMConstants.ERROR_CUSTOMER_EMAIL_REQUIRED }
        require(customer.status != null) { CRMConstants.ERROR_CUSTOMER_STATUS_REQUIRED }
        require(customer.createdAt != null) { CRMConstants.ERROR_CUSTOMER_CREATED_AT_REQUIRED }
        if (customerRepository.findById(customer.id) != null) {
            throw IllegalArgumentException(CRMConstants.ERROR_CUSTOMER_ALREADY_EXISTS)
        }

//        if(customer.status == CustomerStatus.INACTIVE){
//            throw IllegalArgumentException("Customer status is inactive")
//        }
    }
}