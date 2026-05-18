package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.Configuration;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11916a;
    public final /* synthetic */ m b;

    public z(m mVar, String str) {
        this.b = mVar;
        this.f11916a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        Configuration configuration2;
        try {
            configuration = this.b.f;
            String a2 = com.xiaomi.onetrack.util.k.a(com.xiaomi.onetrack.util.r.a(configuration));
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(a2);
            jSONObject.remove(this.f11916a);
            configuration2 = this.b.f;
            com.xiaomi.onetrack.util.k.a(com.xiaomi.onetrack.util.r.a(configuration2), jSONObject.toString());
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{125, 95, 82, 103, Ascii.DC4, 87, 2, 14, 123, 93, 71}, "2173f6"), ijiami_1011.s.s.s.d(new byte[]{68, 83, 94, 87, Ascii.ETB, 85, 34, 10, 95, 93, 88, 8, 102, 68, 92, 72, 4, 66, Ascii.NAK, Ascii.FS, Ascii.DC2, 85, 69, Ascii.DC4, 89, 68, 9}, "6638a0") + e.toString());
        }
    }
}
