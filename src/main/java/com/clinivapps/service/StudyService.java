package com.clinivapps.service;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

import com.clinivapps.dao.StudyDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.SponsorTrailSiteDAO;
import com.clinivapps.dao.StudyDocumentsDAO;
import com.clinivapps.dao.DisplayPictureDAO;
import com.clinivapps.dao.PatientVisitDAO;
import com.clinivapps.dao.RoleDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.SourceDocumentDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.entity.StudyEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.SponsorTrailSiteEntity;
import com.clinivapps.entity.StudyDocumentsEntity;
import com.clinivapps.entity.DisplayPictureEntity;
import com.clinivapps.entity.RoleEntity;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.entity.UserSecurityEntity;
import com.clinivapps.model.StudyModel;
import com.clinivapps.model.StudyReportModel;
import com.clinivapps.model.TrialSiteModel;
import com.clinivapps.model.User;
import com.clinivapps.model.CommonTeamsModel;
import com.clinivapps.model.ReportDoctorModel;
import com.clinivapps.model.StudyAdminReport;
import com.clinivapps.model.StudyDocumentModel;
import com.clinivapps.util.FileUtil;

import com.clinivapps.util.ClinIVProperty;

@Service("studyService")
@Transactional
public class StudyService {

	@Autowired
	StudyDAO studyDAO;

	@Autowired
	SourceDocumentDAO sourceDocumentDAO;

	@Autowired
	TrailSiteDAO trailSiteDAO;

	@Autowired
	PatientVisitDAO patientDairyDAO;

	@Autowired
	StudyDocumentsDAO studyDocumentsDAO;

	@Autowired
	StudyPatientsDAO studyPatientsDAO;

	@Autowired
	UserDAO userDAO;

	@Autowired
	SiteUserDAO siteUserDAO;

	@Autowired
	RoleDAO roleDAO;

	@Autowired
	DisplayPictureDAO displayPictureDAO;

	@Autowired
	SponsorTrailSiteDAO sunTrailSiteDAO;

	SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat dateYearFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	public List<StudyModel> findAll() {
		List<StudyModel> drugList = new ArrayList<StudyModel>();
		try {
			List<StudyEntity> entities = studyDAO.findAll();
			if (entities != null)
				for (StudyEntity e : entities) {
					StudyModel model = new StudyModel();
					model.setStudyId(e.getStudyId());
					model.setStudyName(e.getStudyName());
					SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
					model.setStartDate(formatter.format(e.getStartDate()));
					model.setEndDate(formatter.format(e.getEndDate()));
					model.setTherapeuticIds(e.getTherapeuticIds());
					model.setCreatedDate(e.getCreatedDate());
					model.setProtocolNumber(e.getProtocolNumber());
					model.setPatientDuration(e.getPatientDuration());
					model.setStudyStatus(e.getStudyStatus());
					model.setSponsor(e.getSponsor());
					List<TrialSiteModel> trModels = new ArrayList<TrialSiteModel>();
					List<TrailSiteEntity> trailSiteList = trailSiteDAO.findAll();
					if (trailSiteList != null) {
//						for (TrailSiteEntity en : trailSiteList) {
//							TrialSiteModel trModel = new TrialSiteModel();
//							trModel.setSiteName(en.getSiteName());
//							trModel.setLocation(en.getLocation());
//							trModel.setSiteCode(en.getSiteCode());
//							trModel.setState(en.getState());
//							trModel.setZone(en.getZone());
//							trModels.add(trModel);
//						}
						model.setTrailSites(trailSiteList);
					}

					drugList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return drugList;
	}

	public StudyModel findByStudyId(Integer studyId) {
		StudyModel model = new StudyModel();
		try {
			StudyEntity e = studyDAO.findByStudyId(studyId);
			if (e != null)
				model.setStudyId(e.getStudyId());
			model.setStudyName(e.getStudyName());
			SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy");
			model.setStartDate(formatter.format(e.getStartDate()));
			model.setEndDate(formatter.format(e.getEndDate()));
			model.setTherapeuticIds(e.getTherapeuticIds());
			model.setCreatedDate(e.getCreatedDate());
			model.setProtocolNumber(e.getProtocolNumber());
			model.setStudyStatus(e.getStudyStatus());
			model.setStudyBannerURL(e.getStudyBannerURL());
			model.setPatientDuration(e.getPatientDuration());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public void createStudy(Model model) throws IOException {
		StudyModel studyModel = (StudyModel) model.asMap().get("study");
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			StudyEntity studyEntity = new StudyEntity();
			studyEntity.setStudyName(studyModel.getStudyName());
			studyEntity.setStartDate(formatter.parse(studyModel.getStartDate()));
			studyEntity.setEndDate(formatter.parse(studyModel.getEndDate()));
			studyEntity.setTherapeuticIds(studyModel.getTherapeuticIds());
			studyEntity.setCreatedDate(Calendar.getInstance().getTime());
			studyEntity.setPrincipalInvestogator(studyModel.getPrincipalInvestigator());
			studyEntity.setStudyShortName(studyModel.getStudyShortName());
			studyEntity.setProtocolNumber(studyModel.getProtocolNumber());
			studyEntity.setPatientDuration(studyModel.getPatientDuration());
			MultipartFile studyImage = (MultipartFile) model.asMap().get("studyImage");
			if (studyImage != null) {
				String _displayPic = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/images/study/";
				_displayPic += FileUtil.copyImage(studyImage,
						ClinIVProperty.getInstance().getProperties("images.loc") + File.separator + "study");
				studyEntity.setStudyBannerURL(_displayPic);
			}
//		    MultipartFile studyICF=(MultipartFile) model.asMap().get("icfDoc");
//		    if (studyICF != null) {
//				String _displayPic = ClinivProperty.getInstance().getProperties("cliniv.home") + "/files/study/icf/";
//				_displayPic += FileUtil.copyImage(studyICF,ClinivProperty.getInstance().getProperties("images.loc") + File.separator + "study"+ File.separator + "icf");
//				studyEntity.setStudyBannerURL(_displayPic);
//		    }
			studyDAO.persist(studyEntity);

		} catch (Exception e) {
			System.out.println(e);
		}
	}
	public void createStudyDocument(Model model) throws IOException {
		StudyDocumentModel studyModel = (StudyDocumentModel) model.asMap().get("study");
		try {

			StudyDocumentsEntity studyDocEntity = new StudyDocumentsEntity();
			studyDocEntity.setTitle(studyModel.getTitle());
			studyDocEntity.setFileType(studyModel.getFileType());
			studyDocEntity.setCreatedDate(Calendar.getInstance().getTime());
			MultipartFile studyImage = (MultipartFile) model.asMap().get("file");
			if (studyImage != null) {
				String _displayPic = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/images/study/";
				_displayPic += FileUtil.copyImage(studyImage,
						ClinIVProperty.getInstance().getProperties("images.loc") + File.separator + "study");
				studyDocEntity.setFileUrl(_displayPic);
			}
			studyDocumentsDAO.persist(studyDocEntity);

		} catch (Exception e) {
			System.out.println(e);

		}

	}
	public List<TrailSiteEntity> findAllSites() {
		List<TrailSiteEntity> trailSiteList = trailSiteDAO.findAll();
		return trailSiteList;
	}
	public void createTrailSite(Model model) throws IOException {
		TrialSiteModel trailSiteModel = (TrialSiteModel) model.asMap().get("trailSite");
		try {
			TrailSiteEntity trailSiteEntity = new TrailSiteEntity();
			trailSiteEntity.setLocation(trailSiteModel.getLocation());
			trailSiteEntity.setSiteName(trailSiteModel.getSiteName());
			trailSiteEntity.setAddress(trailSiteModel.getAddress());
			trailSiteEntity.setState(trailSiteModel.getState());
			trailSiteEntity.setZone(trailSiteModel.getZone());
			trailSiteEntity.setSiteCode(trailSiteModel.getSiteCode());
			trailSiteEntity.setCreatedDate(Calendar.getInstance().getTime());
			trailSiteDAO.persist(trailSiteEntity);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void createTrailSiteUser(User userModel, Integer siteId, String qualification, String regNumber)
			throws IOException, ParseException {
		try {
			UserSecurityEntity securityEntity = new UserSecurityEntity();
			securityEntity.setStatus("Active");
			UserEntity userEntity = new UserEntity();
			securityEntity.setLoginId(userModel.getEmailId());
			securityEntity.setPassword(userModel.getPassword());
			if (userModel.getRoleName().equals("Investigator")) {
				securityEntity.setType("INVESTIGATOR");
				userEntity.setRole(3);
			} else if (userModel.getRoleName().equals("CoInvestigator")) {
				securityEntity.setType("COINVESTIGATOR");
				userEntity.setRole(4);
			} else if (userModel.getRoleName().equals("Coordinator")) {
				securityEntity.setType("COORDINATOR");
				userEntity.setRole(5);
			}
			securityEntity.setCreatedDate(Calendar.getInstance().getTime());
			userEntity.setSecurity(securityEntity);
			userEntity.setFullName(userModel.getFullName());
			userEntity.setEmailId(userModel.getEmailId());
			userEntity.setMobileNo(userModel.getMobileNo());
			DisplayPictureEntity displayPictureEntity = displayPictureDAO.findDPImage(1);
			userEntity.setDisplayPicture(displayPictureEntity);
			userEntity.setStatus("Active");
			userDAO.persist(userEntity);

			UserEntity user = userDAO.findByEmailAndRole(userModel.getEmailId(), userEntity.getRole());
			SiteUsersEntity siteUser = new SiteUsersEntity();
			siteUser.setSiteId(siteId);
			siteUser.setUserId(user.getUserId());
			siteUser.setQualification(qualification);
			siteUser.setRegNumber(regNumber);
			siteUserDAO.persist(siteUser);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<StudyDocumentModel> getStudyDocumentData(String type) throws IOException {
		List<StudyDocumentModel> docsList = new ArrayList<StudyDocumentModel>();
		try {
			if (type.equals("ALL")) {
				List<StudyDocumentsEntity> entities = studyDocumentsDAO.findAll();
				if (entities != null) {
					for (StudyDocumentsEntity e : entities) {
						StudyDocumentModel model = new StudyDocumentModel();
						model.setCreatedDate(e.getCreatedDate());
						model.setTitle(e.getTitle());
						model.setFileUrl(e.getFileUrl());
						model.setFileType(e.getFileType());
						docsList.add(model);
					}
				}
			} else {
				List<StudyDocumentsEntity> entities = studyDocumentsDAO.findByTitle("PROTOCOL");
				if (entities != null) {
					for (StudyDocumentsEntity e : entities) {
						StudyDocumentModel model = new StudyDocumentModel();
						model.setCreatedDate(e.getCreatedDate());
						model.setTitle(e.getTitle());
						model.setFileUrl(e.getFileUrl());
						model.setFileType(e.getFileType());
						docsList.add(model);
					}
				}
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return docsList;
	}

	public StudyReportModel getStudyDashboardReportsData() {
		StudyReportModel reportData = new StudyReportModel();
		try {

			List<TrailSiteEntity> entities = trailSiteDAO.findAll();
			List<StudyPatientsEntity> pentities = studyPatientsDAO.findAll();

			reportData.setPatCount(pentities.size());
			reportData.setSiteCount(entities.size());

		} catch (Exception e) {
			System.out.println(e);
		}
		return reportData;
	}

	public StudyReportModel getStudyReportsData() {
		StudyReportModel reportData = new StudyReportModel();
		try {
			int loggedInCount = 0;
			int notLoggedInCount = 0;

			List<TrailSiteEntity> entities = trailSiteDAO.findAll();
			List<StudyPatientsEntity> pentities = studyPatientsDAO.findByStatusNotSemi("SEMI-SUBMITTED");
			for (int i = 0; i < entities.size(); i++) {
				List<StudyPatientsEntity> patEn = studyPatientsDAO.findBySiteId(entities.get(i).getId());
				if (patEn.size() > 0) {
					loggedInCount = loggedInCount + 1;
				} else {
					notLoggedInCount = notLoggedInCount + 1;
				}
			}
			reportData.setActiveCount(loggedInCount);
			reportData.setInActiveCount(notLoggedInCount);
			reportData.setPatCount(pentities.size());
			reportData.setSiteCount(entities.size());

		} catch (Exception e) {
			System.out.println(e);
		}
		return reportData;
	}

	public StudyReportModel getStudyReportCountData() {
		StudyReportModel reportData = new StudyReportModel();
		try {

			List<TrailSiteEntity> entities = trailSiteDAO.findAll();
			List<StudyPatientsEntity> pentities = studyPatientsDAO.findByStatusNotSemi("SEMI-SUBMITTED");
			reportData.setPatCount(pentities.size());
			reportData.setSiteCount(entities.size());

		} catch (Exception e) {
			System.out.println(e);
		}
		return reportData;
	}

	public StudyReportModel getStudyDoctorReportsData(Integer studyId, String type) throws IOException {
		StudyReportModel reportData = new StudyReportModel();
		try {
			// SimpleDateFormat dmyFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			List<SiteUsersEntity> entities = siteUserDAO.findAll();

			List<ReportDoctorModel> docModels = new ArrayList<ReportDoctorModel>();

			if (entities != null) {
				for (SiteUsersEntity e : entities) {
					if (e.getUserId() != null) {
						if (type.equals("DOC-ENR") || type.equals("DOC-ALL")) {
							ReportDoctorModel model = new ReportDoctorModel();
							List<StudyPatientsEntity> patentitiesDoc = studyPatientsDAO.findBySiteId(e.getSiteId());
							model.setTotalPatients(patentitiesDoc.size());
							docModels.add(model);
						}

					} else {
						if (type.equals("DOC-ALL")) {
							ReportDoctorModel model = new ReportDoctorModel();
							List<StudyPatientsEntity> patentitiesDoc = studyPatientsDAO.findBySiteId(e.getSiteId());
							model.setTotalPatients(patentitiesDoc.size());
							docModels.add(model);
						}
					}
				}
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return reportData;
	}

	public List<TrialSiteModel> getAllSites() {
		List<TrialSiteModel> siteList = new ArrayList<TrialSiteModel>();
		try {
			List<TrailSiteEntity> entities = trailSiteDAO.findAll();
			if (entities != null) {
				for (TrailSiteEntity e : entities) {
					TrialSiteModel model = new TrialSiteModel();
					model.setId(e.getId());
					model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
					model.setLocation(e.getLocation());
					model.setSiteName(e.getSiteName());
					model.setSiteCode(e.getSiteCode());
					model.setState(e.getState());
					model.setZone(e.getZone());
					model.setContactName(e.getPiName());
					siteList.add(model);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return siteList;
	}

	public List<CommonTeamsModel> getSiteUsersBySite(Integer siteId, String siteName) {
		List<CommonTeamsModel> siteList = new ArrayList<CommonTeamsModel>();
		try {
			List<SiteUsersEntity> entities = siteUserDAO.findBySiteId(siteId);
			if (entities != null) {
				for (SiteUsersEntity e : entities) {
					UserEntity user = userDAO.findByUserId(e.getUserId());
					RoleEntity role = roleDAO.findByRoleId(user.getRole());
					CommonTeamsModel model = new CommonTeamsModel();
					model.setId(e.getId());
					model.setFullName(user.getFullName());
					model.setMobileNumber(user.getMobileNo());
					model.setEmailId(user.getEmailId());
					model.setDesignation(role.getRoleName());
					model.setCreatedDate(user.getSecurity().getCreatedDate());
					model.setStatus(siteName);
					siteList.add(model);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return siteList;
	}

	public List<SponsorTrailSiteEntity> getAllSunPharmaSites() {
		List<SponsorTrailSiteEntity> siteList = new ArrayList<SponsorTrailSiteEntity>();
		try {
			siteList = sunTrailSiteDAO.findAll();

		} catch (Exception e) {
			System.out.println(e);
		}
		return siteList;
	}

	public String createMasterTrailSite(Model model) throws IOException {
		SponsorTrailSiteEntity trailSiteModel = (SponsorTrailSiteEntity) model.asMap().get("trailSite");
		String statusStr = "";
		try {
			trailSiteModel.setCreatedDate(Calendar.getInstance().getTime());
			SponsorTrailSiteEntity siteEnt = sunTrailSiteDAO.findBySiteCode(trailSiteModel.getSiteCode());

			if (siteEnt.getSiteCode() != null) {
				statusStr = "This Site is already added.";
				siteEnt.setClinivRemarks(trailSiteModel.getClinivRemarks());
				sunTrailSiteDAO.merge(siteEnt);
			} else {
				sunTrailSiteDAO.persist(trailSiteModel);
				statusStr = "true";
			}
		} catch (Exception e) {
			statusStr = "Mobile Number should not be same!";
			System.out.println(e);
			System.out.println(e.getMessage());
		}
		return statusStr;
	}

	public boolean isSiteUserAdded(String mobileNumber) {
		boolean status = false;
		UserEntity user = userDAO.findByMobileNoAndRole(mobileNumber, 3);
		if (user.getUserId() != null) {
			status = true;
		}
		return status;
	}

	public void createTrailSiteUserBySiteCode(User userModel, String siteCode, String qualification, String regNumber)
			throws IOException, ParseException {
		try {
			final UserSecurityEntity securityEntity = new UserSecurityEntity();
			securityEntity.setStatus("Active");
			UserEntity userEntity = new UserEntity();
			securityEntity.setLoginId(userModel.getMobileNo());
			securityEntity.setPassword(userModel.getPassword());
			if (userModel.getRoleName().equals("Investigator")) {
				securityEntity.setType("INVESTIGATOR");
				userEntity.setRole(3);
			} else if (userModel.getRoleName().equals("Co-Investigator")) {
				securityEntity.setType("COINVESTIGATOR");
				userEntity.setRole(4);
			} else if (userModel.getRoleName().equals("Coordinator")) {
				securityEntity.setType("COORDINATOR");
				userEntity.setRole(5);
			}
			securityEntity.setCreatedDate(Calendar.getInstance().getTime());
			userEntity.setSecurity(securityEntity);
			userEntity.setFullName(userModel.getFullName());
			userEntity.setEmailId(userModel.getEmailId());
			userEntity.setMobileNo(userModel.getMobileNo());
			DisplayPictureEntity displayPictureEntity = displayPictureDAO.findDPImage(1);
			userEntity.setDisplayPicture(displayPictureEntity);
			userEntity.setStatus("Active");
			userDAO.persist(userEntity);

			UserEntity user = userDAO.findByMobileNoAndRole(userModel.getMobileNo(), userEntity.getRole());
			TrailSiteEntity siteEntNew = trailSiteDAO.findBySiteCode(siteCode);
			SiteUsersEntity siteUser = new SiteUsersEntity();
			siteUser.setSiteId(siteEntNew.getId());
			siteUser.setUserId(user.getUserId());
			siteUser.setQualification(qualification);
			siteUser.setRegNumber(regNumber);
			siteUserDAO.persist(siteUser);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.print(userModel.getMobileNo() + "-" + siteCode);
		}
	}

	public StudyAdminReport getStudyAdminReport() {
		StudyAdminReport adminReport = new StudyAdminReport();

		int masterSiteCount = 0;
		int initiatedSiteCount = 0;
		int patientCount = 0;
		int submittedCount = 0;
		int approvedCount = 0;
		int verifiedCount = 0;
		int hisSourceDocCount = 0;
		int invSourceDocCount = 0;
		int noSourceDocCount = 0;

		masterSiteCount = sunTrailSiteDAO.findAll().size();
		initiatedSiteCount = trailSiteDAO.findAll().size();
		patientCount = studyPatientsDAO.findByStatusWeb().size();
		submittedCount = studyPatientsDAO.findByStatus("SUBMITTED").size();
		approvedCount = studyPatientsDAO.findByStatus("APPROVED").size();
		hisSourceDocCount = sourceDocumentDAO.findDistinctData("History").size();
		invSourceDocCount = sourceDocumentDAO.findDistinctData("Investigation").size();
		int totalPatientCount = submittedCount + approvedCount;
		noSourceDocCount = totalPatientCount - hisSourceDocCount - invSourceDocCount;

		adminReport.setMasterSiteCount(masterSiteCount);
		adminReport.setInitiatedSiteCount(initiatedSiteCount);
		adminReport.setPatientCount(patientCount);
		adminReport.setSubmittedCount(submittedCount);
		adminReport.setApprovedCount(approvedCount);
		adminReport.setVerifiedCount(verifiedCount);
		adminReport.setHisSourceDocCount(hisSourceDocCount);
		adminReport.setInvSourceDocCount(invSourceDocCount);
		adminReport.setNoSourceDocCount(noSourceDocCount);

		return adminReport;
	}

}
