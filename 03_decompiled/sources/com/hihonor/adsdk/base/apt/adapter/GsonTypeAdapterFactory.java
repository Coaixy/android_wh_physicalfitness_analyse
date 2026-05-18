package com.hihonor.adsdk.base.apt.adapter;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.hihonor.adsdk.base.bean.Address;
import com.hihonor.adsdk.base.net.request.AdUnit;
import com.hihonor.adsdk.base.net.request.BaseRequest;
import com.hihonor.adsdk.base.net.request.DeviceData;
import com.hihonor.adsdk.base.net.request.MediaData;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class GsonTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (rawType == Address.class) {
            return new b(gson);
        }
        if (rawType == AdUnit.class) {
            return new a(gson);
        }
        if (rawType == MediaData.class) {
            return new e(gson);
        }
        if (rawType == DeviceData.class) {
            return new d(gson);
        }
        if (rawType == BaseRequest.class) {
            return new c(gson);
        }
        return null;
    }
}
