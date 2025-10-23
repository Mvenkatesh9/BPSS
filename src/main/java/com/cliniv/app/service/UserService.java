package com.cliniv.app.service;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cliniv.app.dao.DeviceTokenDAO;
import com.cliniv.app.dao.AWSImagesDAO;
import com.cliniv.app.dao.RoleDAO;
import com.cliniv.app.dao.UserDAO;
import com.cliniv.app.entity.UserEntity;
import com.cliniv.app.model.Role;
import com.cliniv.app.model.UserSecurityContext;
import com.cliniv.app.util.PasswordProtector;
import com.google.api.client.repackaged.org.apache.commons.codec.binary.Base64;
import com.cliniv.app.entity.DeviceTokenEntity;
import com.cliniv.app.model.LoginRequestModel;
import com.cliniv.app.model.LoginResponseModel;

@Service("userService")
@Transactional
public class UserService implements UserDetailsService{

	@Autowired
	UserDAO userDAO;
	
	@Autowired
	AWSImagesDAO displayPictureDAO;
	
	@Autowired
	DeviceTokenDAO deviceTokenDAO;

	
	@Autowired
	RoleDAO roleDAO;

	private static final Log log = LogFactory.getLog(UserDetailsService.class);
    SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		UserEntity securityEntity = userDAO.findByUsername(userName);
		UserSecurityContext context = null;
		if(securityEntity != null && securityEntity.getPhone() != null){
			context = new UserSecurityContext();
			context.setPassword(securityEntity.getPassword());
			context.setUsername(securityEntity.getEmail());
			context.setUserSecurityId(securityEntity.getId());
			context.setLoginTime(new Date());
			if(1 == securityEntity.getRole()){
				Role appRole = new Role();
				appRole.setName("ROLE_ADMIN");
				appRole.setDescription("Application Admin User");
				context.getAuthorities().add(appRole);
			}
			//userDAO.merge(securityEntity);
		}
		else{
			throw new UsernameNotFoundException("Invalid loginId");
		}
		return context;
	}

	public LoginResponseModel isValid(LoginRequestModel model) {
        LoginResponseModel loginResponse = new LoginResponseModel();
        UserEntity entity = userDAO.findByUsername(model.getUsername());
        System.out.print("Pass"+ entity.getPassword());
        System.out.print("PassN"+ PasswordProtector.encrypt(model.getPassword()));

        if (entity.getPassword().equals(PasswordProtector.encrypt(model.getPassword()))) {
        	if (entity.getEmail() != null) {
                DeviceTokenEntity e = new DeviceTokenEntity();
                e.setUserId(entity.getId());
                e.setLoginId(entity.getEmail());
                e.setToken(model.getDeviceToken());
                e.setCreatedDate(Calendar.getInstance().getTime());
                e.setPlatform(model.getPlatform());
                deviceTokenDAO.persist(e);
            }
        	loginResponse.setAddLine1(entity.getAddLine1());
        	loginResponse.setCreatedDate(dateTimeFormat.format(entity.getCreatedDate()));
        	loginResponse.setAddLine2(entity.getAddLine2());
        	loginResponse.setCity(entity.getEmail());
            loginResponse.setUserId(entity.getId());
            loginResponse.setPhone(entity.getPhone());
            loginResponse.setUsername(entity.getFirstname() + entity.getLastname());
            loginResponse.setState(entity.getState());
            loginResponse.setEmail(entity.getEmail());
		}
        else {
            loginResponse = null;
        }
        return loginResponse;
    }
    
    public UserEntity findByUsername(String username) {
        UserEntity userEntity = userDAO.findByUsername(username);
        if (userEntity == null) {
        	userEntity = new UserEntity();
        }
        return userEntity;
    }
  
    public boolean createUser(UserEntity userEnt) throws IOException {
    	boolean status = false;
        try {
        	UserEntity user = userDAO.findByUsername(userEnt.getEmail());
        	if (user.getEmail() == null) {
        		userEnt.setPassword(PasswordProtector.encrypt(userEnt.getPassword()));
        		userEnt.setCreatedDate(Calendar.getInstance().getTime());
        		userEnt.setRole(2);
                userDAO.persist(userEnt);
                status = true;
			}        	
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
   
    public List<UserEntity> findAllUsers(){
		List<UserEntity> docsList = new ArrayList<UserEntity>();		
		try {
			docsList = userDAO.findAllUsers();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return docsList;
	}
}

