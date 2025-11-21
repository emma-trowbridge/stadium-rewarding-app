package com.itc475.stadiumrewardingapp.config;

import com.itc475.stadiumrewardingapp.model.PreferenceSummary;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties
public class PreferencesConfig {
    private List<PreferenceSummary> stands;

    public List<PreferenceSummary> getStands() {
        return stands;
    }

    public void setStands(List<PreferenceSummary> stands) {
        this.stands = stands;
    }
}
