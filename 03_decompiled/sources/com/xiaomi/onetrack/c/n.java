package com.xiaomi.onetrack.c;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.api.ar;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11945a;
    public final /* synthetic */ l b;

    public n(l lVar, String str) {
        this.b = lVar;
        this.f11945a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            List<JSONObject> b = l.b(this.f11945a);
            if (b != null && b.size() > 0) {
                for (JSONObject jSONObject : b) {
                    ar.a().a(this.f11945a, jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{87, 69, 0, 15, Ascii.ETB, 124, 0, 8, 87}, "23eac2")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{81, 4, 67, 83}, "5e72ea")));
                }
            }
            this.b.a(this.f11945a);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{49, 79, 16, 69, 87, 90, 40, 8, 66, 115, 86, 5, 10, 83, 46, 80, 92, 86, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "b6c127"), ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 70, 85, 7, 83, 53, Ascii.CAN, Ascii.SYN, 70, 85, 90, 47, 14, 68, 119, 5, 91, 14, 4, 69, 87, 70, 82, 8, Ascii.ETB, Ascii.DC4, 81, Ascii.SYN, 74, 9, 19, 95, Ascii.DC2}, "c44d8f") + e.toString());
        }
    }
}
