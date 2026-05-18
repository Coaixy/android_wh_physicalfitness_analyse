package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import kotlin.io.encoding.Base64;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ai implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11878a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ long f;
    public final /* synthetic */ m g;

    public ai(m mVar, String str, String str2, String str3, String str4, String str5, long j) {
        this.g = mVar;
        this.f11878a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject f;
        j jVar;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        try {
            f = this.g.f(ijiami_1011.s.s.s.d(new byte[]{10, 89, 86, Ascii.DC2, 70, 87, 2, 14, 109, 82, 66, 1, 58, 69, 86, Ascii.SYN, 91, 68, Ascii.NAK}, "e73f46"));
            jVar = this.g.b;
            String d = ijiami_1011.s.s.s.d(new byte[]{13, 91, 7, 68, Ascii.DC4, 82, 2, 14, 109, 82, 66, 1, Base64.padSymbol, 71, 7, SignedBytes.MAX_POWER_OF_TWO, 9, 65, Ascii.NAK}, "b5b0f3");
            String str = this.f11878a;
            String str2 = this.b;
            String str3 = this.c;
            String str4 = this.d;
            String str5 = this.e;
            long j = this.f;
            configuration = this.g.f;
            iEventHook = this.g.h;
            vVar = this.g.i;
            z = this.g.j;
            jVar.a(d, h.a(str, str2, str3, str4, str5, j, configuration, iEventHook, f, vVar, z));
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{121, 89, 92, 99, 68, 0, 2, 14, 123, 93, 71}, "67976a"), ijiami_1011.s.s.s.d(new byte[]{69, 67, 85, 6, 14, 112, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 94, 95, Ascii.DC4, 0, Ascii.ETB, 71, 14, Ascii.ETB, 8, 16}, "114ee5") + e.toString());
        }
    }
}
