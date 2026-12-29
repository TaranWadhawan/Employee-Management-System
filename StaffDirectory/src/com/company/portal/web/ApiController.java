package com.company.portal.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.company.portal.service.LocationService;
import com.company.portal.service.UserService;

/** Small JSON endpoints used by the registration page. */
@Controller
public class ApiController {

    private static final String JSON = "application/json;charset=UTF-8";

    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locations;

    @ResponseBody
    @RequestMapping(value = "/api/cities", method = RequestMethod.GET, produces = JSON)
    public String cities(@RequestParam("state") String state) {
        // Values come only from our own constant list, so no escaping is needed.
        List<String> list = locations.getCities(state);
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            json.append(i == 0 ? "\"" : ",\"").append(list.get(i)).append('"');
        }
        return json.append(']').toString();
    }

    @ResponseBody
    @RequestMapping(value = "/api/login-available", method = RequestMethod.GET, produces = JSON)
    public String loginAvailable(@RequestParam("loginId") String loginId) {
        return "{\"available\":" + !userService.isLoginIdTaken(loginId) + "}";
    }
}
