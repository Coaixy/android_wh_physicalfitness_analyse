package com.igexin.push.core;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.core.d;
import com.igexin.push.g.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final int f6222a = -1;
    public static final int b = 0;
    public static final int c = 1;
    private static final String d = "LoginInteractor";
    private static k e;

    public static k a() {
        if (e == null) {
            e = new k();
        }
        return e;
    }

    public static int b() {
        if (!e.s || !com.igexin.push.g.c.a()) {
            com.igexin.c.a.c.a.a(d, "keyNegotiate stop ++++++++++");
            com.igexin.c.a.c.a.a("LoginInteractor|keyNegotiate stop ++++++++++", new Object[0]);
            return -1;
        }
        com.igexin.push.d.c.g gVar = new com.igexin.push.d.c.g();
        gVar.b = e.f6143a;
        int a2 = d.a.f6125a.h.a("K-", gVar, true);
        com.igexin.c.a.c.a.a("LoginInteractor|keyNegotiate result=".concat(String.valueOf(a2)), new Object[0]);
        return a2 < 0 ? 0 : 1;
    }

    public static void c() {
        com.igexin.c.a.c.a.d.a().a("[LoginInteractor] Start login appid = " + e.f6143a);
        if (e.t) {
            e.t = false;
            e.T = System.currentTimeMillis() + (Math.abs(new Random().nextInt() % 24) * 3600000);
        }
        com.igexin.push.c.c.a().d().d();
        if (e.z != 0) {
            com.igexin.push.d.c.i d2 = d();
            com.igexin.c.a.c.a.a("loginReqBefore|" + d2.b, new Object[0]);
            if (d.a.f6125a.h.a("S-" + e.z, d2, true) < 0) {
                return;
            }
            String str = e.A;
            com.igexin.c.a.c.a.a("LoginInteractor|loginReq|" + e.A, new Object[0]);
            return;
        }
        com.igexin.c.a.c.a.a("registerReq #####", new Object[0]);
        com.igexin.push.d.c.d dVar = new com.igexin.push.d.c.d(e.D, e.E, e.L, e.f6143a);
        String str2 = e.D;
        String str3 = e.E;
        String str4 = e.L;
        com.igexin.push.e.a aVar = d.a.f6125a.h;
        StringBuilder sb = new StringBuilder("R-");
        sb.append(e.L);
        com.igexin.c.a.c.a.a("registerReq|" + (aVar.a(sb.toString(), dVar, true) >= 0) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + e.L, new Object[0]);
    }

    public static com.igexin.push.d.c.i d() {
        Pair<String, String> b2;
        NetworkInfo activeNetworkInfo;
        com.igexin.push.d.c.i iVar = new com.igexin.push.d.c.i();
        iVar.b = e.z;
        iVar.c = (byte) 0;
        iVar.d = MotionEventCompat.ACTION_POINTER_INDEX_MASK;
        iVar.e = e.f6143a;
        try {
            ArrayList<com.igexin.push.d.c.j> arrayList = new ArrayList();
            int i = -1;
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) e.l.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                    i = activeNetworkInfo.getType();
                    com.igexin.push.d.c.j jVar = new com.igexin.push.d.c.j();
                    jVar.f6252a = (byte) 2;
                    jVar.b = String.valueOf(i);
                    arrayList.add(jVar);
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
            if (i == 1 && (b2 = o.b()) != null) {
                String str = (String) b2.first;
                String str2 = (String) b2.second;
                if (str != null) {
                    com.igexin.push.d.c.j jVar2 = new com.igexin.push.d.c.j();
                    jVar2.f6252a = (byte) 1;
                    jVar2.b = str;
                    arrayList.add(jVar2);
                }
                if (str2 != null) {
                    com.igexin.push.d.c.j jVar3 = new com.igexin.push.d.c.j();
                    jVar3.f6252a = (byte) 4;
                    jVar3.b = str2;
                    arrayList.add(jVar3);
                }
            }
            String p = o.p();
            if (!TextUtils.isEmpty(p)) {
                String[] split = p.split("#");
                if (split.length >= 3 && !TextUtils.isEmpty(split[2])) {
                    com.igexin.push.d.c.j jVar4 = new com.igexin.push.d.c.j();
                    jVar4.f6252a = (byte) 6;
                    jVar4.b = split[2];
                    arrayList.add(jVar4);
                }
            }
            if (com.igexin.push.config.d.ae) {
                String r = o.r();
                if (!TextUtils.isEmpty(r)) {
                    com.igexin.push.d.c.j jVar5 = new com.igexin.push.d.c.j();
                    jVar5.f6252a = (byte) 7;
                    jVar5.b = r;
                    arrayList.add(jVar5);
                }
            }
            if (ServiceManager.getInstance().initType != null) {
                int intValue = ((Integer) ServiceManager.getInstance().initType.first).intValue();
                String valueOf = String.valueOf(intValue);
                if (intValue == 1) {
                    valueOf = valueOf + "#" + ((String) ServiceManager.getInstance().initType.second);
                }
                com.igexin.push.d.c.j jVar6 = new com.igexin.push.d.c.j();
                jVar6.f6252a = (byte) 5;
                jVar6.b = valueOf;
                arrayList.add(jVar6);
            }
            try {
                StringBuilder sb = new StringBuilder();
                for (com.igexin.push.d.c.j jVar7 : arrayList) {
                    sb.append((int) jVar7.f6252a);
                    sb.append(":");
                    sb.append((String) jVar7.b);
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                }
                com.igexin.c.a.c.a.a("LoginInteractor| ".concat(String.valueOf(sb)), new Object[0]);
            } catch (Throwable th2) {
                com.igexin.c.a.c.a.a(th2);
            }
            if (!arrayList.isEmpty()) {
                iVar.g = arrayList;
            }
        } catch (Throwable th3) {
            com.igexin.c.a.c.a.a(th3);
        }
        return iVar;
    }

    private static void a(List<com.igexin.push.d.c.j> list) {
        if (ServiceManager.getInstance().initType == null) {
            return;
        }
        int intValue = ((Integer) ServiceManager.getInstance().initType.first).intValue();
        String valueOf = String.valueOf(intValue);
        if (intValue == 1) {
            valueOf = valueOf + "#" + ((String) ServiceManager.getInstance().initType.second);
        }
        com.igexin.push.d.c.j jVar = new com.igexin.push.d.c.j();
        jVar.f6252a = (byte) 5;
        jVar.b = valueOf;
        list.add(jVar);
    }
}
