package com.cliniv.app.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class RequestModel implements java.io.Serializable {
	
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
	private String createdDate;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public String getAadhar() {
		return aadhar;
	}
	public void setAadhar(String aadhar) {
		this.aadhar = aadhar;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getPhoto() {
		return photo;
	}
	public void setPhoto(String photo) {
		this.photo = photo;
	}
	public String getDriving() {
		return driving;
	}
	public void setDriving(String driving) {
		this.driving = driving;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getAadharCheck() {
		return aadharCheck;
	}
	public void setAadharCheck(String aadharCheck) {
		this.aadharCheck = aadharCheck;
	}
	public String getMobileCheck() {
		return mobileCheck;
	}
	public void setMobileCheck(String mobileCheck) {
		this.mobileCheck = mobileCheck;
	}
	public String getDlCheck() {
		return dlCheck;
	}
	public void setDlCheck(String dlCheck) {
		this.dlCheck = dlCheck;
	}
	public String getPhotoCheck() {
		return photoCheck;
	}
	public void setPhotoCheck(String photoCheck) {
		this.photoCheck = photoCheck;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
}