package com.zjwh.android_wh_physicalfitness.adapter;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DoubleTypeAdapter implements JsonSerializer<Double> {
    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(Double d, Type type, JsonSerializationContext context) {
        Locale locale = Locale.getDefault();
        Locale.setDefault(Locale.US);
        JsonPrimitive jsonPrimitive = new JsonPrimitive(new DecimalFormat("##0.000000").format(d));
        Locale.setDefault(locale);
        return jsonPrimitive;
    }
}
