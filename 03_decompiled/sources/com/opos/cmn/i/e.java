package com.opos.cmn.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {
    public static String a() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("DeviceUtils", "", (Throwable) e);
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getUserAgent=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("DeviceUtils", sb.toString());
        return str;
    }
}
