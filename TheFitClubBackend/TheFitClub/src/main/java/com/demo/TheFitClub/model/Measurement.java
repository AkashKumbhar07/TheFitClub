package com.demo.TheFitClub.model;

import jakarta.persistence.Table;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name = "measurements")
public class Measurement {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
	private int mesurement_id;
	@PositiveOrZero
	private float chest;
	@PositiveOrZero
	private float arm;
	@PositiveOrZero
	private float waist;
	@PositiveOrZero
	private float  thigh;
	@PositiveOrZero
	private float calf;
	private LocalDate mdate=LocalDate.now();
	private int user_id;
	
//	@OneToOne(cascade=CascadeType.ALL)
//	@JoinColumn(name="user_id")
//	private users users;

	public Measurement() {
		super();
	}

	public Measurement(int mesurement_id, float chest, float arm, float waist, float thigh, float calf,
			LocalDate mdate, int user_id) {
		super();
		this.mesurement_id = mesurement_id;
		this.chest = chest;
		this.arm = arm;
		this.waist = waist;
		this.thigh = thigh;
		this.calf = calf;
		this.mdate = mdate;
		this.user_id = user_id;
	}

	public int getMesurement_id() {
		return mesurement_id;
	}

	public void setMesurement_id(int mesurement_id) {
		this.mesurement_id = mesurement_id;
	}

	public float getChest() {
		return chest;
	}

	public void setChest(float chest) {
		this.chest = chest;
	}

	public float getArm() {
		return arm;
	}

	public void setArm(float arm) {
		this.arm = arm;
	}

	public float getWaist() {
		return waist;
	}

	public void setWaist(float waist) {
		this.waist = waist;
	}

	public float getThigh() {
		return thigh;
	}

	public void setThigh(float thigh) {
		this.thigh = thigh;
	}

	public float getCalf() {
		return calf;
	}

	public void setCalf(float calf) {
		this.calf = calf;
	}

	public LocalDate getMdate() {
		return mdate;
	}

	public void setMdate(LocalDate mdate) {
		this.mdate = mdate;
	}

	public int getUser_id() {
		return user_id;
	}

	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}

	@Override
	public String toString() {
		return "measurements [mesurement_id=" + mesurement_id + ", chest=" + chest + ", arm=" + arm + ", waist=" + waist
				+ ", thigh=" + thigh + ", calf=" + calf + ", mdate=" + mdate + ", user_id=" + user_id + "]";
	}

	
	
	
}
