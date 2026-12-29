package com.company.portal.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

/**
 * State -> cities lookup.
 * LinkedHashMap gives O(1) lookup and keeps states in the order added (alphabetical).
 */
@Service
public class LocationService {

    private final Map<String, List<String>> cities = new LinkedHashMap<String, List<String>>();

    public LocationService() {
        add("Andhra Pradesh", "Guntur", "Tirupati", "Vijayawada", "Visakhapatnam");
        add("Arunachal Pradesh", "Itanagar", "Naharlagun", "Pasighat");
        add("Assam", "Dibrugarh", "Guwahati", "Jorhat", "Silchar");
        add("Bihar", "Bhagalpur", "Gaya", "Muzaffarpur", "Patna");
        add("Chandigarh", "Chandigarh");
        add("Chhattisgarh", "Bhilai", "Bilaspur", "Raipur");
        add("Delhi", "Delhi", "New Delhi");
        add("Goa", "Margao", "Panaji", "Vasco da Gama");
        add("Gujarat", "Ahmedabad", "Rajkot", "Surat", "Vadodara");
        add("Haryana", "Faridabad", "Gurugram", "Hisar", "Panipat");
        add("Himachal Pradesh", "Dharamshala", "Mandi", "Shimla", "Solan");
        add("Jammu and Kashmir", "Anantnag", "Jammu", "Srinagar");
        add("Jharkhand", "Bokaro", "Dhanbad", "Jamshedpur", "Ranchi");
        add("Karnataka", "Bengaluru", "Hubballi", "Mangaluru", "Mysuru");
        add("Kerala", "Kochi", "Kozhikode", "Thiruvananthapuram", "Thrissur");
        add("Ladakh", "Kargil", "Leh");
        add("Madhya Pradesh", "Bhopal", "Gwalior", "Indore", "Jabalpur");
        add("Maharashtra", "Mumbai", "Nagpur", "Nashik", "Pune");
        add("Manipur", "Churachandpur", "Imphal");
        add("Meghalaya", "Shillong", "Tura");
        add("Mizoram", "Aizawl", "Lunglei");
        add("Nagaland", "Dimapur", "Kohima");
        add("Odisha", "Bhubaneswar", "Cuttack", "Rourkela", "Sambalpur");
        add("Puducherry", "Karaikal", "Puducherry");
        add("Punjab", "Amritsar", "Jalandhar", "Ludhiana", "Patiala");
        add("Rajasthan", "Jaipur", "Jodhpur", "Kota", "Udaipur");
        add("Sikkim", "Gangtok", "Namchi");
        add("Tamil Nadu", "Chennai", "Coimbatore", "Madurai", "Tiruchirappalli");
        add("Telangana", "Hyderabad", "Karimnagar", "Nizamabad", "Warangal");
        add("Tripura", "Agartala", "Udaipur");
        add("Uttar Pradesh", "Agra", "Kanpur", "Lucknow", "Noida", "Prayagraj", "Varanasi");
        add("Uttarakhand", "Dehradun", "Haldwani", "Haridwar", "Roorkee");
        add("West Bengal", "Asansol", "Durgapur", "Kolkata", "Siliguri");
    }

    private void add(String state, String... names) {
        cities.put(state, Collections.unmodifiableList(Arrays.asList(names)));
    }

    public List<String> getStates() {
        return new ArrayList<String>(cities.keySet());
    }

    public List<String> getCities(String state) {
        List<String> list = cities.get(state);
        return list == null ? Collections.<String>emptyList() : list;
    }
}
