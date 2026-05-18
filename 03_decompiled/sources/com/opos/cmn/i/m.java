package com.opos.cmn.i;

import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m {
    public static final String a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, "");
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("", "", e);
            return null;
        }
    }
}
