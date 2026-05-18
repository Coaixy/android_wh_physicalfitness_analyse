package com.getui.gtc.dim.b;

import android.text.TextUtils;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.db.DbManager;
import com.getui.gtc.dim.Caller;
import com.umeng.analytics.pro.bm;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, Long> f4689a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f4690a = new d(0);
    }

    private d() {
        this.f4689a = new HashMap();
        try {
            DbManager.init(GtcProvider.context(), com.getui.gtc.dim.a.a.class, com.getui.gtc.dim.a.b.class);
            ((com.getui.gtc.dim.a.b) DbManager.getTable(com.getui.gtc.dim.a.a.class, com.getui.gtc.dim.a.b.class)).a();
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(th);
        }
    }

    public static h a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return ((com.getui.gtc.dim.a.b) DbManager.getTable(com.getui.gtc.dim.a.a.class, com.getui.gtc.dim.a.b.class)).a(str);
    }

    private Long b(String str) {
        try {
            if (this.f4689a.containsKey(str)) {
                return this.f4689a.get(str);
            }
            d unused = a.f4690a;
            h a2 = a(str);
            Long l = a2 != null ? (Long) a2.f4698a : null;
            com.getui.gtc.dim.e.b.a("dim interval from db : " + str + " : " + l);
            this.f4689a.put(str, l);
            return l;
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.a(bm.aY, th);
            return null;
        }
    }

    private static long c(String str) {
        str.hashCode();
        switch (str) {
            case "dim-2-1-14-1":
            case "dim-2-1-16-1":
            case "dim-2-1-16-2":
            case "dim-2-1-17-1":
            case "dim-2-1-17-2":
            case "dim-2-1-17-3":
            case "dim-2-1-17-4":
            case "dim-2-1-18-1":
            case "dim-2-1-18-2":
            case "dim-2-1-18-3":
            case "dim-2-1-18-4":
            case "dim-2-1-19-1":
            case "dim-2-1-19-2":
                return 5000L;
            case "dim-2-1-21-1":
            case "dim-2-1-21-2":
            case "dim-2-1-21-3":
            case "dim-2-1-21-5":
                return 21600000L;
            case "dim-2-1-1-1":
            case "dim-2-1-1-3":
            case "dim-2-1-1-4":
            case "dim-2-1-2-1":
            case "dim-2-1-2-3":
            case "dim-2-1-2-4":
            case "dim-2-1-3-1":
            case "dim-2-1-3-2":
            case "dim-2-1-4-1":
            case "dim-2-1-5-1":
            case "dim-2-1-5-2":
            case "dim-2-1-6-1":
            case "dim-2-1-6-3":
            case "dim-2-1-6-4":
            case "dim-2-1-7-1":
            case "dim-2-1-8-1":
                return 86400000L;
            default:
                return 0L;
        }
    }

    public /* synthetic */ d(byte b) {
        this();
    }

    public final Long a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return b(str + ":" + Caller.valueOf(str2).name());
        }
        g d = g.d();
        int c = d.c();
        com.getui.gtc.dim.b.a a2 = com.getui.gtc.dim.b.a.a(str);
        if (a2 == null) {
            return null;
        }
        Long l = null;
        for (Caller caller : Caller.values()) {
            if (caller.containAt(c)) {
                Boolean b = d.b(a2.f4684a, caller.name());
                Long b2 = b(str + ":" + caller.name());
                com.getui.gtc.dim.e.b.a("dim check interval for " + str + ", inited caller = " + caller + ", callable = " + b + ", interval = " + b2);
                if (b == null || b.booleanValue()) {
                    if (b2 == null) {
                        return null;
                    }
                    if (l == null || b2.longValue() < l.longValue()) {
                        l = b2;
                    }
                }
            }
        }
        return l;
    }

    public final void a(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f4689a.put(str, Long.valueOf(j));
        com.getui.gtc.dim.e.b.a("dim storage globalValidTime set: " + str + " : " + j);
    }

    public final boolean a(h hVar, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long c = c(str);
        Long l = this.f4689a.get(str);
        if (l == null) {
            l = this.f4689a.get("dim-2-2-0-1");
        }
        long longValue = l != null ? l.longValue() : c;
        Long l2 = null;
        if ((g.d().a() & 2) != 0) {
            com.getui.gtc.dim.b.a a2 = com.getui.gtc.dim.b.a.a(str);
            if (a2 != null) {
                l2 = a(a2.b, (String) null);
            }
        } else {
            com.getui.gtc.dim.e.b.a("dim ig in");
        }
        if (l2 != null) {
            longValue = l2.longValue();
        }
        com.getui.gtc.dim.e.b.a("dim storageValidTime check for " + str + ", dycValue = " + l + ", localValue = " + c + ", interval = " + l2 + ", use " + longValue);
        boolean z = currentTimeMillis - hVar.b > longValue;
        if (z) {
            com.getui.gtc.dim.e.b.b("dim storage source expired for ".concat(String.valueOf(str)));
        }
        return z;
    }

    public static boolean a(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((com.getui.gtc.dim.a.b) DbManager.getTable(com.getui.gtc.dim.a.a.class, com.getui.gtc.dim.a.b.class)).a(str, obj);
    }
}
