package com.icici.spring.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONUtils {

	public static final Logger logger = LoggerFactory.getLogger(JSONUtils.class);
	
    static ObjectMapper mapper = new ObjectMapper();

    public static String toJSON(Object o) {
        String result = "";
        if (o != null) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                mapper.writeValue(out, o);
            } catch (JsonGenerationException e) {
                e.printStackTrace();
            } catch (JsonMappingException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                result = out.toString("UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public static <t> t parseJSON(String jsonString, Class<t> beanClass)
            throws JsonParseException, JsonMappingException, IOException {
        return mapper.readValue(jsonString, beanClass);
    }

    public static <t> t parseJSONData(String jsonString, Class<t> beanClass)
            throws JsonParseException, JsonMappingException, IOException {
        return mapper.readValue(jsonString, beanClass);
    }
}
