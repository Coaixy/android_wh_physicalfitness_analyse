package com.xiaomi.push;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cd {

    /* renamed from: a, reason: collision with other field name */
    private long f220a;

    /* renamed from: a, reason: collision with other field name */
    public String f221a;

    /* renamed from: b, reason: collision with other field name */
    public String f223b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    protected String h;
    private String i;

    /* renamed from: a, reason: collision with other field name */
    private ArrayList<ck> f222a = new ArrayList<>();

    /* renamed from: a, reason: collision with root package name */
    private double f12100a = 0.1d;
    private String j = "s.mi1.cc";
    private long b = 86400000;

    public cd(String str) {
        this.f221a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f220a = System.currentTimeMillis();
        this.f222a.add(new ck(str, -1));
        this.f221a = ch.m310a();
        this.f223b = str;
    }

    private synchronized void c(String str) {
        Iterator<ck> it = this.f222a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f239a, str)) {
                it.remove();
            }
        }
    }

    public synchronized cd a(JSONObject jSONObject) {
        this.f221a = jSONObject.optString("net");
        this.b = jSONObject.getLong(RemoteMessageConst.TTL);
        this.f12100a = jSONObject.getDouble("pct");
        this.f220a = jSONObject.getLong("ts");
        this.d = jSONObject.optString("city");
        this.c = jSONObject.optString("prv");
        this.g = jSONObject.optString("cty");
        this.e = jSONObject.optString("isp");
        this.f = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        this.f223b = jSONObject.optString("host");
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            a(new ck().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public void b(String str) {
        this.j = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f221a);
        sb.append("\n");
        sb.append(a());
        Iterator<ck> it = this.f222a.iterator();
        while (it.hasNext()) {
            ck next = it.next();
            sb.append("\n");
            sb.append(next.toString());
        }
        sb.append("\n");
        return sb.toString();
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.e)) {
            return "hardcode_isp";
        }
        String a2 = bc.a(new String[]{this.e, this.c, this.d, this.g, this.f}, BundleUtil.UNDERLINE_TAG);
        this.i = a2;
        return a2;
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public boolean c() {
        long j = this.b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f220a;
        if (currentTimeMillis - j2 <= j) {
            return currentTimeMillis - j2 > this.b && this.f221a.startsWith("WIFI-");
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m301a() {
        return a(false);
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (!TextUtils.equals(url.getHost(), this.f223b)) {
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = a(true).iterator();
        while (it.hasNext()) {
            cf a2 = cf.a(it.next(), url.getPort());
            arrayList.add(new URL(url.getProtocol(), a2.m309a(), a2.a(), url.getFile()).toString());
        }
        return arrayList;
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f220a < this.b;
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        String substring;
        try {
            int size = this.f222a.size();
            ck[] ckVarArr = new ck[size];
            this.f222a.toArray(ckVarArr);
            Arrays.sort(ckVarArr);
            arrayList = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                ck ckVar = ckVarArr[i];
                if (z) {
                    substring = ckVar.f239a;
                } else {
                    int indexOf = ckVar.f239a.indexOf(":");
                    substring = indexOf != -1 ? ckVar.f239a.substring(0, indexOf) : ckVar.f239a;
                }
                arrayList.add(substring);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m302a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("net", this.f221a);
            jSONObject.put(RemoteMessageConst.TTL, this.b);
            jSONObject.put("pct", this.f12100a);
            jSONObject.put("ts", this.f220a);
            jSONObject.put("city", this.d);
            jSONObject.put("prv", this.c);
            jSONObject.put("cty", this.g);
            jSONObject.put("isp", this.e);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, this.f);
            jSONObject.put("host", this.f223b);
            jSONObject.put("xf", this.h);
            JSONArray jSONArray = new JSONArray();
            Iterator<ck> it = this.f222a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            jSONObject.put("fbs", jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public void a(double d) {
        this.f12100a = d;
    }

    public void a(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("the duration is invalid ".concat(String.valueOf(j)));
        }
        this.b = j;
    }

    public synchronized void a(ck ckVar) {
        c(ckVar.f239a);
        this.f222a.add(ckVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m303a(String str) {
        a(new ck(str));
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new cc(i, j, j2, exc));
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    public synchronized void a(String str, cc ccVar) {
        Iterator<ck> it = this.f222a.iterator();
        while (it.hasNext()) {
            ck next = it.next();
            if (TextUtils.equals(str, next.f239a)) {
                next.a(ccVar);
                return;
            }
        }
    }

    public synchronized void a(String[] strArr) {
        int i;
        try {
            int size = this.f222a.size() - 1;
            while (true) {
                i = 0;
                if (size < 0) {
                    break;
                }
                int length = strArr.length;
                while (true) {
                    if (i < length) {
                        if (TextUtils.equals(this.f222a.get(size).f239a, strArr[i])) {
                            this.f222a.remove(size);
                            break;
                        }
                        i++;
                    }
                }
                size--;
            }
            Iterator<ck> it = this.f222a.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = it.next().f12107a;
                if (i3 > i2) {
                    i2 = i3;
                }
            }
            while (i < strArr.length) {
                a(new ck(strArr[i], (strArr.length + i2) - i));
                i++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m304a() {
        return TextUtils.equals(this.f221a, ch.m310a());
    }

    public boolean a(cd cdVar) {
        return TextUtils.equals(this.f221a, cdVar.f221a);
    }
}
