package com.demo.TheFitClub.model;

import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "subscription")
public class Subscription {
	
	@Id
	private int subscription_id;
	private String sname;
	private float price;

	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="trainer_id")
	private Trainer trainer;


	public Subscription() {
		super();
	}


	public Subscription(int subscription_id, String sname, float price, Trainer trainer) {
		super();
		this.subscription_id = subscription_id;
		this.sname = sname;
		this.price = price;
		this.trainer = trainer;
	}


	public int getSubscription_id() {
		return subscription_id;
	}


	public void setSubscription_id(int subscription_id) {
		this.subscription_id = subscription_id;
	}


	public String getSname() {
		return sname;
	}


	public void setSname(String sname) {
		this.sname = sname;
	}


	public float getPrice() {
		return price;
	}


	public void setPrice(float price) {
		this.price = price;
	}


	public Trainer getTrainer() {
		return trainer;
	}


	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}


	@Override
	public String toString() {
		return "subscription [subscription_id=" + subscription_id + ", sname=" + sname + ", price=" + price
				+ ", trainer=" + trainer + "]";
	}
	
	

}
