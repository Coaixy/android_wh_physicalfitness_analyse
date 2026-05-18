package com.zjwh.android_wh_physicalfitness.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GsonUtil {
    private static Gson gson = new Gson();
    private static Gson gsonSerializeNulls;

    private GsonUtil() {
    }

    public static String GsonString(Object object) {
        Gson gson2 = gson;
        return gson2 != null ? gson2.toJson(object) : "";
    }

    public static <T> T GsonToBean(String str, Class<T> cls) {
        Gson gson2 = gson;
        if (gson2 != null) {
            return (T) gson2.fromJson(str, (Class) cls);
        }
        return null;
    }

    public static <T> List<T> GsonToList(String gsonString, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<JsonElement> it = new JsonParser().parse(gsonString).getAsJsonArray().iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                Gson gson2 = gson;
                if (gson2 != null) {
                    arrayList.add(gson2.fromJson(next, (Class) cls));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static <T> List<Map<String, T>> GsonToListMaps(String gsonString) {
        Gson gson2 = gson;
        if (gson2 != null) {
            return (List) gson2.fromJson(gsonString, new TypeToken<List<Map<String, T>>>() { // from class: com.zjwh.android_wh_physicalfitness.utils.GsonUtil.2
            }.getType());
        }
        return null;
    }

    public static Map<String, Object> ObjToMaps(Object obj) throws IllegalAccessException {
        if (obj == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            hashMap.put(field.getName(), field.get(obj));
        }
        return hashMap;
    }

    public static Gson getInstance() {
        if (gson == null) {
            gson = new Gson();
        }
        return gson;
    }

    public static Gson getSerializeNullsInstance() {
        if (gsonSerializeNulls == null) {
            gsonSerializeNulls = new GsonBuilder().serializeNulls().create();
        }
        return gsonSerializeNulls;
    }

    public static <T> List<T> gsonList(String gsonString, Class<T> cls) {
        return (List) gson.fromJson(gsonString, new TypeToken<List<T>>() { // from class: com.zjwh.android_wh_physicalfitness.utils.GsonUtil.1
        }.getType());
    }
}
