package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ag implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11876a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ List c;
    public final /* synthetic */ m d;

    public ag(m mVar, String str, Map map, List list) {
        this.d = mVar;
        this.f11876a = str;
        this.b = map;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        boolean d;
        JSONObject f;
        Configuration configuration2;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            configuration = this.d.f;
            if (TextUtils.isEmpty(configuration.getAdEventAppId())) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{44, 13, 0, 49, 65, 80, 2, 14, 123, 93, 71}, "ccee31"), ijiami_1011.s.s.s.d(new byte[]{80, 84, 35, Ascii.DC2, 87, 92, Ascii.NAK, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 126, 2, 17, 89, Ascii.NAK, 68, 92, 71, 13, 9, Ascii.RS, 96, 91, 3, 80, 67, 3, 68, 81, 93, 15, 3, 91, 87, 66, Ascii.DC4, 84, Ascii.FS, 3, Ascii.DC2, 87, 92, Ascii.NAK, 69, 92, 81, 90, 3, 11}, "10fd22") + this.f11876a);
                return;
            }
            d = this.d.d(this.f11876a);
            if (d) {
                return;
            }
            JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.b, true);
            JSONArray a3 = com.xiaomi.onetrack.util.r.a(this.c);
            f = this.d.f(this.f11876a);
            String str = this.f11876a;
            configuration2 = this.d.f;
            iEventHook = this.d.h;
            vVar = this.d.i;
            z = this.d.j;
            String a4 = h.a(str, a2, configuration2, iEventHook, f, vVar, a3, z);
            jVar = this.d.b;
            jVar.a(this.f11876a, a4);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{122, 86, 86, 102, 65, 81, 2, 14, 123, 93, 71}, "583230"), ijiami_1011.s.s.s.d(new byte[]{65, 67, 81, 86, 15, 69, 12, 4, 66, 16, 82, Ascii.DC4, 71, 94, 66, 15, 68}, "5105de") + e.toString());
        }
    }
}
