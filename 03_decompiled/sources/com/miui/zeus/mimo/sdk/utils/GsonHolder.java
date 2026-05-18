package com.miui.zeus.mimo.sdk.utils;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GsonHolder {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Gson f6904a;

    public static class IntegerDeserializer implements JsonDeserializer<Integer> {
        public Integer a(JsonElement jsonElement) {
            int i = 0;
            try {
                return jsonElement.isJsonPrimitive() ? Integer.valueOf(jsonElement.getAsInt()) : i;
            } catch (Exception unused) {
                return i;
            }
        }

        @Override // com.google.gson.JsonDeserializer
        public /* bridge */ /* synthetic */ Integer deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return a(jsonElement);
        }
    }
}
