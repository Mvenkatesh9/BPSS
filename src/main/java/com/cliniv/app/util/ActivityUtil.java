package com.cliniv.app.util;

import java.util.HashMap;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ActivityUtil {

	private static Map<String, Integer> scoreMap = new HashMap<String, Integer>();

	static
	{
		scoreMap.put("DN", 3);
		scoreMap.put("DA", 5);
		scoreMap.put("DNF",5);
		scoreMap.put("DS", 5);
		scoreMap.put("DAC", 6);
	}

	public static Integer getScore(String key)
	{
		return scoreMap.get(key);
	}


}
