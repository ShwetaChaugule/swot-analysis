package com.swotanalysis.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SwotService
{
    public String addDescription(List<String> strengths, List<String> threats)
    {
        if ((!strengths.isEmpty() && strengths.size() <= 2) && (!threats.isEmpty() && threats.size() <=2))
        {
            return "Use strength '" + strengths.get(0) + "' to tackle threat '" + threats.get(0) + "'";
        }
        else
        {
            return "Not enough data to generate a suggestion.";
        }
    }
}
