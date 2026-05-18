package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class n0 extends i0 {

    @NonNull
    private p0 b;

    @NonNull
    private j0 c;
    private String d;
    private long e;
    private long f;
    private String g;
    private int h;
    private int i;
    private String j;
    private String k;
    private String l;
    private int m;
    private String n;
    private String o;
    private String p;
    private String q;
    private int r;

    public n0(long j, @NonNull j0 j0Var, String str, int i, long j2, String str2, long j3, int i2, String str3, String str4, int i3, String str5, String str6, String str7, String str8) {
        super(j);
        this.m = 0;
        this.r = 0;
        this.b = j0Var.o();
        this.c = j0Var;
        this.d = str;
        this.h = i;
        this.e = j2;
        this.g = str2;
        this.f = j3;
        this.i = i2;
        this.k = str3;
        this.l = str4;
        this.m = i3;
        this.n = str5;
        this.o = str6;
        this.p = str7;
        this.q = str8;
    }

    @NonNull
    public ContentValues a(@NonNull ContentValues contentValues) {
        contentValues.clear();
        contentValues.put("_eTtId", Long.valueOf(this.b.a()));
        contentValues.put("_eIdsId", Long.valueOf(this.c.a()));
        contentValues.put("_cTime", Long.valueOf(this.e));
        contentValues.put("_cTimeZone", this.g);
        contentValues.put("_uTime", Long.valueOf(this.f));
        contentValues.put("_evtId", this.d);
        contentValues.put("_sourceType", Integer.valueOf(this.h));
        contentValues.put("_size", Long.valueOf(k()));
        contentValues.put("_cnt", e());
        contentValues.put("_state", Integer.valueOf(this.i));
        contentValues.put("_sPId", (Integer) 0);
        String d = d();
        if (d == null) {
            d = "";
        }
        contentValues.put("_evtAppId", d);
        contentValues.put("_sdkVersion", "1.0.5.300");
        contentValues.put("_sId", this.l);
        contentValues.put("_sState", Integer.valueOf(this.m));
        contentValues.put("_reqId", this.n);
        contentValues.put("_crMd", this.o);
        contentValues.put("_kMd", this.p);
        contentValues.put("_ksMd", this.q);
        return contentValues;
    }

    public String b(boolean z) {
        if (TextUtils.isEmpty(this.j) || !TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(this.k)) {
                    k.c().b(this, z);
                    return this.k;
                }
                return this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public n0 c() {
        return a(false);
    }

    public String d() {
        return this.c.c();
    }

    public String e() {
        return b(false);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        long j = this.f5087a;
        if (j > 0) {
            long j2 = n0Var.f5087a;
            if (j2 > 0) {
                return j == j2;
            }
        }
        return this.e == n0Var.e && Objects.equals(this.b, n0Var.b) && Objects.equals(this.d, n0Var.d);
    }

    public String f() {
        return this.o;
    }

    public int g() {
        return this.r;
    }

    public String h() {
        if (TextUtils.isEmpty(this.k) || !TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(this.j)) {
                    k.c().a(this);
                    return this.j;
                }
                return this.j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int hashCode() {
        long j = this.e;
        int hashCode = (((((int) (j ^ (j >>> 32))) + 527) * 31) + this.b.hashCode()) * 31;
        String str = this.d;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String i() {
        return this.d;
    }

    @NonNull
    public j0 j() {
        return this.c;
    }

    public long k() {
        return (this.k == null ? 0L : r0.length()) + (this.d == null ? 0L : r0.length()) + (this.l != null ? r0.length() : 0L) + 48;
    }

    public String l() {
        return this.b.b;
    }

    public long m() {
        return this.e;
    }

    public String n() {
        return this.g;
    }

    public int o() {
        return this.b.c;
    }

    public String p() {
        return this.p;
    }

    public String q() {
        return this.q;
    }

    public int r() {
        if (TextUtils.isEmpty(this.j) && TextUtils.isEmpty(this.k)) {
            return 4097;
        }
        if (TextUtils.isEmpty(this.c.c())) {
            return 4098;
        }
        if (TextUtils.isEmpty(this.c.p())) {
            return 4099;
        }
        return TextUtils.isEmpty(this.c.g()) ? 4100 : 0;
    }

    public String s() {
        return this.n;
    }

    public String t() {
        return this.l;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HaEvent#");
        sb.append(hashCode());
        sb.append("{id=");
        sb.append(this.f5087a);
        sb.append(",eventID=");
        sb.append(this.d);
        sb.append(",eventState=");
        sb.append(this.i);
        sb.append(",eventLen=");
        String str = this.j;
        sb.append(str == null ? 0 : str.length());
        sb.append(",cipherLen=");
        String str2 = this.k;
        sb.append(str2 != null ? str2.length() : 0);
        sb.append(",decryptStatType=");
        sb.append(this.r);
        sb.append(",sessionState=");
        sb.append(this.m);
        sb.append(",reqId=");
        sb.append(this.n);
        sb.append(",eventTime=");
        sb.append(com.hihonor.hianalytics.util.r.a(this.e));
        sb.append(",attrs=");
        sb.append(this.c.n());
        sb.append(",tagTypeInfo=");
        sb.append(this.b);
        sb.append('}');
        return sb.toString();
    }

    public int u() {
        return this.m;
    }

    public String v() {
        int i = this.m;
        if (i == 1) {
            return "true";
        }
        if (i == 2) {
            return "false";
        }
        return null;
    }

    public int w() {
        return this.h;
    }

    @NonNull
    public p0 x() {
        return this.b;
    }

    public boolean y() {
        return r() == 0;
    }

    public n0 z() {
        if (this.c.r()) {
            return this;
        }
        synchronized (this) {
            try {
                if (this.c.r()) {
                    return this;
                }
                this.c = j.a(this.b, this.c.k(), this.c.f()).s();
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public n0(long j, String str, int i, String str2, int i2, long j2, String str3, long j3, int i3, String str4, String str5, int i4, String str6) {
        this(j, new j0(new p0(str, i)), str2, i2, j2, str3, j3, i3, str4, str5, i4, str6, null, null, null);
    }

    public n0 a(boolean z) {
        b(z);
        return this;
    }

    public void b(String str) {
        this.o = str;
    }

    public void c(String str) {
        this.p = str;
    }

    public void d(String str) {
        this.q = str;
    }

    public void e(String str) {
        this.n = str;
    }

    public n0(@NonNull j0 j0Var, String str, int i, long j, String str2, String str3) {
        super(0L);
        this.m = 0;
        this.r = 0;
        this.b = j0Var.o();
        this.c = j0Var;
        this.d = str;
        this.h = i;
        this.e = j;
        this.g = str2;
        this.i = 0;
        this.j = str3;
    }

    public void a(int i) {
        this.h = i;
    }

    public boolean b(long j) {
        return com.hihonor.hianalytics.util.r.b() - this.e > j;
    }

    public n0(String str, int i, String str2, int i2, long j, String str3, String str4) {
        this(str, i, str2, i2, j, str3, str4, null, null);
    }

    public synchronized void a(@NonNull j0 j0Var) {
        try {
            if (j0Var.r()) {
                this.c = j0Var;
            } else {
                j2.e("HaEvent", "updateEventIdAttrs illegal attrs=" + j0Var + ",nowAttrs=" + this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public n0(String str, int i, String str2, int i2, long j, String str3, String str4, String str5, int i3, JSONObject jSONObject, JSONObject jSONObject2) {
        super(0L);
        this.m = 0;
        this.r = 0;
        p0 a2 = j.a(str, i);
        this.b = a2;
        this.c = new j0(a2, jSONObject, jSONObject2);
        this.d = str2;
        this.h = i2;
        this.e = j;
        this.g = str3;
        this.i = 0;
        this.j = str4;
        this.l = str5;
        this.m = i3;
    }

    public void a(@NonNull p0 p0Var) {
        this.b = p0Var;
    }

    public n0(String str, int i, String str2, int i2, long j, String str3, String str4, Map<String, String> map, Map<String, String> map2) {
        super(0L);
        this.m = 0;
        this.r = 0;
        p0 a2 = j.a(str, i);
        this.b = a2;
        this.c = new j0(a2, com.hihonor.hianalytics.util.l.a(map, true), com.hihonor.hianalytics.util.l.a(map2, true));
        this.d = str2;
        this.h = i2;
        this.e = j;
        this.g = str3;
        this.i = 0;
        this.j = str4;
        if (i == 0 && f.i(str, "oper")) {
            l1 c = k1.a().c(str, j);
            this.l = c.b();
            this.m = c.c() ? 1 : 2;
        }
    }

    public void a(String str) {
        this.k = str;
    }

    public void a(String str, int i) {
        this.j = str;
        this.r = i;
    }
}
