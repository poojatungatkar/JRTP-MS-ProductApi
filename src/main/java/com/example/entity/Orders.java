package com.example.entity;

import java.time.LocalDate;
<<<<<<< HEAD
=======
import java.util.List;
>>>>>>> 6a52016 (product api done)

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
<<<<<<< HEAD
=======
import jakarta.persistence.OneToMany;
>>>>>>> 6a52016 (product api done)
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer orderId;
<<<<<<< HEAD

	private String orderTrackingNum;

	private String razorPayOrderId;

	private String razorPayPaymentId;

	private String email;

	private String orderStatus;

	private Double totalPrice;

	private Integer totalQuantity;

=======
	private String orderTrackingNum;
	private String razorPayOrderId;
	private String razorPayPaymentId;
	private String email;
	private String orderStatus;
	private Double totalPrice;
	private Integer totalQuantity;
>>>>>>> 6a52016 (product api done)
	private LocalDate deliveryDate;

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

	@ManyToOne
	@JoinColumn(name = "addr_id")
	private Address address;

	@CreationTimestamp
	private LocalDate dateCreated;

	@UpdateTimestamp
	private LocalDate lastUpdated;
}
