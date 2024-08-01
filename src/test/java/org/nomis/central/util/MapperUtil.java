package org.nomis.central.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * MapperUtil - serializing and deserializing objects
 *
 */
public class MapperUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /*public static Product deserializeProduct(String json) throws JsonProcessingException {
        return objectMapper.readValue(json, Product.class);
    }*/
}