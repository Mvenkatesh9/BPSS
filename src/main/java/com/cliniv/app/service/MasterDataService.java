package com.cliniv.app.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cliniv.app.dao.AWSImagesDAO;
import com.cliniv.app.dao.RequestDetailsDAO;
import com.cliniv.app.dao.RoleDAO;
import com.cliniv.app.dao.UserDAO;
import com.cliniv.app.entity.RequestDetailsEntity;
import com.cliniv.app.model.RequestModel;

@Service("masterDataService")
@Transactional
public class MasterDataService {

	@Autowired
	RoleDAO roleDAO;

	@Autowired
	AWSImagesDAO awsImagesDAO;

	@Autowired
	RequestDetailsDAO requestDetailsDAO;

	@Autowired
	UserDAO userDAO;
	
	SimpleDateFormat dmyHFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	SimpleDateFormat dmyFormat = new SimpleDateFormat("yyyy-MM-dd");
	 
	public List<RequestModel> getRequestsByUser(String userName){
		List<RequestModel> signs = new ArrayList<RequestModel>();
		try{
			List<RequestDetailsEntity> reqData = requestDetailsDAO.findAll(userName);
			for(RequestDetailsEntity e : reqData){
				System.out.print("Data" + e.getAadhar());
				RequestModel newData = new RequestModel();
				newData.setCreatedDate(dmyHFormat.format(e.getCreatedDate()));
				BeanUtils.copyProperties(newData, e);
				signs.add(newData);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return signs;
	}
	public boolean createRequest(RequestModel reqModel) {
		boolean status = false;
		try {
				RequestDetailsEntity entity = new RequestDetailsEntity();
				entity.setStatus("Open");
				entity.setAadhar(reqModel.getAadhar());
				entity.setDriving(reqModel.getDriving());
				entity.setMobile(reqModel.getMobile());
				entity.setUsername(reqModel.getUsername());
				entity.setPhoto(reqModel.getPhoto());
						
				entity.setAadharCheck("Open");
				entity.setMobileCheck("Open");
				entity.setDlCheck("Open");
				entity.setPhotoCheck("Open");
				//entity.set
				//String key ="face_recognition/predict/" + UUID.randomUUID().toString() + "_" + signModel.getOriginalFilename();
				entity.setCreatedDate(Calendar.getInstance().getTime());
				requestDetailsDAO.persist(entity);
				status = true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
}
