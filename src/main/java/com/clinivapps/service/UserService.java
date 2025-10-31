package com.clinivapps.service;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.clinivapps.dao.DeviceTokenDAO;
import com.clinivapps.dao.DisplayPictureDAO;
import com.clinivapps.dao.OTPDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.dao.UserSecurityDAO;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.entity.UserSecurityEntity;
import com.clinivapps.model.Role;
import com.clinivapps.model.User;
import com.clinivapps.model.UserSecurityContext;
import com.clinivapps.util.PasswordProtector;
import com.clinivapps.entity.DeviceTokenEntity;
import com.clinivapps.entity.DisplayPictureEntity;
import com.clinivapps.entity.OTPEntity;
import com.clinivapps.entity.RoleEntity;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.model.ForgotPassword;
import com.clinivapps.model.LoginRequestModel;
import com.clinivapps.model.LoginResponseModel;

@Service("userService")
@Transactional
public class UserService implements UserDetailsService{

	@Autowired
	UserSecurityDAO dao;

	@Autowired
	UserDAO userDAO;
	
	@Autowired
	DisplayPictureDAO displayPictureDAO;
	
	@Autowired
	DeviceTokenDAO deviceTokenDAO;

	@Autowired
	StudyPatientsDAO studyPatientsDAO;
	
	@Autowired
	SiteUserDAO siteUserDAO;
	
	@Autowired
	TrailSiteDAO trialSiteDAO;
	
	@Autowired
	OTPDAO otpDAO;

	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		UserSecurityEntity securityEntity = dao.findByLoginId(userName);
		UserSecurityContext context = null;
		if(securityEntity != null && securityEntity.getLoginId() != null){
			context = new UserSecurityContext();
			context.setPassword(securityEntity.getPassword());
			context.setUsername(securityEntity.getLoginId());
			context.setUserSecurityId(securityEntity.getUserSecId());
			context.setLoginTime(new Date());
			if("ADMIN".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
					Role appRole = new Role();
					appRole.setName("ROLE_ADMIN");
					appRole.setDescription("Application Admin User");
					context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("SPONSOR_ADMIN".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_SPONSOR_ADMIN");
				appRole.setDescription("Sponsor Admin User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("MEDICAL_TEAM".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_MEDICAL_TEAM");
				appRole.setDescription("Medical Team User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("MARKETING_TEAM".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_MARKETING_TEAM");
				appRole.setDescription("Marketing Team User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("DATA_MANAGER".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_DATA_MANAGER");
				appRole.setDescription("Data Manager User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("QUALITY_CONTROL".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_QUALITY_CONTROL");
				appRole.setDescription("Quality Control User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
				
			}
			else if("CRA".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_CRA");
				appRole.setDescription("CRA User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("QA".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_QA");
				appRole.setDescription("QA User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("PM".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_PM");
				appRole.setDescription("PM User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			else if("REVIEWER".equals(securityEntity.getType())){
				if (securityEntity.getStatus().equalsIgnoreCase("Active")) {
				Role appRole = new Role();
				appRole.setName("ROLE_REVIEWER");
				appRole.setDescription("REVIEWER User");
				context.getAuthorities().add(appRole);
				}
				else{
					throw new UsernameNotFoundException("Invalid loginId");
				}
			}
			securityEntity.setLastLoginDate(new Date());
		    dao.merge(securityEntity);
		}
		else{
			throw new UsernameNotFoundException("Invalid loginId");
		}
		return context;
	}
	public User findUserByUserSecurityId(Integer id){
		User user = null;
		UserEntity userEntity = userDAO.findBySecurityId(id);
		if(userEntity != null){
			user = new User();
			user.setEmailId(userEntity.getEmailId());
			user.setFullName("Dr. " + userEntity.getFullName());
			user.setUserId(userEntity.getUserId());
			user.setMobileNo(userEntity.getMobileNo());
			if (userEntity.getDisplayPicture() != null) {
	        	user.setDisplayPicture(userEntity.getDisplayPicture().getImageUrl());
			}
		}
		return user;
	}
	public String fetchUserNameByUserSecurityId(Integer id){
		String userName="";
		UserEntity userEntity = userDAO.findBySecurityId(id);
		if(userEntity != null){
			userName = userEntity.getFullName();
		}
		return userName;
	}

	public void updateRegistrationToken(String regToken, String username){
		userDAO.updateRegistrationToken(regToken, username);
	}

	public void updatePassword(String email, String password){
		dao.updatePassword(email, PasswordProtector.encrypt(password));
	}

	public LoginResponseModel isValid(final LoginRequestModel model) {
        LoginResponseModel loginResponse = new LoginResponseModel();
        UserEntity entity = new UserEntity();
        if (model.getRoleId().equals("12")) {
        	entity = userDAO.findByMobileNoAndRole(model.getUsername(), Integer.parseInt(model.getRoleId())); 
		}
        else {
        	entity = userDAO.findByEmailAndRole(model.getUsername(), Integer.parseInt(model.getRoleId())); 
        }
        if (entity.getSecurity().getPassword().equals(PasswordProtector.encrypt(model.getPassword()))) {
        	if (entity.getUserId() != null && model != null) {
                DeviceTokenEntity e = new DeviceTokenEntity();
                e.setPlatform(model.getPlatform());
                e.setUserId(entity.getUserId());
                e.setLoginId(model.getUsername());
                e.setCreatedDate(Calendar.getInstance().getTime());
                e.setDeviceToken(model.getDeviceToken());
                deviceTokenDAO.persist(e);
            }
            if (entity.getDisplayPicture().getDpId() != null) {
                final DisplayPictureEntity dpEntity = displayPictureDAO.findDPImage(entity.getDisplayPicture().getDpId());
                loginResponse.setDisplayPictureUrl(dpEntity.getImageUrl());
            }
            else {
                loginResponse.setDisplayPictureUrl("");
            }
            loginResponse.setUserId(entity.getUserId());
            loginResponse.setStatus(entity.getSecurity().getStatus());
            loginResponse.setRoleId(entity.getRole());
            System.out.print("Roles" + entity.getRole());
            if (entity.getRole().equals(3) || entity.getRole().equals(4) || entity.getRole().equals(5)) {
            	List<SiteUsersEntity> docEntity = siteUserDAO.findByUserId(entity.getUserId());
            	TrailSiteEntity siteEnt = trialSiteDAO.findBySiteId(docEntity.get(0).getSiteId());
            	loginResponse.setOtherId(docEntity.get(0).getSiteId());
            	loginResponse.setSiteCode(siteEnt.getSiteCode());
    		}
            else if (entity.getRole().equals(12)) {
            	StudyPatientsEntity patEnt = studyPatientsDAO.findByMobileNumber(entity.getMobileNo());
            	loginResponse.setPatId(patEnt.getPatientId());
            	loginResponse.setSystemPatId(patEnt.getSystemPatId());
            	loginResponse.setLanguage(patEnt.getLanguage());
            }
            loginResponse.setDisplayName(entity.getFullName());
            if (entity.getSecurity().getStatus().equals("Active")) {
                loginResponse = loginResponse;
                if (model.getRoleId().equals("12")) {
                	List<UserSecurityEntity> secEnt = dao.findByDeviceAndType(model.getDevice(),"PATIENT");
                	String deviceStr = "";
                	System.out.print("DeviceCount: " + secEnt.size());
                	if (secEnt.size() > 0) {
                		for (UserSecurityEntity userSecurityEntity : secEnt) {
							if (model.getDevice().equals(userSecurityEntity.getDevice()) && !userSecurityEntity.getLoginId().equals(model.getUsername())) {
//								deviceStr = deviceStr + "No";
								deviceStr = deviceStr + "Yes";
							}
						}
                		if (deviceStr.contains("No")) {
                        	loginResponse.setDeviceCode("Device / Browser was already used for another patient, Please use another device");
						}
                		else {
                			if (!entity.getSecurity().getDevice().equals(model.getDevice())) {
                				entity.getSecurity().setLastLoginDate(Calendar.getInstance().getTime());
                                entity.getSecurity().setDevice(model.getDevice());
                                entity.getSecurity().setIpaddress(model.getIpaddress());
                                userDAO.merge(entity);
//                            	loginResponse.setDeviceCode("Previous Device / Browser was not matched, Please contact customer support");
            				}
                			else {
                				entity.getSecurity().setLastLoginDate(Calendar.getInstance().getTime());
                                entity.getSecurity().setDevice(model.getDevice());
                                entity.getSecurity().setIpaddress(model.getIpaddress());
                                userDAO.merge(entity);
                			}
                		}
					}
                	else {
                		if (entity.getSecurity().getDevice() != null) {
                			if (!entity.getSecurity().getDevice().equals(model.getDevice())) {
                				entity.getSecurity().setLastLoginDate(Calendar.getInstance().getTime());
                                entity.getSecurity().setDevice(model.getDevice());
                                entity.getSecurity().setIpaddress(model.getIpaddress());
                                userDAO.merge(entity);
//                            	loginResponse.setDeviceCode("Previous Device / Browser was not matched, Please contact customer support");
            				}
                    		else {
                    			entity.getSecurity().setLastLoginDate(Calendar.getInstance().getTime());
                                entity.getSecurity().setDevice(model.getDevice());
                                entity.getSecurity().setIpaddress(model.getIpaddress());
                                userDAO.merge(entity);
                    		}
						}
                		else {
                			entity.getSecurity().setLastLoginDate(Calendar.getInstance().getTime());
                            entity.getSecurity().setDevice(model.getDevice());
                            entity.getSecurity().setIpaddress(model.getIpaddress());
                            userDAO.merge(entity);
                		}
                	}
                }
                else {
                	entity.getSecurity().setLastLoginDate(Calendar.getInstance().getTime());
                    entity.getSecurity().setDevice(model.getDevice());
                    entity.getSecurity().setIpaddress(model.getIpaddress());
                    userDAO.merge(entity);
                }
            }
            else {
                loginResponse = null;
            }
		}
        else {
            loginResponse = null;
        }
        return loginResponse;
    }
    
    public User findByLoginId(final String loginid) {
        User user = null;
        final UserEntity userEntity = userDAO.findByEmailId(loginid);
        if (userEntity != null) {
            user = new User();
            user.setEmailId(userEntity.getEmailId());
            user.setFullName(userEntity.getFullName());
            if (userEntity.getSecurity() != null) {
                user.setUserSecurityId(userEntity.getSecurity().getUserSecId());
                user.setUserId(userEntity.getUserId());
			}
            user.setMobileNo(userEntity.getMobileNo());
        }
        return user;
    }
    public User findByUserId(final Integer userId) {
        User user = null;
        final UserEntity userEntity = userDAO.findByUserId(userId);
        if (userEntity != null) {
            user = new User();
            user.setEmailId(userEntity.getEmailId());
            user.setFullName(userEntity.getFullName());
            if (userEntity.getSecurity() != null) {
                user.setUserSecurityId(userEntity.getSecurity().getUserSecId());
                user.setUserId(userId);
			}
            user.setMobileNo(userEntity.getMobileNo());
            user.setRoleId(userEntity.getRole());
            user.setStatus(userEntity.getStatus());
        }
        return user;
    }
    
    public User findByMobileNumber(final String mobileNumber, Integer role) {
        User user = null;
        final UserEntity userEntity = userDAO.findByMobileNoAndRole(mobileNumber, role);
        if (userEntity.getMobileNo() != null) {
            user = new User();
            user.setEmailId(userEntity.getEmailId());
            user.setFullName(userEntity.getFullName());
            user.setUserSecurityId(userEntity.getSecurity().getUserSecId());
            user.setMobileNo(userEntity.getMobileNo());

        }
        return user;
    }
    public User findByMobileNumberAndRoleId(String mobileNumber, Integer role) {
        User user = null;
        final UserEntity userEntity = userDAO.findByMobileNoAndRole(mobileNumber, role);
        if (userEntity.getMobileNo() != null) {
            user = new User();
            user.setEmailId(userEntity.getEmailId());
            user.setFullName(userEntity.getFullName());
            if (userEntity.getSecurity() != null) {
                user.setUserSecurityId(userEntity.getSecurity().getUserSecId());
                user.setUserId(userEntity.getUserId());
			}
            user.setMobileNo(userEntity.getMobileNo());
            user.setStatus(userEntity.getStatus());
            user.setUserId(userEntity.getUserId());
            user.setPassword(userEntity.getSecurity().getPassword());
            user.setCreatedDate(userEntity.getSecurity().getCreatedDate().toString());
        }
        return user;
    }
    public void updatePassword(final ForgotPassword forgotPassword, Integer secId) {
        final UserSecurityEntity security = dao.findBySecurityId(secId);
        security.setPassword(PasswordProtector.encrypt(forgotPassword.getNewPassword()));
        dao.merge(security);
    }
    
    public void updateUserStatus(Integer userId, String status) {
        UserEntity user = userDAO.findByUserId(userId);
        user.setStatus(status);
        userDAO.merge(user);
        UserSecurityEntity userSecurity = dao.findBySecurityId(user.getSecurity().getUserSecId());
        userSecurity.setStatus(status);
        dao.merge(userSecurity);
    }
    
    public String changePassword(final ForgotPassword model) {
        String response = null;
        final UserEntity entity = userDAO.findByUserId(model.getUserId());
        if (entity != null) {
        	
            if (!entity.getSecurity().getPassword().equals(PasswordProtector.encrypt(model.getOldPassword()))) {
                response = "Worng Password";
            }
            else {
                entity.getSecurity().setPassword(PasswordProtector.encrypt(model.getNewPassword()));
                userDAO.merge(entity);
                response = "Success";
            }
        }
        if (entity == null) {
            response = "No Data";
        }
        return response;
    }
    public void createUser(final User userModel) throws IOException, ParseException {
        try {
            UserSecurityEntity securityEntity = new UserSecurityEntity();
            securityEntity.setStatus("Active");
            securityEntity.setLoginId(userModel.getMobileNo());
            securityEntity.setPassword(PasswordProtector.encrypt(userModel.getMobileNo()));
            securityEntity.setType(userModel.getType());
            securityEntity.setCreatedDate(Calendar.getInstance().getTime());
            UserEntity userEntity = new UserEntity();
            userEntity.setSecurity(securityEntity);
            userEntity.setFullName(userModel.getFullName());
            userEntity.setEmailId(userModel.getEmailId());
            userEntity.setMobileNo(userModel.getMobileNo());
            DisplayPictureEntity displayPictureEntity = displayPictureDAO.findDPImage(1);
            userEntity.setDisplayPicture(displayPictureEntity);
            userEntity.setStatus("Active");
            userEntity.setRole(userModel.getRoleId());
            userDAO.persist(userEntity);
            
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<User> findByStatusRoleId(Integer role, String status, Integer count) {
        List<UserEntity> userEntities = userDAO.findByRoleStatus(status, role);
        List<User> userModels = new ArrayList<User>();
        //Integer sizeData = count + 30;
        Integer sizeData = userEntities.size();
        System.out.print("Count"+sizeData);
        for (int i = count; i < sizeData; i++) {
        		User user = new User();
        		UserEntity userEntity = userEntities.get(i);
        		if (userEntity.getMobileNo() != null) {
                 user.setEmailId(userEntity.getEmailId());
                 user.setFullName(userEntity.getFullName());
                 if (userEntity.getSecurity() != null) {
                     user.setUserSecurityId(userEntity.getSecurity().getUserSecId());
                     user.setUserId(userEntity.getUserId());
     				}
                 user.setMobileNo(userEntity.getMobileNo());
                 user.setStatus(userEntity.getStatus());
                 user.setUserId(userEntity.getUserId());
                 user.setPassword(userEntity.getSecurity().getPassword());
                 user.setCreatedDate(userEntity.getSecurity().getCreatedDate().toString());
             }
        	 userModels.add(user);
		}
        return userModels;
    }
    
    public User findByMobileAndRoleId(Integer role, String mobile) {

    	User user = new User();
    	UserEntity userEntity = userDAO.findByMobileNoAndRole(mobile, role);
    	
        		if (userEntity.getMobileNo() != null) {
                 user.setEmailId(userEntity.getEmailId());
                 user.setFullName(userEntity.getFullName());
                 if (userEntity.getSecurity() != null) {
                     user.setUserSecurityId(userEntity.getSecurity().getUserSecId());
                     user.setUserId(userEntity.getUserId());
     				}
                 user.setMobileNo(userEntity.getMobileNo());
                 user.setStatus(userEntity.getStatus());
                 user.setUserId(userEntity.getUserId());
                 user.setPassword(userEntity.getSecurity().getPassword());
                 user.setCreatedDate(userEntity.getSecurity().getCreatedDate().toString());
		}
        return user;
    }
    public int getUserSecurityId(String emailId)
	{
		try{
			UserSecurityEntity security =  dao.findByLoginId(emailId);
			return security!=null ? security.getUserSecId() : 0;
		}catch(Exception e){
			return 0;
		}
	}
    public User findUserByEmailId(String emailId) {
		User user = null;
		UserEntity userEntiry = userDAO.findByEmailId(emailId);
		if(userEntiry != null && userEntiry.getUserId() != null)
		{
			user = new User();
			user.setEmailId(userEntiry.getEmailId());
			user.setFullName(userEntiry.getFullName());
//			user.setMiddleName(userEntiry.getMiddleName());
			user.setUserId(userEntiry.getUserId());
			user.setUsername(userEntiry.getSecurity().getLoginId());
			
			
			if(userEntiry.getStatus() != null && "Active".equalsIgnoreCase(userEntiry.getStatus()))
			{
					user.setStatus("Verified");
			}
			else
			{
					OTPEntity otpentity = otpDAO.findByVerificationId(userEntiry.getMobileNo());
					if("VERIFIED".equalsIgnoreCase(otpentity.getStatus())) 
						user.setStatus("Verified");
					else
						user.setStatus("Not Verified");

			}
		}
		return user;
	}
}

