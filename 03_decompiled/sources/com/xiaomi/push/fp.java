package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.obs.services.internal.Constants;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class fp {

    /* renamed from: a, reason: collision with other field name */
    public static final DateFormat f499a;
    private static long b;
    private static String c;

    /* renamed from: a, reason: collision with other field name */
    public long f501a;

    /* renamed from: a, reason: collision with other field name */
    private ft f502a;

    /* renamed from: a, reason: collision with other field name */
    private List<fm> f503a;

    /* renamed from: a, reason: collision with other field name */
    private final Map<String, Object> f504a;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;

    /* renamed from: a, reason: collision with root package name */
    protected static final String f12212a = Locale.getDefault().getLanguage().toLowerCase();

    /* renamed from: b, reason: collision with other field name */
    private static String f500b = null;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(Constants.EXPIRATION_DATE_FORMATTER);
        f499a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        c = fy.a(5) + "-";
        b = 0L;
    }

    public fp() {
        this.d = f500b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f503a = new CopyOnWriteArrayList();
        this.f504a = new HashMap();
        this.f502a = null;
    }

    public static synchronized String i() {
        String sb;
        synchronized (fp.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c);
            long j = b;
            b = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    public static String q() {
        return f12212a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.d)) {
            bundle.putString("ext_ns", this.d);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundle.putString("ext_from", this.g);
        }
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("ext_to", this.f);
        }
        if (!TextUtils.isEmpty(this.e)) {
            bundle.putString("ext_pkt_id", this.e);
        }
        if (!TextUtils.isEmpty(this.h)) {
            bundle.putString("ext_chid", this.h);
        }
        ft ftVar = this.f502a;
        if (ftVar != null) {
            bundle.putBundle("ext_ERROR", ftVar.a());
        }
        List<fm> list = this.f503a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<fm> it = this.f503a.iterator();
            int i = 0;
            while (it.hasNext()) {
                Bundle a2 = it.next().a();
                if (a2 != null) {
                    bundleArr[i] = a2;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: a */
    public abstract String mo514a();

    public synchronized Collection<String> b() {
        if (this.f504a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f504a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            fp fpVar = (fp) obj;
            ft ftVar = this.f502a;
            if (ftVar == null ? fpVar.f502a != null : !ftVar.equals(fpVar.f502a)) {
                return false;
            }
            String str = this.g;
            if (str == null ? fpVar.g != null : !str.equals(fpVar.g)) {
                return false;
            }
            if (!this.f503a.equals(fpVar.f503a)) {
                return false;
            }
            String str2 = this.e;
            if (str2 == null ? fpVar.e != null : !str2.equals(fpVar.e)) {
                return false;
            }
            String str3 = this.h;
            if (str3 == null ? fpVar.h != null : !str3.equals(fpVar.h)) {
                return false;
            }
            Map<String, Object> map = this.f504a;
            if (map == null ? fpVar.f504a != null : !map.equals(fpVar.f504a)) {
                return false;
            }
            String str4 = this.f;
            if (str4 == null ? fpVar.f != null : !str4.equals(fpVar.f)) {
                return false;
            }
            String str5 = this.d;
            String str6 = fpVar.d;
            if (str5 == null ? str6 == null : str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.d;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.e;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.g;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.h;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f503a.hashCode()) * 31) + this.f504a.hashCode()) * 31;
        ft ftVar = this.f502a;
        return hashCode5 + (ftVar != null ? ftVar.hashCode() : 0);
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.e)) {
            return null;
        }
        if (this.e == null) {
            this.e = i();
        }
        return this.e;
    }

    public String k() {
        return this.h;
    }

    public String l() {
        return this.f;
    }

    public String m() {
        return this.g;
    }

    public String n() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.String o() {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.fp.o():java.lang.String");
    }

    public String p() {
        return this.d;
    }

    public fp(Bundle bundle) {
        this.d = f500b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f503a = new CopyOnWriteArrayList();
        this.f504a = new HashMap();
        this.f502a = null;
        this.f = bundle.getString("ext_to");
        this.g = bundle.getString("ext_from");
        this.h = bundle.getString("ext_chid");
        this.e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f503a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                fm a2 = fm.a((Bundle) parcelable);
                if (a2 != null) {
                    this.f503a.add(a2);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f502a = new ft(bundle2);
        }
    }

    public fm a(String str) {
        return a(str, null);
    }

    public void k(String str) {
        this.e = str;
    }

    public void l(String str) {
        this.h = str;
    }

    public void m(String str) {
        this.f = str;
    }

    public void n(String str) {
        this.g = str;
    }

    public void o(String str) {
        this.i = str;
    }

    public fm a(String str, String str2) {
        for (fm fmVar : this.f503a) {
            if (str2 == null || str2.equals(fmVar.b())) {
                if (str.equals(fmVar.m511a())) {
                    return fmVar;
                }
            }
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public ft m515a() {
        return this.f502a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Object m516a(String str) {
        Map<String, Object> map = this.f504a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Collection<fm> m517a() {
        if (this.f503a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f503a));
    }

    public void a(fm fmVar) {
        this.f503a.add(fmVar);
    }

    public void a(ft ftVar) {
        this.f502a = ftVar;
    }
}
