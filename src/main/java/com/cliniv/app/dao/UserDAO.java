package com.cliniv.app.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;
import com.cliniv.app.entity.UserEntity;
import com.cliniv.app.dao.UserDAO;


@Repository
public class UserDAO extends ClinIVDAO<UserEntity>{

	private static final Log log = LogFactory.getLog(UserDAO.class);

	public UserEntity findByMobileNo(String phone) {
		UserEntity userEntity =  new UserEntity();
		try
		{
			userEntity = entityManager.createQuery("select s from UserEntity s Where s.phone = :phone",UserEntity.class)
					.setParameter("phone", phone).getSingleResult();
			log.info("get successfull");
		}
		catch(Exception e)
		{
			log.error("Failed : "+e);
		}
		return userEntity;
	}
	public UserEntity findByUsername(String email) {
		UserEntity userEntity =  new UserEntity();
		try
		{
			userEntity = entityManager.createQuery("select s from UserEntity s Where s.email = :email",UserEntity.class)
					.setParameter("email", email).getSingleResult();
			log.info("get successfull");
		}
		catch(Exception e)
		{
			log.error("Failed : "+e);
		}
		return userEntity;
	}
	public List<UserEntity> getUserDetails(String userName) {
		List<UserEntity> userEntity =  new ArrayList<UserEntity>();
		log.info("user name="+userName);
		try
		{
			userEntity =  entityManager.createQuery("select s from UserEntity s Where s.userName = :userName",UserEntity.class)
					.setParameter("userName", userName).getResultList();
		}
		catch(Exception e)
		{
			log.error("Failed : "+e);
		}
		return userEntity;
	}

	public List<UserEntity> findAllUsers(){
		List<UserEntity> entites = new ArrayList<UserEntity>();
		try {
			entites = entityManager.createQuery("select d from UserEntity d", UserEntity.class).getResultList();
			 
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return entites;
		}
}

