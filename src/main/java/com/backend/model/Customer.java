package com.backend.model;
public class Customer {

	private Integer customerId;
	private String customerName;
	private String email;

	public Customer() {
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Customer{" + "customerId=" + customerId + ", customerName='" + customerName + '\'' + ", email='" + email
				+ '\'' + '}';
	}
}
