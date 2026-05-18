package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.AesDecrypt;
import com.igexin.push.g.s;
import java.io.UnsupportedEncodingException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final AesDecrypt f5257a;

    public k(Context context, String str) {
        this.f5257a = !TextUtils.isEmpty(a(context, str)) ? new h(context, str) : new g(context, str);
    }

    private String a(Context context, String str) {
        String a2 = l.a(context, str, "agc_plugin_", "crypto");
        if (a2 == null) {
            return null;
        }
        try {
            return new String(Hex.decodeHexString(a2), s.b);
        } catch (UnsupportedEncodingException | IllegalArgumentException e) {
            Log.e("ReaderStrategy", "UnsupportedEncodingException" + e.getMessage());
            return null;
        }
    }

    public String a(String str, String str2) {
        return this.f5257a.decrypt(str, str2);
    }
}
