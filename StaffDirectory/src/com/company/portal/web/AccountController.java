package com.company.portal.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.company.portal.model.Gender;
import com.company.portal.model.User;
import com.company.portal.service.LocationService;
import com.company.portal.service.LoginThrottle;
import com.company.portal.service.UserService;
import com.company.portal.util.LoginIds;

/** Registration, login and logout. */
@Controller
public class AccountController {

    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locations;

    @Autowired
    private LoginThrottle throttle;

    @Autowired
    private RegistrationValidator validator;

    @InitBinder("form")
    public void allowOnlyFormFields(WebDataBinder binder) {
        binder.setAllowedFields("name", "dateOfBirth", "gender", "address", "state", "city",
                "loginId", "password", "confirmPassword");
    }

    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String showRegister(Model model) {
        model.addAttribute("form", new RegistrationForm());
        return registerView(model, null);
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String register(@ModelAttribute("form") RegistrationForm form, BindingResult result,
                           Model model, RedirectAttributes redirect) {
        validator.validate(form, result);
        if (!result.hasErrors()) {
            try {
                User user = userService.register(form);
                redirect.addFlashAttribute("success", "Account created. Log in to continue.");
                redirect.addFlashAttribute("loginId", user.getLoginId());
                return "redirect:/login";
            } catch (DataIntegrityViolationException e) {
                // Two people submitted the same id at the same moment.
                result.rejectValue("loginId", "taken", "That login id is already taken.");
            }
        }
        return registerView(model, form.getState());
    }

    private String registerView(Model model, String state) {
        model.addAttribute("states", locations.getStates());
        model.addAttribute("cities", locations.getCities(state));
        model.addAttribute("genders", Gender.values());
        return "register";
    }

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String showLogin() {
        return "login";
    }

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String login(@RequestParam(value = "loginId", defaultValue = "") String loginId,
                        @RequestParam(value = "password", defaultValue = "") String password,
                        HttpServletRequest request, Model model) {
        String id = LoginIds.normalise(loginId);
        if (throttle.isLocked(id)) {
            model.addAttribute("loginId", loginId);
            model.addAttribute("error", "Too many wrong attempts. Try again in 5 minutes.");
            return "login";
        }
        User user = userService.authenticate(id, password);
        if (user == null) {
            throttle.failed(id);
            model.addAttribute("loginId", loginId);
            model.addAttribute("error", "Wrong login id or password.");
            return "login";
        }
        throttle.succeeded(id);
        HttpSession session = request.getSession();
        request.changeSessionId(); // prevents session fixation
        session.setAttribute(SessionKeys.USER_ID, user.getId());
        session.setAttribute(SessionKeys.USER_NAME, user.getName());
        return "redirect:/welcome";
    }

    @RequestMapping(value = "/logout", method = RequestMethod.POST)
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?loggedout";
    }
}
