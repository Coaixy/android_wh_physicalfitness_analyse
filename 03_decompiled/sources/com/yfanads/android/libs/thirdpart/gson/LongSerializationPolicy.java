package com.yfanads.android.libs.thirdpart.gson;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.yfanads.android.libs.thirdpart.gson.LongSerializationPolicy.1
        @Override // com.yfanads.android.libs.thirdpart.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return l == null ? JsonNull.INSTANCE : new JsonPrimitive(l);
        }
    },
    STRING { // from class: com.yfanads.android.libs.thirdpart.gson.LongSerializationPolicy.2
        @Override // com.yfanads.android.libs.thirdpart.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return l == null ? JsonNull.INSTANCE : new JsonPrimitive(l.toString());
        }
    };

    public abstract JsonElement serialize(Long l);
}
