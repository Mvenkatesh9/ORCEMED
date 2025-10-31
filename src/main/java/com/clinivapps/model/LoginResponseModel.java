package com.clinivapps.model;

import java.io.*;

public class LoginResponseModel implements Serializable
{
    protected static final long serialVersionUID = -1740566795590994197L;
    private Integer userId;
    private String status;
    private String displayName;
    private String displayPictureUrl;
    private Integer roleId;
    private Integer otherId;
    private Integer higherUserId;
    private String siteCode;
    private String patId;
    private String systemPatId;
    private String deviceCode;
    private String language;
    
    public Integer getUserId() {
        return this.userId;
    }
    
    public void setUserId(final Integer userId) {
        this.userId = userId;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public void setStatus(final String status) {
        this.status = status;
    }
    
    public String getDisplayName() {
        return this.displayName;
    }
    
    public void setDisplayName(final String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayPictureUrl() {
        return this.displayPictureUrl;
    }
    
    public void setDisplayPictureUrl(final String displayPictureUrl) {
        this.displayPictureUrl = displayPictureUrl;
    }
    
    public Integer getRoleId() {
        return this.roleId;
    }
    
    public void setRoleId(final Integer roleId) {
        this.roleId = roleId;
    }

	public Integer getOtherId() {
		return otherId;
	}

	public void setOtherId(Integer otherId) {
		this.otherId = otherId;
	}

	public Integer getHigherUserId() {
		return higherUserId;
	}

	public void setHigherUserId(Integer higherUserId) {
		this.higherUserId = higherUserId;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getPatId() {
		return patId;
	}

	public void setPatId(String patId) {
		this.patId = patId;
	}

	public String getDeviceCode() {
		return deviceCode;
	}

	public void setDeviceCode(String deviceCode) {
		this.deviceCode = deviceCode;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getSystemPatId() {
		return systemPatId;
	}

	public void setSystemPatId(String systemPatId) {
		this.systemPatId = systemPatId;
	}
 
}

