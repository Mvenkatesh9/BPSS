
package com.cliniv.app.controller.web;

import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import com.cliniv.app.dao.AWSImagesDAO;
import com.cliniv.app.dao.UserDAO;
import com.cliniv.app.entity.UserEntity;
import com.cliniv.app.service.UserService;
import com.cliniv.app.util.ClinivException;


@Controller
@RequestMapping("/web/admin")
public class AdminDashboardController {
	
	@Autowired
	AWSImagesDAO dispictureDAO;	
	@Autowired
	UserDAO userDAO;	
	@Autowired
	UserService userService;	
	
	
	protected static Logger logger = Logger.getLogger("controller");
	
    @RequestMapping(value = "/dashboard", method = RequestMethod.GET)
    public ModelAndView getAdminDashboardPage(HttpServletRequest request) {
    	logger.debug("Received request to show admin page");
    	ModelAndView mnv = new ModelAndView();
    	String userSecuritId = request.getSession().getAttribute("username").toString();
    	System.out.println(userSecuritId);
      	 mnv.addObject("name",userDAO.findByUsername(userSecuritId));
      	 mnv.setViewName("/web/admin/dashboard");    	 
      	 return mnv;
	}
	@RequestMapping(value = "/changePassword", method = RequestMethod.GET)
	public ModelAndView forgotPasswordByCompanyId(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("username").toString();
			UserEntity userEnt = userDAO.findByUsername(userSecuritId);
	      	 mnv.addObject("name",userDAO.findByUsername(userSecuritId));
			mnv.addObject("email",userEnt.getEmail());
			mnv.setViewName("/web/admin/changePassword");    	 
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/updatePassword", method = RequestMethod.POST)
	public ModelAndView updatePassword(Model model, @RequestParam("email") String email, @RequestParam("newPassword") String newPassword,
			@RequestParam("confirmPassword") String confirmPassword) throws ClinivException {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		//userService.updatePassword(email, newPassword);
		
		mnv.setViewName("redirect:/web/admin/dashboard");  
		return mnv;

	}
//	@RequestMapping(value = "/createDocument", method = RequestMethod.POST)
//	public ModelAndView createDocument(
//			@RequestParam("userId") String studyId,
//			@RequestParam("title") String documentTitle,
//			@RequestParam("reqDate") String reqDate,
//			@RequestParam("file") MultipartFile file,
//			HttpServletRequest request, Model model) {
//		ModelAndView mnv = new ModelAndView();
//		if (request.getSession().getAttribute("UserSecuritId") != null) {
//			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
//			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
//			mnv.addObject("FirstName",userEnt.getFirstName());
//			mnv.addObject("LastName",userEnt.getLastName());
//			mnv.addObject("startDate","");
//			mnv.addObject("endDate","");
//			if (userEnt != null) {
//					try {
//						SignatureModel signDocModel = new SignatureModel();
//						signDocModel.setDocTitle(documentTitle);
//						signDocModel.setUserId(studyId);
//						signDocModel.setReqDate(reqDate);
//						model.addAttribute("file",file);
//						userService.createNewDocSign(signDocModel, model);
//					}
//					catch(Exception e) {
//						e.printStackTrace();
//					}
//			}
//			mnv.setViewName("redirect:/web/admin/signatures"); 
//		}
//		else {
//			mnv.addObject("url", "./support");
//			mnv.addObject("url_name","Support");
//			mnv.setViewName("/web/auth/loginpage"); 
//		}
//		return mnv;
//	}

	@RequestMapping(value = "/users", method = RequestMethod.GET)
	public ModelAndView getAllUsers(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		System.out.print("TestN" + request.getSession().getAttribute("UserSecuritId"));
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			model.addAttribute("userList", userService.findAllUsers());
			mnv.setViewName("/web/admin/users");  	 
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
}
