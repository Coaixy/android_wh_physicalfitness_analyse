package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class n3 {

    /* renamed from: a, reason: collision with root package name */
    public String f6809a;
    public String b;
    public String c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;

    public n3(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7) {
        this.f6809a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{71, Ascii.SYN, 42, 2}, "2fcf42"), this.f6809a);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 15}, "bae4f3"), this.b);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{85, 67, 93}, "4535a1"), this.c);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{87, 67, 6}, "65eb8f"), this.d);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{81, 14, 4, 10, 10, 80, 13}, "2fedd5"), this.e);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{3, 92, 16, 94, Ascii.ETB, Ascii.FS, 49, 4, 81, 91, 86, 1, 3, 124, 5, 90, 6}, "f2d7ce"), this.f);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{82, 19, 72, 124, 7, 8, 4}, "3c82fe"), this.g);
            jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{2, Ascii.NAK, Ascii.SYN, 40, 90, 90, 15}, "cefa95"), this.h);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
