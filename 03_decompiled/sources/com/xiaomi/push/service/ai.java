package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.gm;
import com.xiaomi.push.gn;
import com.xiaomi.push.gp;
import com.xiaomi.push.gr;
import com.xiaomi.push.hd;
import com.xiaomi.push.he;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ai {

    /* renamed from: com.xiaomi.push.service.ai$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12349a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[gn.values().length];
            b = iArr;
            try {
                iArr[gn.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[gn.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[gn.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[gn.BOOLEAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[gm.values().length];
            f12349a = iArr2;
            try {
                iArr2[gm.MISC_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12349a[gm.PLUGIN_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static int a(ah ahVar, gm gmVar) {
        return ahVar.a(gmVar, AnonymousClass1.f12349a[gmVar.ordinal()] != 1 ? 0 : 1);
    }

    private static List<Pair<Integer, Object>> a(List<gr> list, boolean z) {
        if (com.xiaomi.push.aa.a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (gr grVar : list) {
            int a2 = grVar.a();
            gn a3 = gn.a(grVar.b());
            if (a3 != null) {
                if (z && grVar.f575a) {
                    arrayList.add(new Pair(Integer.valueOf(a2), null));
                } else {
                    int i = AnonymousClass1.b[a3.ordinal()];
                    arrayList.add(i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new Pair(Integer.valueOf(a2), Boolean.valueOf(grVar.g())) : new Pair(Integer.valueOf(a2), grVar.m563a()) : new Pair(Integer.valueOf(a2), Long.valueOf(grVar.m562a())) : new Pair(Integer.valueOf(a2), Integer.valueOf(grVar.c())));
                }
            }
        }
        return arrayList;
    }

    public static void a(ah ahVar, hd hdVar) {
        com.xiaomi.channel.commonutils.logger.b.b("OnlineConfigHelper", "-->updateCustomConfigs(): onlineConfig=", ahVar, ", configMessage=", hdVar);
        ahVar.a(a(hdVar.a(), true));
        ahVar.b();
    }

    public static void a(ah ahVar, he heVar) {
        com.xiaomi.channel.commonutils.logger.b.b("OnlineConfigHelper", "-->updateNormalConfigs(): onlineConfig=", ahVar, ", configMessage=", heVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (gp gpVar : heVar.a()) {
            arrayList.add(new Pair<>(gpVar.m558a(), Integer.valueOf(gpVar.a())));
            List<Pair<Integer, Object>> a2 = a(gpVar.f567a, false);
            if (!com.xiaomi.push.aa.a(a2)) {
                arrayList2.addAll(a2);
            }
        }
        ahVar.a(arrayList, arrayList2);
        ahVar.b();
    }
}
