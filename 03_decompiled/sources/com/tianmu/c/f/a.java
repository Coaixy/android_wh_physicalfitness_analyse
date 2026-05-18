package com.tianmu.c.f;

import android.text.TextUtils;
import android.util.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public String a(String str) {
        try {
            return !TextUtils.isEmpty(str) ? new String(Base64.decode(str, 2), "UTF-8") : "";
        } catch (Exception unused) {
            return "";
        }
    }
}
