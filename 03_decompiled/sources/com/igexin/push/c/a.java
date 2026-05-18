package com.igexin.push.c;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.core.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    static final String f6022a = com.igexin.push.c.b.f6027a + a.class.getName();
    private static final int q = 10;
    int b;
    protected int g;
    protected volatile long h;
    protected volatile long i;
    boolean j;
    private int l;
    private int m;
    private d n;
    final List<d> c = new ArrayList();
    private final List<b> o = new ArrayList();
    final Object d = new Object();
    private final Object p = new Object();
    public volatile EnumC0583a e = EnumC0583a.NORMAL;
    private int r = 0;
    public AtomicBoolean f = new AtomicBoolean(false);
    final Comparator<d> k = new Comparator<d>() { // from class: com.igexin.push.c.a.1
        private static int a(d dVar, d dVar2) {
            return (int) (dVar.c() - dVar2.c());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(d dVar, d dVar2) {
            return (int) (dVar.c() - dVar2.c());
        }
    };

    /* renamed from: com.igexin.push.c.a$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6024a;

        static {
            int[] iArr = new int[EnumC0583a.values().length];
            f6024a = iArr;
            try {
                iArr[EnumC0583a.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6024a[EnumC0583a.BACKUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6024a[EnumC0583a.TRY_NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.igexin.push.c.a$a, reason: collision with other inner class name */
    public enum EnumC0583a {
        NORMAL(0),
        BACKUP(1),
        TRY_NORMAL(2);

        int d;

        EnumC0583a(int i) {
            this.d = i;
        }

        private int a() {
            return this.d;
        }

        public static EnumC0583a a(int i) {
            for (EnumC0583a enumC0583a : values()) {
                if (enumC0583a.d == i) {
                    return enumC0583a;
                }
            }
            return null;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public String f6026a;
        public long b;

        public final b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            try {
                this.f6026a = jSONObject.getString(com.hihonor.adsdk.base.g.j.e.a.G0);
                this.b = jSONObject.getLong("outdateTime");
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
            }
            return this;
        }

        public final String toString() {
            return "ServerAddress{address='" + this.f6026a + "', outdateTime=" + this.b + '}';
        }

        public final JSONObject a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.G0, this.f6026a);
                jSONObject.put("outdateTime", this.b);
                return jSONObject;
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(e);
                return null;
            }
        }
    }

    private String a(boolean z) {
        try {
            synchronized (this.p) {
                try {
                    String str = this.j ? com.igexin.push.core.e.at : com.igexin.push.core.e.au;
                    if (this.o.isEmpty() && TextUtils.isEmpty(str)) {
                        com.igexin.c.a.c.a.a(f6022a + "cm list size = 0", new Object[0]);
                        this.m = 0;
                        this.l = 0;
                        return null;
                    }
                    if (this.o.isEmpty() && !TextUtils.isEmpty(str)) {
                        a(str);
                    }
                    StringBuilder sb = new StringBuilder();
                    String str2 = f6022a;
                    sb.append(str2);
                    sb.append("cm try = ");
                    sb.append(this.m);
                    sb.append(" times");
                    com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
                    if (this.m >= this.o.size()) {
                        com.igexin.c.a.c.a.a(str2 + "cm invalid", new Object[0]);
                        this.m = 0;
                        this.l = 0;
                        this.o.clear();
                        return null;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator<b> it = this.o.iterator();
                    while (it.hasNext()) {
                        b next = it.next();
                        if (next.b < currentTimeMillis) {
                            com.igexin.c.a.c.a.a(f6022a + "|add[" + next.f6026a + "] outDate", new Object[0]);
                            it.remove();
                        }
                    }
                    h();
                    if (this.o.isEmpty()) {
                        return null;
                    }
                    if (z) {
                        this.m++;
                    }
                    int i = this.l >= this.o.size() ? 0 : this.l;
                    this.l = i;
                    String str3 = this.o.get(i).f6026a;
                    this.l++;
                    return str3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            String str4 = f6022a;
            com.igexin.c.a.c.a.a(str4, e.toString());
            com.igexin.c.a.c.a.a(str4 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + e.toString(), new Object[0]);
            return null;
        }
    }

    private String b(boolean z) {
        String a2;
        synchronized (this.d) {
            int i = this.b >= this.c.size() ? 0 : this.b;
            this.b = i;
            d dVar = this.c.get(i);
            this.n = dVar;
            a2 = dVar.a(z);
        }
        return a2;
    }

    private List<b> g() {
        return this.o;
    }

    private void h() {
        JSONArray jSONArray = new JSONArray();
        Iterator<b> it = this.o.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        com.igexin.push.core.e.f.a().c(jSONArray.length() == 0 ? com.igexin.push.core.b.m : jSONArray.toString(), !this.j);
    }

    private void i() {
        synchronized (this.d) {
            this.b = 0;
            Collections.sort(this.c, this.k);
        }
    }

    private void j() {
        com.igexin.c.a.c.a.a(f6022a + "|detect success, current type = " + this.e, new Object[0]);
        if (this.e == EnumC0583a.BACKUP) {
            a(EnumC0583a.TRY_NORMAL);
            com.igexin.push.core.d unused = d.a.f6125a;
            com.igexin.push.e.a.a(true);
        }
    }

    private void k() {
        com.igexin.c.a.c.a.a(f6022a + "|before disconnect, type = " + this.e, new Object[0]);
        int i = AnonymousClass2.f6024a[this.e.ordinal()];
        if (i != 1) {
            if (i == 2 && System.currentTimeMillis() - this.h > com.igexin.push.config.d.r) {
                a(EnumC0583a.TRY_NORMAL);
                return;
            }
            return;
        }
        if (System.currentTimeMillis() - this.i <= 86400000 || this.g <= com.igexin.push.config.d.t) {
            return;
        }
        a(EnumC0583a.BACKUP);
    }

    public final synchronized void c() {
        this.g++;
        com.igexin.c.a.c.a.a(f6022a + "|loginFailedCnt = " + this.g, new Object[0]);
    }

    public final void d() {
        if (AnonymousClass2.f6024a[this.e.ordinal()] == 2 && System.currentTimeMillis() - this.h > com.igexin.push.config.d.r) {
            a(EnumC0583a.TRY_NORMAL);
        }
    }

    public final void e() {
        if (this.e != EnumC0583a.BACKUP) {
            this.g = 0;
        }
        int i = AnonymousClass2.f6024a[this.e.ordinal()];
        if (i == 1) {
            this.i = System.currentTimeMillis();
            c.a().f().n();
            this.f.set(false);
        } else {
            if (i != 3) {
                return;
            }
            a(EnumC0583a.NORMAL);
            this.f.set(false);
        }
    }

    public final void f() {
        EnumC0583a enumC0583a;
        com.igexin.c.a.c.a.a(f6022a + "|before disconnect, type = " + this.e, new Object[0]);
        int[] iArr = AnonymousClass2.f6024a;
        int i = iArr[this.e.ordinal()];
        if (i != 1) {
            if (i == 2 && System.currentTimeMillis() - this.h > com.igexin.push.config.d.r) {
                enumC0583a = EnumC0583a.TRY_NORMAL;
                a(enumC0583a);
            }
        } else if (System.currentTimeMillis() - this.i > 86400000 && this.g > com.igexin.push.config.d.t) {
            enumC0583a = EnumC0583a.BACKUP;
            a(enumC0583a);
        }
        if (com.igexin.push.core.e.u && this.e != EnumC0583a.BACKUP) {
            this.i = System.currentTimeMillis();
            c.a().f().n();
        }
        if (iArr[this.e.ordinal()] != 3) {
            return;
        }
        int i2 = this.r + 1;
        this.r = i2;
        if (i2 >= 10) {
            this.g = 0;
            this.h = System.currentTimeMillis();
            a(EnumC0583a.BACKUP);
        }
    }

    private void c(boolean z) {
        this.j = z;
    }

    public final synchronized void a(EnumC0583a enumC0583a) {
        try {
            StringBuilder sb = new StringBuilder();
            String str = f6022a;
            sb.append(str);
            sb.append("|set domain type = ");
            sb.append(enumC0583a);
            com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
            if (com.igexin.push.config.d.g) {
                if (this.e != enumC0583a) {
                    a((List<b>) null);
                }
                int i = AnonymousClass2.f6024a[enumC0583a.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.f.set(true);
                        if (this.e != enumC0583a) {
                            this.h = System.currentTimeMillis();
                        }
                        SDKUrlConfig.setConnectAddress(SDKUrlConfig.XFR_ADDRESS_BAK[0]);
                        SDKUrlConfig.getConnectAddress();
                        com.igexin.c.a.c.a.a(str + "|set domain type backup cm = " + SDKUrlConfig.getConnectAddress(), new Object[0]);
                    } else if (i == 3) {
                        if (this.e != enumC0583a) {
                            this.r = 0;
                        }
                    }
                    this.e = enumC0583a;
                    c.a().f().n();
                }
                this.b = 0;
                SDKUrlConfig.setConnectAddress(b(true));
                if (enumC0583a == EnumC0583a.NORMAL) {
                    this.f.set(false);
                }
                SDKUrlConfig.getConnectAddress();
                com.igexin.c.a.c.a.a(str + "|set domain type normal cm = " + SDKUrlConfig.getConnectAddress(), new Object[0]);
                this.e = enumC0583a;
                c.a().f().n();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        this.m = 0;
        d dVar = this.n;
        if (dVar != null) {
            dVar.e();
        }
    }

    private void a(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.o.add(new b().a(jSONArray.getJSONObject(i)));
            }
            com.igexin.c.a.c.a.a(f6022a + "|get cm from cache, isWf = " + this.j + ", lastCmList = " + str, new Object[0]);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public final void b(List<d> list) {
        synchronized (this.d) {
            this.c.clear();
            this.c.addAll(list);
            Collections.sort(this.c, this.k);
        }
    }

    public final void a(List<b> list) {
        synchronized (this.p) {
            try {
                this.l = 0;
                this.m = 0;
                this.o.clear();
                if (list != null) {
                    this.o.addAll(list);
                    com.igexin.c.a.c.a.a(f6022a + "|set cm list: " + list.toString(), new Object[0]);
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean a() {
        boolean z;
        String a2;
        String str;
        try {
            com.igexin.push.core.d unused = d.a.f6125a;
            z = true;
            boolean z2 = !com.igexin.push.e.a.d();
            a2 = a(z2);
            StringBuilder sb = new StringBuilder();
            str = f6022a;
            sb.append(str);
            sb.append("|get from cm = ");
            sb.append(a2);
            com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
            if (a2 == null) {
                if (com.igexin.push.config.d.g && this.e == EnumC0583a.BACKUP) {
                    int i = this.b;
                    String[] strArr = SDKUrlConfig.XFR_ADDRESS_BAK;
                    if (i >= strArr.length) {
                        i = 0;
                    }
                    a2 = strArr[i];
                    this.b = i + 1;
                } else {
                    d dVar = this.n;
                    if (dVar != null && !dVar.d()) {
                        this.b++;
                    }
                    a2 = b(z2);
                }
                z = false;
            }
        } catch (Exception e) {
            e = e;
            z = false;
        }
        try {
            if (!SDKUrlConfig.getConnectAddress().equals(a2)) {
                SDKUrlConfig.getConnectAddress();
                com.igexin.c.a.c.a.a(str + "|address changed : form [" + SDKUrlConfig.getConnectAddress() + "] to [" + a2 + "]", new Object[0]);
            }
            SDKUrlConfig.setConnectAddress(a2);
        } catch (Exception e2) {
            e = e2;
            com.igexin.c.a.c.a.a(e);
            String str2 = f6022a;
            com.igexin.c.a.c.a.a(str2, e.toString());
            com.igexin.c.a.c.a.a(str2 + "|switch address|" + e.toString(), new Object[0]);
            return z;
        }
        return z;
    }
}
