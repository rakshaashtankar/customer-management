
import React from 'react'
import './CustomerForm.css'

const CustomerForm = () => {
    return (
        <form className="customer-form">

            <div className="form-header">
                <h2>Add New Customer</h2>
            </div>

            <div className="form-grid">

                <div className="form-group">
                    <label htmlFor="fullName">Full Name</label>
                    <input
                        type="text"
                        id="fullName"
                        name="fullName"
                        placeholder="Enter full name"
                        minLength={3}
                        required
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="email">Email Address</label>
                    <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Enter email address"
                        required
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="phone">Phone Number</label>
                    <input
                        type="tel"
                        id="phone"
                        name="phone"
                        placeholder="Enter 10-digit phone number"
                        pattern="[0-9]{10}"
                        required
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="dateOfBirth">Date of Birth</label>
                    <input
                        type="date"
                        id="dateOfBirth"
                        name="dateOfBirth"
                        required
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="accountType">Account Type</label>
                    <select
                        id="accountType"
                        name="accountType"
                        defaultValue="SAVINGS"
                    >
                        <option value="SAVINGS">Savings</option>
                        <option value="CURRENT">Current</option>
                    </select>
                </div>

                <div className="form-group">
                    <label htmlFor="status">Status</label>
                    <select
                        id="status"
                        name="status"
                        defaultValue="ACTIVE"
                    >
                        <option value="ACTIVE">Active</option>
                        <option value="INACTIVE">Inactive</option>
                    </select>
                </div>

                <div className="form-group full-width">
                    <label htmlFor="address">Address</label>
                    <textarea
                        id="address"
                        name="address"
                        placeholder="Enter customer address"
                        rows={3}
                        required
                    />
                </div>

            </div>

            <div className="form-actions">
                <button type="submit">
                    Add Customer
                </button>
            </div>

        </form>
    )
}

export default CustomerForm
