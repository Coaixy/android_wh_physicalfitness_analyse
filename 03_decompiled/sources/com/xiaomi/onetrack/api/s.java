package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11909a;

    public s(m mVar) {
        this.f11909a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject f;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            if (com.xiaomi.onetrack.util.ac.d(com.xiaomi.onetrack.util.aa.t())) {
                return;
            }
            com.xiaomi.onetrack.util.aa.m(System.currentTimeMillis());
            f = this.f11909a.f(ijiami_1011.s.s.s.d(new byte[]{9, 88, 0, 70, 71, 4, 2, 14, 109, 84, 86, 19}, "f6e25e"));
            configuration = this.f11909a.f;
            iEventHook = this.f11909a.h;
            vVar = this.f11909a.i;
            z = this.f11909a.j;
            String a2 = h.a(configuration, iEventHook, f, vVar, z);
            jVar = this.f11909a.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{88, 92, 83, Ascii.SYN, 68, 83, 2, 14, 109, 84, 86, 19}, "726b62"), a2);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{118, 13, 93, 53, 71, 82, 2, 14, 123, 93, 71}, "9c8a53"), ijiami_1011.s.s.s.d(new byte[]{68, 74, 86, 85, 8, 112, 0, 16, Ascii.DC2, 85, 69, Ascii.DC4, 95, 74, Ascii.ETB, Ascii.SYN, 6, 14}, "0876c4") + e.toString());
        }
    }
}
