package com.cliniv.app.controller.web;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.cliniv.app.model.Role;
import com.cliniv.app.model.UserSecurityContext;
import com.cliniv.app.service.MasterDataService;
import com.cliniv.app.service.UserService;

@Controller
@RequestMapping("/web/auth")
public class LoginController {

	@Autowired
	UserService userService;

	@Autowired
	MasterDataService masterDataService;

	protected static Logger logger = Logger.getLogger("controller");

	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public ModelAndView getLoginPage(@RequestParam(value="error", required=false) boolean error, ModelMap model) {
		logger.debug("Received request to show login page");
		ModelAndView mnv = new ModelAndView();
        System.out.println("Received request to show login page");
		if (error == true) {
			// Assign an error message
			mnv.addObject("error", "You have entered an invalid username or password!");
		}
		else
		{
			mnv.addObject("error", "");
		}
		// This will resolve to /WEB-INF/view/loginpage.jsp
		mnv.addObject("url", "./support");
		mnv.addObject("url_name","Support");
	   	mnv.setViewName("/web/auth/loginpage");
		return mnv;
	}

    @RequestMapping(value = "/common", method = RequestMethod.GET)
    public String getCommonPage(HttpServletRequest request) {
    	System.out.println("Received request to show common page");
    	UserSecurityContext context = null;
    	String page = "";
        if(SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof UserSecurityContext)
        {
        	boolean isAdmin = false;
        
        	context = (UserSecurityContext)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        	if(context != null)
        	{
        		for(Role role : context.getAuthorities())
        		{
        			if("ROLE_ADMIN".equalsIgnoreCase(role.getName())){
        				isAdmin = true;
					}        			
        		}
        	}
        	request.getSession().setAttribute("UserSecuritId", context.getUserSecurityId());
        	if(isAdmin){
        		page = "redirect:/web/admin/users";
        	}
        
        }

    	return page;
	}

}
