package com.itc475.stadiumrewardingapp.service;

import com.itc475.stadiumrewardingapp.model.RewardResult;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RewardService {

    public List<RewardResult> runNorthStandWeightedRandomization(List<Map<String, String>> fans) {
        List<RewardResult> results = new ArrayList<>();
        List<String> seats = Arrays.asList("N601", "N602", "N603", "N604", "N605");
        Random random = new Random();
        List<Map<String, String>> pool = new ArrayList<>(fans);
        int maxSeats = Math.min(seats.size(), pool.size());

        for (int i = 0; i < maxSeats; i++) {
            double totalWeight = 0.0;
            for (Map<String, String> fan : pool) {
                totalWeight += fan.get("occupation").equalsIgnoreCase("MLT") ? 0.8 : 0.2;
            }

            double randomValue = random.nextDouble() * totalWeight;
            double cumulative = 0.0;

            Iterator<Map<String, String>> iterator = pool.iterator();
            while (iterator.hasNext()) {
                Map<String, String> fan = iterator.next();
                cumulative += fan.get("occupation").equalsIgnoreCase("MLT") ? 0.8 : 0.2;
                if (randomValue <= cumulative) {
                    results.add(new RewardResult(
                        fan.get("firstName"),
                        fan.get("lastName"),
                        fan.get("email"),
                        fan.get("phone"),
                        fan.get("preferredStand"),
                        seats.get(i)
                    ));
                    iterator.remove();
                    break;
                }
            }
        }
        return results;
    }
}
