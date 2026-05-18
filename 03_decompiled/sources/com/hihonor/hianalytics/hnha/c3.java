package com.hihonor.hianalytics.hnha;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.util.SystemUtils;
import com.huawei.hms.ads.jsb.constant.Constant;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c3 implements r3 {

    /* renamed from: a, reason: collision with root package name */
    private final String f5073a;
    private final List<n0> b;
    private final Set<n0> c;
    private final Set<n0> d;
    private final Map<Integer, Set<n0>> e;
    private final boolean f;
    private List<h3> g;
    private final int h;
    private String i;
    private String j;
    private int k;
    private String l;
    private String m;
    private int n;
    private int o;
    private final List<String> p;
    private final List<n0> q;
    private final List<h3> r;
    private int s;
    private boolean t;

    public c3(String str, @NonNull n0 n0Var, int i) {
        LinkedList linkedList = new LinkedList();
        this.b = linkedList;
        this.c = new HashSet();
        this.d = new HashSet();
        this.e = new HashMap();
        this.p = new LinkedList();
        this.q = new LinkedList();
        this.r = new LinkedList();
        this.s = 0;
        this.t = true;
        this.f5073a = str;
        linkedList.add(n0Var);
        this.h = i;
        this.f = false;
        i();
    }

    private Map<j0, Map<String, Map<String, List<n0>>>> a() {
        Map map;
        HashMap hashMap = new HashMap();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            n0 n0Var = this.b.get(i);
            j0 j = n0Var.j();
            String s = n0Var.s();
            if (s == null || s.isEmpty()) {
                s = "requestIdMapDefault";
            }
            Map map2 = (Map) hashMap.get(j);
            String str = j.o().e.c;
            List list = null;
            if (map2 == null) {
                map2 = new HashMap();
                hashMap.put(j, map2);
                map = null;
            } else {
                map = (Map) map2.get(str);
            }
            if (map == null) {
                map = new HashMap();
                map2.put(str, map);
            } else {
                list = (List) map.get(s);
            }
            if (list == null) {
                list = new LinkedList();
                map.put(s, list);
            }
            list.add(n0Var);
        }
        return hashMap;
    }

    private String b() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(this.b.size());
        sb.append(",");
        sb.append(this.s);
        sb.append(",");
        sb.append(this.f);
        sb.append(",");
        sb.append(e());
        sb.append(",");
        sb.append(this.d.size());
        if (!this.c.isEmpty()) {
            sb.append(",sendEventRegion=");
            sb.append(com.hihonor.hianalytics.util.g.a(new LinkedList(this.c)));
        }
        if (!this.d.isEmpty()) {
            sb.append(",errorEventRegion=");
            sb.append(com.hihonor.hianalytics.util.g.a(new LinkedList(this.d)));
        }
        sb.append(",idsValue=(");
        sb.append(this.i);
        sb.append(",");
        sb.append(this.f5073a);
        sb.append(")");
        return sb.toString();
    }

    private Map<String, String> c() {
        HashMap hashMap = new HashMap();
        hashMap.put("App-Id", this.i);
        hashMap.put("App-Ver", g.d());
        hashMap.put("Sdk-Name", "hianalytics");
        hashMap.put("Sdk-Ver", "1.0.5.300");
        hashMap.put("Device-Type", Build.MODEL);
        if (SystemUtils.o()) {
            hashMap.put("isEncrypt", "false");
        }
        hashMap.put("Request-Id", this.m);
        hashMap.put("Data-Ver", "1");
        hashMap.put("Pkg-Name", g.p());
        hashMap.put("Config-Ver", this.n + "");
        hashMap.put("Device-Group", String.valueOf(this.o));
        j2.a("NewEventSendTask", "headerMap:" + hashMap);
        return hashMap;
    }

    private String d() {
        StringBuilder sb = new StringBuilder();
        int size = this.p.size();
        sb.append(size + 1);
        sb.append("(");
        sb.append(this.m);
        sb.append(",");
        int i = 0;
        while (i < size) {
            sb.append(this.p.get(i));
            sb.append(i == size + (-1) ? ")" : ",");
            i++;
        }
        return sb.toString();
    }

    private int e() {
        List<h3> list = this.g;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private String f() {
        if (TextUtils.isEmpty(this.j)) {
            return "(none)";
        }
        try {
            Uri parse = Uri.parse(this.j);
            String scheme = parse.getScheme();
            int port = parse.getPort();
            String str = "";
            if ("https".equalsIgnoreCase(scheme)) {
                StringBuilder sb = new StringBuilder();
                sb.append("(ssss,");
                sb.append(parse.getHost());
                if (port != 443) {
                    str = "," + port;
                }
                sb.append(str);
                sb.append(")");
                return sb.toString();
            }
            if ("http".equalsIgnoreCase(scheme)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("(nsss,");
                sb2.append(parse.getHost());
                if (port != 443) {
                    str = "," + port;
                }
                sb2.append(str);
                sb2.append(")");
                return sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("(");
            sb3.append(scheme);
            sb3.append(",");
            sb3.append(parse.getHost());
            if (port != 443) {
                str = "," + port;
            }
            sb3.append(str);
            sb3.append(")");
            return sb3.toString();
        } catch (Throwable th) {
            j2.a("NewEventSendTask", "getUrlDesc failE=" + SystemUtils.getDesensitizedException(th));
            return "(fail)";
        }
    }

    private void g() {
        if (this.f) {
            return;
        }
        this.c.removeAll(this.d);
        p2.g().a(new LinkedList(this.c), 30000, null);
        if (this.d.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(this.d);
        for (Map.Entry<Integer, Set<n0>> entry : this.e.entrySet()) {
            Set<n0> value = entry.getValue();
            if (!value.isEmpty()) {
                p2.g().a(new LinkedList(value), entry.getKey().intValue(), null);
                Iterator<n0> it = value.iterator();
                while (it.hasNext()) {
                    hashSet.remove(it.next());
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        p2.g().a(new LinkedList(hashSet), 30004, null);
    }

    private boolean h() {
        return e() > 0;
    }

    private void i() {
        if (this.b.isEmpty()) {
            j2.a("NewEventSendTask", "initUnifyParams eventList is empty");
            return;
        }
        n0 n0Var = this.b.get(0);
        j0 j = n0Var.j();
        this.i = j.c();
        this.j = j.p();
        int o = n0Var.o();
        this.k = o;
        this.l = com.hihonor.hianalytics.util.g.a(o);
    }

    private void j() {
        if (this.f) {
            k.a().e(this.r);
        } else {
            k.a().d(this.q);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i;
        n nVar;
        boolean z;
        long j;
        long j2;
        int i2;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        long a2;
        byte[] bytes;
        byte[] a3;
        long a4;
        String str15;
        String str16;
        String str17;
        StringBuilder sb;
        String str18;
        String str19;
        String str20;
        String str21;
        int i3;
        JSONObject jSONObject;
        JSONArray jSONArray;
        Set<n0> set;
        String str22 = ",reportType=";
        String str23 = ",type=";
        String str24 = ",reportableState=";
        String str25 = ",collectUrl=";
        String str26 = "NewEventSendTask";
        String str27 = ",";
        try {
            j = com.hihonor.hianalytics.util.r.a();
            try {
                this.t = p2.d().i();
                int a5 = p2.d().a(this.i);
                boolean z2 = a5 >= 0 && a5 <= 3;
                try {
                    if (this.k == 2 && z2) {
                        try {
                            if (g.q().length == 0) {
                                new q1(SystemUtils.getContext()).a();
                            }
                        } catch (Throwable th) {
                            th = th;
                            i = a5;
                            str = ",collectUrl=";
                            str3 = ",configVersion=";
                            str4 = ",type=";
                            str2 = ",groupNum=";
                            j2 = 0;
                            str5 = "NewEventSendTask";
                            str6 = ",reportType=";
                            str7 = ",reportableState=";
                            nVar = null;
                            str8 = ",";
                            str9 = ",isAutoEventReport=";
                            z = false;
                            a(z, nVar);
                            String str28 = str5;
                            j2.e(str28, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                        }
                    }
                    try {
                        j2 = com.hihonor.hianalytics.util.r.a() - j;
                        try {
                            com.hihonor.hianalytics.util.h.c();
                            com.hihonor.hianalytics.util.h.d();
                            com.hihonor.hianalytics.util.h.a();
                            try {
                                if (!z2) {
                                    try {
                                        a(false, null);
                                        long a6 = (com.hihonor.hianalytics.util.r.a() - j) - j2;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("data send result=failBySwitch,time=(");
                                        sb2.append(com.hihonor.hianalytics.util.r.b(j2));
                                        sb2.append(",");
                                        sb2.append(com.hihonor.hianalytics.util.r.b(a6));
                                        sb2.append("),eventDesc=");
                                        sb2.append(b());
                                        sb2.append(",collectUrl=");
                                        sb2.append(f());
                                        sb2.append(",isAutoEventReport=");
                                        sb2.append(this.t);
                                        sb2.append(",reportableState=");
                                        sb2.append(a5);
                                        sb2.append(",type=");
                                        sb2.append(this.k);
                                        sb2.append(",reportType=");
                                        sb2.append(this.h);
                                        j2.e("NewEventSendTask", sb2.toString());
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i = a5;
                                        str = ",collectUrl=";
                                        str4 = ",type=";
                                        str2 = ",groupNum=";
                                        str3 = ",configVersion=";
                                        str5 = "NewEventSendTask";
                                        str6 = ",reportType=";
                                        str7 = ",reportableState=";
                                        nVar = null;
                                        str8 = ",";
                                        str9 = ",isAutoEventReport=";
                                        z = false;
                                        a(z, nVar);
                                        String str282 = str5;
                                        j2.e(str282, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                    }
                                }
                                try {
                                    if (this.b.isEmpty()) {
                                        a(false, null);
                                        j2.a("NewEventSendTask", "data send result=failByNoStat,time=(" + com.hihonor.hianalytics.util.r.b(j2) + "," + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),eventDesc=" + b() + ",collectUrl=" + f() + ",isAutoEventReport=" + this.t + ",reportableState=" + a5 + ",type=" + this.k + ",reportType=" + this.h);
                                        return;
                                    }
                                    Map<j0, Map<String, Map<String, List<n0>>>> a7 = a();
                                    this.m = UUID.randomUUID().toString().replace("-", "") + "-" + com.hihonor.hianalytics.util.r.a("yyyyMMddHHmmss") + "-" + this.h;
                                    this.n = p2.b().d();
                                    this.o = p2.d().d();
                                    Map<String, String> c = c();
                                    JSONObject jSONObject2 = new JSONObject();
                                    JSONArray jSONArray2 = new JSONArray();
                                    jSONObject2.put("data", jSONArray2);
                                    for (Map.Entry<j0, Map<String, Map<String, List<n0>>>> entry : a7.entrySet()) {
                                        try {
                                            j0 key = entry.getKey();
                                            for (Map.Entry<String, Map<String, List<n0>>> entry2 : entry.getValue().entrySet()) {
                                                for (Map.Entry<String, List<n0>> entry3 : entry2.getValue().entrySet()) {
                                                    List<n0> value = entry3.getValue();
                                                    Map<String, String> map = c;
                                                    try {
                                                    } catch (JSONException e) {
                                                        e = e;
                                                        i2 = a5;
                                                        jSONObject = jSONObject2;
                                                        str10 = str22;
                                                        str11 = str23;
                                                        str12 = str24;
                                                    }
                                                    try {
                                                        JSONObject jSONObject3 = new JSONObject(key.g());
                                                        try {
                                                            jSONObject = jSONObject2;
                                                            i2 = a5;
                                                            jSONArray = jSONArray2;
                                                            str10 = str22;
                                                            str8 = str27;
                                                            str11 = str23;
                                                            str13 = str26;
                                                            str12 = str24;
                                                            str14 = str25;
                                                            try {
                                                                a(jSONObject3, key, entry2.getKey(), entry3.getKey(), value);
                                                                jSONArray.put(jSONObject3);
                                                                value = value;
                                                                try {
                                                                    this.c.addAll(value);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    try {
                                                                        j2.g(str13, "data send otherFailE=" + SystemUtils.getDesensitizedException(th));
                                                                        set = this.d;
                                                                        set.addAll(value);
                                                                        jSONArray2 = jSONArray;
                                                                        str27 = str8;
                                                                        str26 = str13;
                                                                        str25 = str14;
                                                                        str22 = str10;
                                                                        str23 = str11;
                                                                        c = map;
                                                                        str24 = str12;
                                                                        jSONObject2 = jSONObject;
                                                                        a5 = i2;
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        str5 = str13;
                                                                        str = str14;
                                                                        str9 = ",isAutoEventReport=";
                                                                        str6 = str10;
                                                                        str4 = str11;
                                                                        str2 = ",groupNum=";
                                                                        str3 = ",configVersion=";
                                                                        str7 = str12;
                                                                        i = i2;
                                                                        nVar = null;
                                                                        z = false;
                                                                        a(z, nVar);
                                                                        String str2822 = str5;
                                                                        j2.e(str2822, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                                    }
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                value = value;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            i2 = a5;
                                                            jSONObject = jSONObject2;
                                                            str10 = str22;
                                                            str11 = str23;
                                                            str12 = str24;
                                                            value = value;
                                                            jSONArray = jSONArray2;
                                                            str8 = str27;
                                                            str13 = str26;
                                                            str14 = str25;
                                                        }
                                                    } catch (JSONException e2) {
                                                        e = e2;
                                                        i2 = a5;
                                                        jSONObject = jSONObject2;
                                                        str10 = str22;
                                                        str11 = str23;
                                                        str12 = str24;
                                                        value = value;
                                                        jSONArray = jSONArray2;
                                                        str8 = str27;
                                                        str13 = str26;
                                                        str14 = str25;
                                                        j2.g(str13, "data send idsJsonFailE=" + SystemUtils.getDesensitizedException(e));
                                                        a(34006, value, true);
                                                        set = this.d;
                                                        set.addAll(value);
                                                        jSONArray2 = jSONArray;
                                                        str27 = str8;
                                                        str26 = str13;
                                                        str25 = str14;
                                                        str22 = str10;
                                                        str23 = str11;
                                                        c = map;
                                                        str24 = str12;
                                                        jSONObject2 = jSONObject;
                                                        a5 = i2;
                                                    }
                                                    jSONArray2 = jSONArray;
                                                    str27 = str8;
                                                    str26 = str13;
                                                    str25 = str14;
                                                    str22 = str10;
                                                    str23 = str11;
                                                    c = map;
                                                    str24 = str12;
                                                    jSONObject2 = jSONObject;
                                                    a5 = i2;
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            i2 = a5;
                                            str10 = str22;
                                            str11 = str23;
                                            str12 = str24;
                                            str8 = str27;
                                            str13 = str26;
                                            str14 = str25;
                                            str5 = str13;
                                            str = str14;
                                            str9 = ",isAutoEventReport=";
                                            str6 = str10;
                                            str4 = str11;
                                            str2 = ",groupNum=";
                                            str3 = ",configVersion=";
                                            str7 = str12;
                                            i = i2;
                                            nVar = null;
                                            z = false;
                                            a(z, nVar);
                                            String str28222 = str5;
                                            j2.e(str28222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                        }
                                    }
                                    i2 = a5;
                                    Map<String, String> map2 = c;
                                    JSONObject jSONObject4 = jSONObject2;
                                    str10 = str22;
                                    str11 = str23;
                                    str12 = str24;
                                    str8 = str27;
                                    str13 = str26;
                                    str14 = str25;
                                    if (this.c.isEmpty()) {
                                        try {
                                            a(false, null);
                                            long a8 = (com.hihonor.hianalytics.util.r.a() - j) - j2;
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append("data send result=failByEmpty,time=(");
                                            sb3.append(com.hihonor.hianalytics.util.r.b(j2));
                                            sb3.append(str8);
                                            sb3.append(com.hihonor.hianalytics.util.r.b(a8));
                                            sb3.append("),reqID=");
                                            sb3.append(d());
                                            sb3.append(",eventDesc=");
                                            sb3.append(b());
                                            sb3.append(str14);
                                            sb3.append(f());
                                            str21 = ",configVersion=";
                                            try {
                                                sb3.append(str21);
                                                sb3.append(this.n);
                                                str20 = ",groupNum=";
                                                try {
                                                    sb3.append(str20);
                                                    sb3.append(this.o);
                                                    sb3.append(",isAutoEventReport=");
                                                    sb3.append(this.t);
                                                    str7 = str12;
                                                    try {
                                                        sb3.append(str7);
                                                        i3 = i2;
                                                        try {
                                                            sb3.append(i3);
                                                            str19 = str11;
                                                            try {
                                                                sb3.append(str19);
                                                                sb3.append(this.k);
                                                                str18 = str10;
                                                                try {
                                                                    sb3.append(str18);
                                                                    sb3.append(this.h);
                                                                    j2.e(str13, sb3.toString());
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    str = str14;
                                                                    nVar = null;
                                                                    z = false;
                                                                    str3 = str21;
                                                                    str2 = str20;
                                                                    str9 = ",isAutoEventReport=";
                                                                    String str29 = str19;
                                                                    i = i3;
                                                                    str5 = str13;
                                                                    str6 = str18;
                                                                    str4 = str29;
                                                                    a(z, nVar);
                                                                    String str282222 = str5;
                                                                    j2.e(str282222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                str18 = str10;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            str18 = str10;
                                                            str19 = str11;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        str18 = str10;
                                                        str19 = str11;
                                                        i3 = i2;
                                                        str = str14;
                                                        nVar = null;
                                                        z = false;
                                                        str3 = str21;
                                                        str2 = str20;
                                                        str9 = ",isAutoEventReport=";
                                                        String str292 = str19;
                                                        i = i3;
                                                        str5 = str13;
                                                        str6 = str18;
                                                        str4 = str292;
                                                        a(z, nVar);
                                                        String str2822222 = str5;
                                                        j2.e(str2822222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    str18 = str10;
                                                    str19 = str11;
                                                    str7 = str12;
                                                    i3 = i2;
                                                    str = str14;
                                                    nVar = null;
                                                    z = false;
                                                    str3 = str21;
                                                    str2 = str20;
                                                    str9 = ",isAutoEventReport=";
                                                    String str2922 = str19;
                                                    i = i3;
                                                    str5 = str13;
                                                    str6 = str18;
                                                    str4 = str2922;
                                                    a(z, nVar);
                                                    String str28222222 = str5;
                                                    j2.e(str28222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                str18 = str10;
                                                str19 = str11;
                                                str20 = ",groupNum=";
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            str18 = str10;
                                            str19 = str11;
                                            str20 = ",groupNum=";
                                            str21 = ",configVersion=";
                                        }
                                    } else {
                                        str7 = str12;
                                        try {
                                            a2 = (com.hihonor.hianalytics.util.r.a() - j) - j2;
                                            try {
                                                bytes = jSONObject4.toString().getBytes(i.f5086a);
                                                a3 = com.hihonor.hianalytics.util.k.a(bytes);
                                                a4 = ((com.hihonor.hianalytics.util.r.a() - j) - j2) - a2;
                                                j();
                                            } catch (Throwable th15) {
                                                th = th15;
                                                str3 = ",configVersion=";
                                                str2 = ",groupNum=";
                                                str6 = str10;
                                                str = str14;
                                                str9 = ",isAutoEventReport=";
                                                str4 = str11;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            str3 = ",configVersion=";
                                            str2 = ",groupNum=";
                                            str = str14;
                                            str9 = ",isAutoEventReport=";
                                            i = i2;
                                            str5 = str13;
                                            str6 = str10;
                                            str4 = str11;
                                        }
                                        try {
                                            try {
                                                i2 = i2;
                                                try {
                                                    str12 = str7;
                                                    try {
                                                        try {
                                                            n a9 = k.b().a(new m(this.j, map2, this.k, a3));
                                                            long a10 = (((com.hihonor.hianalytics.util.r.a() - j) - j2) - a2) - a4;
                                                            if (this.f) {
                                                                str15 = ",configVersion=";
                                                                str16 = ",groupNum=";
                                                                str17 = str14;
                                                            } else {
                                                                try {
                                                                    str16 = ",groupNum=";
                                                                    try {
                                                                        str15 = ",configVersion=";
                                                                        try {
                                                                            str17 = str14;
                                                                            try {
                                                                                p2.g().a(this.i, this.j, this.k, this.h, a9.d, com.hihonor.hianalytics.util.r.c(a10));
                                                                            } catch (Throwable th17) {
                                                                                th = th17;
                                                                                str5 = str13;
                                                                                str6 = str10;
                                                                                str4 = str11;
                                                                                str9 = ",isAutoEventReport=";
                                                                                str2 = str16;
                                                                                str3 = str15;
                                                                                str = str17;
                                                                                str7 = str12;
                                                                                i = i2;
                                                                                nVar = null;
                                                                                z = false;
                                                                                a(z, nVar);
                                                                                String str282222222 = str5;
                                                                                j2.e(str282222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                                            }
                                                                        } catch (Throwable th18) {
                                                                            th = th18;
                                                                            str17 = str14;
                                                                            str5 = str13;
                                                                            str6 = str10;
                                                                            str4 = str11;
                                                                            str9 = ",isAutoEventReport=";
                                                                            str2 = str16;
                                                                            str3 = str15;
                                                                            str = str17;
                                                                            str7 = str12;
                                                                            i = i2;
                                                                            nVar = null;
                                                                            z = false;
                                                                            a(z, nVar);
                                                                            String str2822222222 = str5;
                                                                            j2.e(str2822222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                                        }
                                                                    } catch (Throwable th19) {
                                                                        th = th19;
                                                                        str15 = ",configVersion=";
                                                                    }
                                                                } catch (Throwable th20) {
                                                                    th = th20;
                                                                    str15 = ",configVersion=";
                                                                    str16 = ",groupNum=";
                                                                }
                                                            }
                                                            a(a9.d(), a9);
                                                            long a11 = ((((com.hihonor.hianalytics.util.r.a() - j) - j2) - a2) - a4) - a10;
                                                            sb = new StringBuilder();
                                                            sb.append("data send result=");
                                                            sb.append(a9.d());
                                                            sb.append(",time=(");
                                                            sb.append(com.hihonor.hianalytics.util.r.b(j2));
                                                            sb.append(str8);
                                                            sb.append(com.hihonor.hianalytics.util.r.b(a2));
                                                            sb.append(str8);
                                                            sb.append(com.hihonor.hianalytics.util.r.b(a4));
                                                            sb.append(str8);
                                                            sb.append(com.hihonor.hianalytics.util.r.b(a10));
                                                            sb.append(str8);
                                                            sb.append(com.hihonor.hianalytics.util.r.b(a11));
                                                            sb.append("),reqID=");
                                                            sb.append(d());
                                                            sb.append(",eventDesc=");
                                                            sb.append(b());
                                                            sb.append(",srcDataLen=");
                                                            sb.append(bytes.length);
                                                            sb.append(",compressDataLen=");
                                                            sb.append(a3.length);
                                                            sb.append(",response=");
                                                            sb.append(a9);
                                                            str = str17;
                                                            try {
                                                                sb.append(str);
                                                                sb.append(f());
                                                                str3 = str15;
                                                                try {
                                                                    sb.append(str3);
                                                                    sb.append(this.n);
                                                                    str2 = str16;
                                                                } catch (Throwable th21) {
                                                                    th = th21;
                                                                    str5 = str13;
                                                                    str6 = str10;
                                                                    str4 = str11;
                                                                    str9 = ",isAutoEventReport=";
                                                                    str2 = str16;
                                                                    str7 = str12;
                                                                    i = i2;
                                                                    nVar = null;
                                                                    z = false;
                                                                    a(z, nVar);
                                                                    String str28222222222 = str5;
                                                                    j2.e(str28222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                                }
                                                            } catch (Throwable th22) {
                                                                th = th22;
                                                                str5 = str13;
                                                                str6 = str10;
                                                                str4 = str11;
                                                                str9 = ",isAutoEventReport=";
                                                                str2 = str16;
                                                                str3 = str15;
                                                            }
                                                        } catch (Throwable th23) {
                                                            th = th23;
                                                            str3 = ",configVersion=";
                                                            str2 = ",groupNum=";
                                                            str = str14;
                                                        }
                                                    } catch (Throwable th24) {
                                                        th = th24;
                                                        str3 = ",configVersion=";
                                                        str2 = ",groupNum=";
                                                        str = str14;
                                                        str9 = ",isAutoEventReport=";
                                                    }
                                                } catch (Throwable th25) {
                                                    th = th25;
                                                    str3 = ",configVersion=";
                                                    str2 = ",groupNum=";
                                                    str = str14;
                                                    str9 = ",isAutoEventReport=";
                                                }
                                            } catch (Throwable th26) {
                                                th = th26;
                                                str3 = ",configVersion=";
                                                str2 = ",groupNum=";
                                                i = i2;
                                                str = str14;
                                                str9 = ",isAutoEventReport=";
                                            }
                                        } catch (Throwable th27) {
                                            th = th27;
                                            str3 = ",configVersion=";
                                            str2 = ",groupNum=";
                                            str4 = str11;
                                            str = str14;
                                            str9 = ",isAutoEventReport=";
                                            str6 = str10;
                                            i = i2;
                                            str5 = str13;
                                            nVar = null;
                                            z = false;
                                            a(z, nVar);
                                            String str282222222222 = str5;
                                            j2.e(str282222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                        }
                                        try {
                                            sb.append(str2);
                                            sb.append(this.o);
                                            str9 = ",isAutoEventReport=";
                                            try {
                                                sb.append(str9);
                                                sb.append(this.t);
                                                str7 = str12;
                                                try {
                                                    sb.append(str7);
                                                    i = i2;
                                                    try {
                                                        sb.append(i);
                                                        str4 = str11;
                                                        try {
                                                            sb.append(str4);
                                                            sb.append(this.k);
                                                            str6 = str10;
                                                            try {
                                                                sb.append(str6);
                                                                sb.append(this.h);
                                                                String sb4 = sb.toString();
                                                                str5 = str13;
                                                                try {
                                                                    j2.e(str5, sb4);
                                                                } catch (Throwable th28) {
                                                                    th = th28;
                                                                    nVar = null;
                                                                    z = false;
                                                                    a(z, nVar);
                                                                    String str2822222222222 = str5;
                                                                    j2.e(str2822222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                                }
                                                            } catch (Throwable th29) {
                                                                th = th29;
                                                                str5 = str13;
                                                                nVar = null;
                                                                z = false;
                                                                a(z, nVar);
                                                                String str28222222222222 = str5;
                                                                j2.e(str28222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                            }
                                                        } catch (Throwable th30) {
                                                            th = th30;
                                                            str5 = str13;
                                                            str6 = str10;
                                                        }
                                                    } catch (Throwable th31) {
                                                        th = th31;
                                                        str5 = str13;
                                                        str6 = str10;
                                                        str4 = str11;
                                                        nVar = null;
                                                        z = false;
                                                        a(z, nVar);
                                                        String str282222222222222 = str5;
                                                        j2.e(str282222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                    }
                                                } catch (Throwable th32) {
                                                    th = th32;
                                                    str5 = str13;
                                                    str6 = str10;
                                                    str4 = str11;
                                                    i = i2;
                                                    nVar = null;
                                                    z = false;
                                                    a(z, nVar);
                                                    String str2822222222222222 = str5;
                                                    j2.e(str2822222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                                }
                                            } catch (Throwable th33) {
                                                th = th33;
                                                str5 = str13;
                                                str6 = str10;
                                                str4 = str11;
                                                str7 = str12;
                                                i = i2;
                                                nVar = null;
                                                z = false;
                                                a(z, nVar);
                                                String str28222222222222222 = str5;
                                                j2.e(str28222222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                            }
                                        } catch (Throwable th34) {
                                            th = th34;
                                            str5 = str13;
                                            str6 = str10;
                                            str4 = str11;
                                            str9 = ",isAutoEventReport=";
                                            str7 = str12;
                                            i = i2;
                                            nVar = null;
                                            z = false;
                                            a(z, nVar);
                                            String str282222222222222222 = str5;
                                            j2.e(str282222222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                        }
                                    }
                                } catch (Throwable th35) {
                                    th = th35;
                                    i = a5;
                                    str = str25;
                                    str4 = str23;
                                    str2 = ",groupNum=";
                                    str3 = ",configVersion=";
                                    str5 = str26;
                                    str6 = str22;
                                    str7 = str24;
                                    str8 = str27;
                                    str9 = ",isAutoEventReport=";
                                    nVar = null;
                                    z = false;
                                    a(z, nVar);
                                    String str2822222222222222222 = str5;
                                    j2.e(str2822222222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                                }
                            } catch (Throwable th36) {
                                th = th36;
                            }
                        } catch (Throwable th37) {
                            th = th37;
                            i = a5;
                            str = ",collectUrl=";
                            str3 = ",configVersion=";
                            str4 = ",type=";
                            str2 = ",groupNum=";
                        }
                    } catch (Throwable th38) {
                        th = th38;
                        i = a5;
                        str = ",collectUrl=";
                        str3 = ",configVersion=";
                        str4 = ",type=";
                        str2 = ",groupNum=";
                        str5 = "NewEventSendTask";
                        str6 = ",reportType=";
                        str7 = ",reportableState=";
                        str8 = ",";
                        str9 = ",isAutoEventReport=";
                        nVar = null;
                        z = false;
                        j2 = 0;
                        a(z, nVar);
                        String str28222222222222222222 = str5;
                        j2.e(str28222222222222222222, "data send result=failByError,time=(" + com.hihonor.hianalytics.util.r.b(j2) + str8 + com.hihonor.hianalytics.util.r.b((com.hihonor.hianalytics.util.r.a() - j) - j2) + "),reqID=" + d() + ",eventDesc=" + b() + str + f() + str3 + this.n + str2 + this.o + str9 + this.t + str7 + i + str4 + this.k + str6 + this.h + ",e=" + SystemUtils.getDesensitizedException(th));
                    }
                } catch (Throwable th39) {
                    th = th39;
                    str = ",collectUrl=";
                    str2 = ",groupNum=";
                    i = a5;
                    str5 = "NewEventSendTask";
                    str3 = ",configVersion=";
                    str4 = ",type=";
                    str7 = ",reportableState=";
                    str6 = ",reportType=";
                }
            } catch (Throwable th40) {
                th = th40;
                str = ",collectUrl=";
                str2 = ",groupNum=";
                str3 = ",configVersion=";
                str4 = ",type=";
                str5 = "NewEventSendTask";
                str6 = ",reportType=";
                str7 = ",reportableState=";
                str8 = ",";
                str9 = ",isAutoEventReport=";
                i = 0;
            }
        } catch (Throwable th41) {
            th = th41;
            str = ",collectUrl=";
            str2 = ",groupNum=";
            str3 = ",configVersion=";
            str4 = ",type=";
            str5 = "NewEventSendTask";
            str6 = ",reportType=";
            str7 = ",reportableState=";
            str8 = ",";
            str9 = ",isAutoEventReport=";
            i = 0;
            nVar = null;
            z = false;
            j = 0;
        }
    }

    public c3(String str, @NonNull List<n0> list, int i) {
        this.b = new LinkedList();
        this.c = new HashSet();
        this.d = new HashSet();
        this.e = new HashMap();
        this.p = new LinkedList();
        this.q = new LinkedList();
        this.r = new LinkedList();
        this.s = 0;
        this.t = true;
        this.f5073a = str;
        for (n0 n0Var : list) {
            if (n0Var != null) {
                this.b.add(n0Var);
            }
        }
        this.h = i;
        this.f = false;
        i();
    }

    private void a(int i, @NonNull List<n0> list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        Set<n0> set = this.e.get(Integer.valueOf(i));
        if (set == null) {
            set = new HashSet<>();
            this.e.put(Integer.valueOf(i), set);
        }
        set.addAll(list);
        if (z) {
            for (Map.Entry<Integer, Set<n0>> entry : this.e.entrySet()) {
                if (entry.getKey().intValue() != i) {
                    Set<n0> value = entry.getValue();
                    Iterator<n0> it = list.iterator();
                    while (it.hasNext()) {
                        value.remove(it.next());
                    }
                }
            }
        }
    }

    private void b(n nVar) {
        if (nVar == null || !nVar.c()) {
            return;
        }
        p2.d().a(this.i, nVar.b());
    }

    private void c(boolean z) {
        int i;
        com.hihonor.hianalytics.util.h.e();
        com.hihonor.hianalytics.util.h.b();
        if (z) {
            g();
            return;
        }
        for (n0 n0Var : this.b) {
            int w = n0Var.w();
            if (w == 1) {
                i = 12;
            } else if (w == 2) {
                i = 13;
            }
            n0Var.a(i);
        }
        p2.c().b(this.b);
    }

    public c3(String str, @NonNull List<n0> list, @NonNull List<h3> list2, int i) {
        this.b = new LinkedList();
        this.c = new HashSet();
        this.d = new HashSet();
        this.e = new HashMap();
        this.p = new LinkedList();
        this.q = new LinkedList();
        this.r = new LinkedList();
        this.s = 0;
        this.t = true;
        this.f5073a = str;
        for (n0 n0Var : list) {
            if (n0Var != null) {
                this.b.add(n0Var);
            }
        }
        this.g = list2;
        this.h = i;
        this.f = true;
        i();
    }

    private void a(n nVar) {
        if (nVar == null || TextUtils.isEmpty(nVar.c)) {
            return;
        }
        String str = nVar.c;
        j2.a("NewEventSendTask", "response.content:" + str);
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("data");
            if (optJSONObject != null && !optJSONObject.isNull("configVersion")) {
                if (p2.b().a(optJSONObject.toString())) {
                    u.a("analyticsCloudConfigInfo", optJSONObject.toString());
                    Intent intent = new Intent();
                    intent.setAction("com.hihonor.hianalytics.config.action.DATA_CHANGED");
                    intent.setPackage(g.p());
                    com.hihonor.hianalytics.receiver.a.a(SystemUtils.getApp(), intent);
                    p2.b().n();
                    this.t = p2.d().i();
                    return;
                }
                return;
            }
            j2.a("NewEventSendTask", "checkResponseData ，dataObject is null");
        } catch (Exception e) {
            j2.b("NewEventSendTask", "checkResponseData e:" + SystemUtils.getDesensitizedException(e));
        }
    }

    private void b(boolean z) {
        com.hihonor.hianalytics.util.h.e();
        com.hihonor.hianalytics.util.h.b();
        if (h()) {
            this.s = k.a().c(this.g, z);
        }
    }

    private void a(JSONObject jSONObject, j0 j0Var, String str, String str2, List<n0> list) {
        String str3;
        byte[] bArr;
        List<n0> singletonList;
        int i;
        JSONObject jSONObject2 = jSONObject.getJSONObject("header");
        JSONObject jSONObject3 = jSONObject.getJSONObject("events_common");
        jSONObject.remove("events_common");
        p0 o = j0Var.o();
        String str4 = UUID.randomUUID().toString().replace("-", "") + "-" + this.h + "-" + o.b + "-" + o.c + "-" + list.size();
        String str5 = "requestIdMapDefault".equals(str2) ? str4 + "-2" : str2;
        Pair<String, String> b = k.c().b(this.i, str5);
        if (b != null) {
            str3 = (String) b.first;
            jSONObject2.put("protocol_version", "2");
            jSONObject2.put("deviceinfo_hash", b.second);
        } else {
            Pair<String, String> d = k.c().d();
            String str6 = str5;
            String str7 = (String) d.first;
            String str8 = "requestIdMapDefault".equals(str2) ? str4 + "-1" : str6;
            jSONObject2.put("protocol_version", "1");
            jSONObject2.put("chifer", d.second);
            str5 = str8;
            str3 = str7;
        }
        if (this.f) {
            jSONObject2.put("appid", this.i);
            jSONObject2.put("servicetag", "hianalytics_sdk_tag");
        }
        this.p.add(str5);
        jSONObject2.put("requestid", str5);
        Pair<Long, String> a2 = k.c().a(this.i, jSONObject3.optString(Constant.MAP_KEY_UUID, ""));
        if (a2 != null) {
            jSONObject2.put("timestamp", String.valueOf(a2.first));
            jSONObject2.put("hmac", a2.second);
        }
        jSONObject3.put("processName", str);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("events_common", jSONObject3);
        JSONArray jSONArray = new JSONArray();
        Iterator<n0> it = list.iterator();
        while (it.hasNext()) {
            n0 next = it.next();
            if ("requestIdMapDefault".equals(str2)) {
                this.q.add(next);
            }
            next.e(str5);
            JSONObject jSONObject5 = new JSONObject();
            Iterator<n0> it2 = it;
            try {
                jSONObject5.put("type", this.l);
                jSONObject5.put("eventtime", String.valueOf(next.m()));
                jSONObject5.put("eventtimezone", next.n());
                jSONObject5.put("event", next.i());
                jSONObject5.put("event_session_name", next.t());
                jSONObject5.put("first_session_event", next.v());
                try {
                    try {
                        jSONObject5.put("properties", new JSONObject(next.h()));
                        jSONArray.put(jSONObject5);
                    } catch (Throwable th) {
                        j2.g("NewEventSendTask", "fillBodyAttrs errorEvent=" + next + ",e=" + SystemUtils.getDesensitizedException(th));
                        singletonList = Collections.singletonList(next);
                        i = 34001;
                        a(i, singletonList, false);
                        this.d.add(next);
                        it = it2;
                    }
                } catch (Throwable th2) {
                    j2.g("NewEventSendTask", "fillBodyAttrs errorEvent=" + next + ",contentJsonFormatFailE=" + SystemUtils.getDesensitizedException(th2));
                    singletonList = Collections.singletonList(next);
                    i = 34000;
                }
            } catch (Throwable th3) {
                j2.g("NewEventSendTask", "fillBodyAttrs errorEvent=" + next + ",jsonPutFailE=" + SystemUtils.getDesensitizedException(th3));
                singletonList = Collections.singletonList(next);
                i = 34002;
            }
            it = it2;
        }
        if (jSONArray.length() <= 0) {
            throw new JSONException("eventData empty");
        }
        if (this.f && this.g != null && "requestIdMapDefault".equals(str2)) {
            for (h3 h3Var : this.g) {
                if ("requestIdMapDefault".equals(h3Var.d())) {
                    h3Var.b(str5);
                    this.r.add(h3Var);
                }
            }
        }
        jSONObject4.put("events", jSONArray);
        String str9 = null;
        try {
            bArr = com.hihonor.hianalytics.util.k.a(jSONObject4.toString().getBytes(i.f5086a));
        } catch (Throwable th4) {
            j2.g("NewEventSendTask", "fillBodyAttrs zipDataFailE=" + SystemUtils.getDesensitizedException(th4));
            bArr = null;
        }
        if (bArr == null || bArr.length == 0) {
            a(34003, list, true);
            throw new JSONException("eventData zipFail");
        }
        try {
            str9 = k.c().a(bArr, str3);
        } catch (Throwable th5) {
            j2.g("NewEventSendTask", "fillBodyAttrs encryptNetDataFailE=" + SystemUtils.getDesensitizedException(th5));
        }
        if (TextUtils.isEmpty(str9)) {
            a(str5.endsWith("2") ? 34005 : 34004, list, true);
            throw new JSONException("eventData null");
        }
        jSONObject.put("event", str9);
    }

    private void a(boolean z) {
        int b = k.a().b(this.b, z);
        this.s = b;
        if (b <= 0 || !z) {
            com.hihonor.hianalytics.util.h.e();
            com.hihonor.hianalytics.util.h.b();
        } else {
            g();
            com.hihonor.hianalytics.util.h.f(this.b.size());
            com.hihonor.hianalytics.util.h.b(this.d.size());
        }
    }

    private void a(boolean z, n nVar) {
        if (this.f) {
            b(z);
        } else if (this.h == 1) {
            c(z);
        } else {
            a(z);
        }
        b(nVar);
        a(nVar);
    }
}
