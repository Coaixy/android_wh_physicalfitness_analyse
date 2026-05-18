package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c6 {
    public static volatile c6 c;

    /* renamed from: a, reason: collision with root package name */
    public OneTrack f6657a;
    public String b = "";

    public c6() {
        OneTrack.setDebugMode(false);
        OneTrack.setAccessNetworkEnable(p8.a(), true);
        OneTrack createInstance = OneTrack.createInstance(p8.a(), new Configuration.Builder().setExceptionCatcherEnable(true).setMode(OneTrack.Mode.SDK).setChannel(ijiami_1011.s.s.s.d(new byte[]{86, 12}, "5b5790")).setAutoTrackActivityAction(false).setAppId(ijiami_1011.s.s.s.d(new byte[]{82, 0, 81, 86, 4, 0, 81, 84, 4, 9, 5}, "a1af44")).setAdEventAppId(ijiami_1011.s.s.s.d(new byte[]{6, 80, 9, 85, 0, 82, 81, 85, 10, 9, 4}, "5a9e0b")).build());
        this.f6657a = createInstance;
        createInstance.setCustomPrivacyPolicyAccepted(true);
        m.d(ijiami_1011.s.s.s.d(new byte[]{120, 15, 93, 103, 66, 82, 2, 14, 87, 66}, "7a8303"), ijiami_1011.s.s.s.d(new byte[]{126, 12, 12, 17, 69, 12, 15, 0, 102, 66, 86, 5, 92, 7, Ascii.ETB, 69, Ascii.SYN, Ascii.SYN, 2, 6, 87, 67, 68, 74, Ascii.ETB, 6, 0, 7, 16, 4, 44, 10, 86, 85, Ascii.ETB, 91, Ascii.ETB, 83, 84, 84, 84}, "7beeec"));
    }

    public static c6 a() {
        if (c == null) {
            synchronized (c6.class) {
                try {
                    if (c == null) {
                        c = new c6();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final void a(Map map, String str, h6 h6Var) {
        if (TextUtils.isEmpty(str) || h6Var == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{67, 11, 85, SignedBytes.MAX_POWER_OF_TWO, 80}, "4b1486"), Integer.valueOf(h6Var.f6731a));
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{92, 92, 88, 80, 9, Ascii.ETB}, "4917ac"), Integer.valueOf(h6Var.b));
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{72}, "02340f"), Integer.valueOf(h6Var.c));
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.FS}, "e9f106"), Integer.valueOf(h6Var.d));
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{79, 80, 92, 17, 84, 91, 13, 0, 115, 66, 82, 7}, "999f59"), h6Var.e);
        hashMap.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 68, 87, 89, Ascii.NAK, Ascii.SYN, 0, Ascii.ETB, 87, 94, 84, Ascii.US}, "c667ff"), h6Var.f);
        map.put(str, hashMap);
    }

    public final void a(Map map, String str, List<h6> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (h6 h6Var : list) {
            if (h6Var != null) {
                HashMap hashMap = new HashMap();
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{17, 11, 84, Ascii.NAK, 80}, "fb0a8a"), Integer.valueOf(h6Var.f6731a));
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{10, 92, 11, 86, 12, Ascii.SYN}, "b9b1db"), Integer.valueOf(h6Var.b));
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{65}, "95eeaa"), Integer.valueOf(h6Var.c));
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{75}, "23caa0"), Integer.valueOf(h6Var.d));
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{67, 12, 84, 65, 87, 83, 13, 0, 115, 66, 82, 7}, "5e1661"), h6Var.e);
                hashMap.put(ijiami_1011.s.s.s.d(new byte[]{77, 65, 7, 12, 70, 66, 0, Ascii.ETB, 87, 94, 84, Ascii.US}, "93fb52"), h6Var.f);
                arrayList.add(hashMap);
            }
        }
        map.put(str, arrayList);
    }
}
