package com.itc475.stadiumrewardingapp.controller;

import com.itc475.stadiumrewardingapp.config.PreferencesConfig;
import com.itc475.stadiumrewardingapp.model.PreferenceSummary;
import com.itc475.stadiumrewardingapp.model.RewardResult;
import com.itc475.stadiumrewardingapp.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@Controller
public class PreferenceController {

    @Autowired
    private PreferencesConfig preferences;

    @Autowired
    private RewardService rewardService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/preference-summary")
    public String showPreferenceSummary(Model model) {
        List<PreferenceSummary> stands = preferences.getStands();
        stands.forEach(PreferenceSummary::computeEstimatedEarnings);
        model.addAttribute("stands", stands);
        return "preference_summary";
    }

    @PostMapping("/preference-gathering/add")
    public String addPreference(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String occupation,
            @RequestParam String preferredStand,
            @RequestParam String reservationTime,
            Model model) {

        String sql = """
            INSERT INTO fan_preferences 
            (first_name, last_name, email, phone, occupation, preferred_stand, reservation_time)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
        jdbcTemplate.update(sql, firstName, lastName, email, phone, occupation, preferredStand, reservationTime);
        System.out.println("Added new preference for: " + firstName + " " + lastName);
        return "redirect:/preference-summary";
    }

    @PostMapping("/preference-gathering/import")
    public String importPreferences(@RequestParam("jsonFile") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            System.out.println("No file selected.");
        } else {
            System.out.println("Imported file: " + file.getOriginalFilename());
        }
        return "redirect:/preference-summary";
    }

    @PostMapping("/preference-gathering/append")
    public String appendPreferences(@RequestParam("jsonFile") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            System.out.println("Append failed: No file selected.");
        } else {
            System.out.println("Appended preferences from file: " + file.getOriginalFilename());
        }
        return "redirect:/preference-summary";
    }

    @PostMapping("/reward")
    public String rewardProcess(Model model) {
        String sql = """
            SELECT first_name, last_name, email, phone, occupation, preferred_stand
            FROM fan_preferences
            WHERE preferred_stand = 'NORTH'
            """;
        List<Map<String, Object>> dbFans = jdbcTemplate.queryForList(sql);

        List<Map<String, String>> northFans = new ArrayList<>();
        for (Map<String, Object> row : dbFans) {
            northFans.add(Map.of(
                    "firstName", row.get("first_name").toString(),
                    "lastName", row.get("last_name").toString(),
                    "email", row.get("email").toString(),
                    "phone", row.get("phone").toString(),
                    "occupation", row.get("occupation").toString(),
                    "preferredStand", row.get("preferred_stand").toString()
            ));
        }

        List<RewardResult> winners = rewardService.runNorthStandWeightedRandomization(northFans);
        model.addAttribute("winners", winners);
        return "reward_page";
    }
}
