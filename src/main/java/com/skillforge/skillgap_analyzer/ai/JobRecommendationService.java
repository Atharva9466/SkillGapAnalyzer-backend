package com.skillforge.skillgap_analyzer.ai;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JobRecommendationService {

    public List<Map<String, Object>> recommendJobs(
            List<String> userSkills
    ) {

        List<Map<String, Object>> result = new ArrayList<>();

        for (String role : JobRoleData.ROLE_SKILLS.keySet()) {

            List<String> required = JobRoleData.ROLE_SKILLS.get(role);

            int matched = 0;
            List<String> missing = new ArrayList<>();

            for (String skill : required) {
                if (userSkills.contains(skill)) {
                    matched++;
                } else {
                    missing.add(skill);
                }
            }

            int percent = (int) (((double) matched / required.size()) * 100);

            Map<String, Object> data = new HashMap<>();
            data.put("role", role);
            data.put("matchPercent", percent);
            data.put("missingSkills", missing);

            result.add(data);
        }

        // Sort by best match
        result.sort(
            (a, b) -> (int) b.get("matchPercent")
                     - (int) a.get("matchPercent")
        );

        return result;
    }
}