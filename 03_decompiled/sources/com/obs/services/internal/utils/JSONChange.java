package com.obs.services.internal.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.obs.services.internal.ServiceException;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class JSONChange {

    public static class MyObjectMapper extends ObjectMapper {
        private static final long serialVersionUID = 4563671462132723274L;

        public MyObjectMapper() {
            configure(MapperFeature.AUTO_DETECT_FIELDS, true);
            configure(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES, false);
            DeserializationFeature deserializationFeature = DeserializationFeature.READ_ENUMS_USING_TO_STRING;
            configure(deserializationFeature, true);
            configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            configure(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES, false);
            configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true);
            configure(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL, true);
            configure(deserializationFeature, true);
            configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
            JsonInclude.Include include = JsonInclude.Include.ALWAYS;
            JsonInclude.Include include2 = JsonInclude.Include.NON_NULL;
            setDefaultPropertyInclusion(JsonInclude.Value.construct(include, include2));
            configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
            configure(SerializationFeature.WRITE_ENUMS_USING_TO_STRING, true);
            JsonInclude.Include include3 = JsonInclude.Include.NON_EMPTY;
            setSerializationInclusion(include3);
            configure(SerializationFeature.FLUSH_AFTER_WRITE_VALUE, true);
            enable(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN);
            setSerializationInclusion(include3);
            setSerializationInclusion(include2);
            configure(SerializationFeature.INDENT_OUTPUT, false);
        }
    }

    public static class ObjectMapperUtil {

        public static class ObjectMapperUtilInstance {
            private static final MyObjectMapper MAPPER = new MyObjectMapper();

            private ObjectMapperUtilInstance() {
            }
        }

        private ObjectMapperUtil() {
        }

        public static MyObjectMapper getInstance() {
            return ObjectMapperUtilInstance.MAPPER;
        }
    }

    public static Object jsonToObj(Object obj, String str) throws ServiceException {
        try {
            return ObjectMapperUtil.getInstance().readValue(str, obj.getClass());
        } catch (JsonParseException e) {
            throw new ServiceException(" conversion JSON failed ", e);
        } catch (JsonMappingException e2) {
            throw new ServiceException(" conversion JSON failed", e2);
        } catch (IOException e3) {
            throw new ServiceException(" conversion JSON failed", e3);
        }
    }

    public static String objToJson(Object obj) throws ServiceException {
        try {
            return ObjectMapperUtil.getInstance().writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new ServiceException("conversion JSON failed", e);
        }
    }
}
