package com.xiaomi.onetrack.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f11982a;

    public f(d dVar) {
        this.f11982a = dVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        boolean a2;
        try {
            String stringExtra = intent.getStringExtra(ijiami_1011.s.s.s.d(new byte[]{92, 12, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO}, "4ca4aa"));
            String stringExtra2 = intent.getStringExtra(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 2, 5, 9, 5, 81, 4, 11, 83, 93, 82}, "dcfbd6"));
            String stringExtra3 = intent.getStringExtra(ijiami_1011.s.s.s.d(new byte[]{69, Ascii.SYN, 94, 88, 83, 2, Ascii.NAK, 44, 86}, "5d126a"));
            String stringExtra4 = intent.getStringExtra(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, Ascii.NAK, 80, 74}, "cf58b4"));
            boolean booleanExtra = intent.getBooleanExtra(ijiami_1011.s.s.s.d(new byte[]{8, 14, 83, 94, 92}, "da412a"), false);
            boolean booleanExtra2 = intent.getBooleanExtra(ijiami_1011.s.s.s.d(new byte[]{71, 76, 95, 5, 94, Ascii.DC4, 17, 9, 93, 81, 83, 9, 88}, "696f5a"), false);
            String e = com.xiaomi.onetrack.f.a.e();
            if (!TextUtils.isEmpty(stringExtra2) && !"".equals(stringExtra2) && e.equals(stringExtra2)) {
                p.f12021a = booleanExtra;
                p.b = booleanExtra2;
                if (booleanExtra2) {
                    a2 = this.f11982a.a(stringExtra);
                    if (a2) {
                        this.f11982a.a(stringExtra, stringExtra3, stringExtra4);
                    }
                }
            }
        } catch (Exception e2) {
            str = d.f11980a;
            p.b(str, e2.getMessage());
        }
    }
}
