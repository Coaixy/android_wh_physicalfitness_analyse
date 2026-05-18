package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b<T> {
    private T aQj;
    private T aQk;
    private String mKey;

    public b(String str, T t) {
        this(str, t, t);
    }

    public static String eh(String str) {
        return !TextUtils.isEmpty(str) ? com.kwad.sdk.core.a.c.encodeKsSdk(str) : str;
    }

    public static String getDecodeString(String str) {
        return (TextUtils.isEmpty(str) || !com.kwad.sdk.core.a.c.isEncodeKsSdk(str)) ? str : com.kwad.sdk.core.a.c.decodeKsSdk(str);
    }

    public final T KW() {
        return this.aQj;
    }

    public abstract void a(SharedPreferences sharedPreferences);

    public abstract void b(SharedPreferences.Editor editor);

    public final String getKey() {
        return this.mKey;
    }

    @Nullable
    public T getValue() {
        return this.aQk;
    }

    public abstract void l(JSONObject jSONObject);

    public void setValue(T t) {
        this.aQk = t;
    }

    private b(String str, T t, T t2) {
        this.mKey = str;
        this.aQk = t;
        this.aQj = t2;
        com.kwad.sdk.core.config.b.a(this);
    }
}
