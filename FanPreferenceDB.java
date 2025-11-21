package com.itc475.stadiumrewardingapp;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Map;

@Component
public class FanPreferenceDB {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getNorthFans() {
        String sql = "SELECT first_name, last_name, email, phone, occupation, preferred_stand " +
                     "FROM fan_preferences WHERE preferred_stand = 'NORTH'";
        return jdbcTemplate.queryForList(sql);
    }
}
