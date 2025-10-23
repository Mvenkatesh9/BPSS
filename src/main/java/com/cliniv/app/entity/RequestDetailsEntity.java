package com.cliniv.app.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "requests")
public class RequestDetailsEntity implements java.io.Serializable {

	private Integer id;
	private String username;
	private String sessionId;
	private String aadhar;
	private String mobile;
	private String photo;
	private String driving;
	private String status;
	private String aadharCheck;
	private String mobileCheck;
	private String dlCheck;
	private String photoCheck;
	private Date createdDate;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "id", nullable = false)
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	@Column(name="created_date")
	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	@Column(name="username")
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	@Column(name="sessionid")
	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	@Column(name="aadhar")
	public String getAadhar() {
		return aadhar;
	}

	public void setAadhar(String aadhar) {
		this.aadhar = aadhar;
	}
	@Column(name="mobile")
	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	@Column(name="driverlicence")
	public String getDriving() {
		return driving;
	}

	public void setDriving(String driving) {
		this.driving = driving;
	}
	@Column(name="status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	@Column(name="aadhar_check")
	public String getAadharCheck() {
		return aadharCheck;
	}

	public void setAadharCheck(String aadharCheck) {
		this.aadharCheck = aadharCheck;
	}
	@Column(name="mobile_check")
	public String getMobileCheck() {
		return mobileCheck;
	}

	public void setMobileCheck(String mobileCheck) {
		this.mobileCheck = mobileCheck;
	}
	@Column(name="dl_check")
	public String getDlCheck() {
		return dlCheck;
	}

	public void setDlCheck(String dlCheck) {
		this.dlCheck = dlCheck;
	}

	@Column(name="photo")
	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	@Column(name="photo_check")
	public String getPhotoCheck() {
		return photoCheck;
	}

	public void setPhotoCheck(String photoCheck) {
		this.photoCheck = photoCheck;
	}
	
}