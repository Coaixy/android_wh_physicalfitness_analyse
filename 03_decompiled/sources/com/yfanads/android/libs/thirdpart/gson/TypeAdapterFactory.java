package com.yfanads.android.libs.thirdpart.gson;

import com.yfanads.android.libs.thirdpart.gson.reflect.TypeToken;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface TypeAdapterFactory {
    <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken);
}
