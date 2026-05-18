package com.miui.zeus.mimo.sdk;

import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.server.api.AdRequest;
import com.miui.zeus.mimo.sdk.server.api.AdResponse;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k5 {
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{90, 81}, "1d789c");

    /* renamed from: a, reason: collision with root package name */
    public m4 f6776a = new m4();

    public void a(@NonNull AdRequest adRequest, @NonNull g5<AdResponse> g5Var) {
        m.b(b, ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 84, 16, 77, 7, Ascii.ETB, Ascii.NAK, 69, 83, 84, Ascii.ETB, 78, 16, 65, 40, 92, 66, 89, 65}, "e1a8bd") + adRequest.b() + ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 69, 85, 4, 93, 15, 77, 69}, "0e3e4c") + g5Var.a());
        try {
            String b2 = adRequest.b();
            d5 d5Var = g5Var.c;
            b.a(b2, h4.a(d5Var.f6680a, d5Var.c()));
        } catch (Exception unused) {
        }
        try {
            String b3 = adRequest.b();
            adRequest.a();
            String d = ijiami_1011.s.s.s.d(new byte[]{54, 32, 53, 51, 38, 102, 53}, "dedfc5");
            d5 d5Var2 = g5Var.c;
            b.a(b3, null, d, d5Var2 != null ? d5Var2.f6680a.name() : null, adRequest.g, g5.a(g5Var.c), g5.b(g5Var.c));
        } catch (Exception unused2) {
        }
    }
}
