package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11912a;
    public final /* synthetic */ m b;

    public v(m mVar, boolean z) {
        this.b = mVar;
        this.f11912a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar;
        try {
            String z = com.xiaomi.onetrack.util.aa.z();
            if (TextUtils.isEmpty(z)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(z);
            JSONObject put = jSONObject.optJSONObject(ijiami_1011.s.s.s.d(new byte[]{117}, "75d036")).put(ijiami_1011.s.s.s.d(new byte[]{81, 73, 72, 103, 7, 95, 5}, "0988b1"), this.f11912a);
            jVar = this.b.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{10, 92, 92, Ascii.SYN, 75, 4, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "e29b9e"), jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{39}, "eff04b"), put).toString());
            if (com.xiaomi.onetrack.util.p.f12021a) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{45, 91, 85, 108, 70, 7, 2, 14, 123, 93, 71}, "b5084f"), ijiami_1011.s.s.s.d(new byte[]{69, 71, 2, 91, 91, 102, 0, 2, 87, 117, 89, 2, 112, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 87}, "15c806"));
            }
            com.xiaomi.onetrack.util.aa.i("");
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{119, 90, 3, 96, 65, 86, 2, 14, 123, 93, 71}, "84f437"), ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 70, 84, 90, 95, 101, 0, 2, 87, 117, 89, 2, 117, 65, 65, 86, Ascii.DC4, 80, 19, Ascii.ETB, 93, 66, 13}, "445945") + e.toString());
        }
    }
}
