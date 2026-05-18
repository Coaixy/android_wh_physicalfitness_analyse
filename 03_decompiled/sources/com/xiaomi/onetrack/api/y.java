package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11915a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ String c;
    public final /* synthetic */ m d;

    public y(m mVar, String str, Map map, String str2) {
        this.d = mVar;
        this.f11915a = str;
        this.b = map;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean d;
        JSONObject f;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            d = this.d.d(this.f11915a);
            if (d) {
                return;
            }
            JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.b, true);
            f = this.d.f(this.f11915a);
            String str = this.c;
            String str2 = this.f11915a;
            configuration = this.d.f;
            iEventHook = this.d.h;
            vVar = this.d.i;
            z = this.d.j;
            String a3 = h.a(str, str2, a2, configuration, iEventHook, f, vVar, z);
            jVar = this.d.b;
            jVar.a(this.f11915a, a3);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{43, 86, 80, 109, 66, 7, 2, 14, 123, 93, 71}, "d8590f"), ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 70, 2, 2, 83, 66, 11, Ascii.SYN, 93, 94, Ascii.ETB, 3, 19, 70, 12, 19, 2}, "a4ca8b") + e.toString());
        }
    }
}
