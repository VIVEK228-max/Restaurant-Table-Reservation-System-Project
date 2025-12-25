package com.codegnan.model;

public class Restaurant {
	private String reservationId;
	private String customerName;
	private String customerPhone;
	private String numberOfGuests;
	private String reservationDate;
	private String reservationTime;
	private String tableNumber;
	private String status;

	public Restaurant() {
		super();
	}

	public Restaurant(String reservationId, String customerName, String customerPhone, String numberOfGuests,
			String reservationDate, String reservationTime, String tableNumber, String status) {
		super();
		this.reservationId = reservationId;
		this.customerName = customerName;
		this.customerPhone = customerPhone;
		this.numberOfGuests = numberOfGuests;
		this.reservationDate = reservationDate;
		this.reservationTime = reservationTime;
		this.tableNumber = tableNumber;
		this.status = status;
	}

	public String getReservationId() {
		return reservationId;
	}

	public void setReservationId(String reservationId) {
		this.reservationId = reservationId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getNumberOfGuests() {
		return numberOfGuests;
	}

	public void setNumberOfGuests(String numberOfGuests) {
		this.numberOfGuests = numberOfGuests;
	}

	public String getReservationDate() {
		return reservationDate;
	}

	public void setReservationDate(String reservationDate) {
		this.reservationDate = reservationDate;
	}

	public String getReservationTime() {
		return reservationTime;
	}

	public void setReservationTime(String reservationTime) {
		this.reservationTime = reservationTime;
	}

	public String getTableNumber() {
		return tableNumber;
	}

	public void setTableNumber(String tableNumber) {
		this.tableNumber = tableNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Restaurant [reservationId=" + reservationId + ", customerName=" + customerName + ", customerPhone="
				+ customerPhone + ", numberOfGuests=" + numberOfGuests + ", reservationDate=" + reservationDate
				+ ", reservationTime=" + reservationTime + ", tableNumber=" + tableNumber + ", status=" + status + "]";
	}
	

}
