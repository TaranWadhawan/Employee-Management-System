package com.company.portal.web;

import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.company.portal.model.User;
import com.company.portal.service.UserService;

/** Pages shown after login. */
@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String home() {
        return "redirect:/welcome";
    }

    @RequestMapping(value = "/welcome", method = RequestMethod.GET)
    public String welcome(HttpSession session, Model model) {
        User current = userService.findById((Long) session.getAttribute(SessionKeys.USER_ID));
        if (current == null) {
            session.invalidate();
            return "redirect:/login?required";
        }
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        model.addAttribute("greeting", hour < 12 ? "Good morning" : hour < 17 ? "Good afternoon" : "Good evening");
        model.addAttribute("currentUser", current);
        model.addAttribute("users", userService.findAll());
        return "welcome";
    }

    @RequestMapping(value = "/database", method = RequestMethod.GET)
    public String database(Model model) {
        List<User> rows = userService.readDatabaseTable();

        Set<String> states = new TreeSet<String>();                   // unique + sorted
        Map<String, Integer> byGender = new TreeMap<String, Integer>(); // gender -> count
        for (User u : rows) {
            states.add(u.getState());
            String key = u.getGender().getLabel();
            Integer count = byGender.get(key);
            byGender.put(key, count == null ? 1 : count + 1);
        }
        model.addAttribute("users", rows);
        model.addAttribute("states", states);
        model.addAttribute("byGender", byGender);
        return "database";
    }
}
