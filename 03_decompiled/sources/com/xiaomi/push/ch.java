package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.amap.api.services.district.DistrictSearchQuery;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ch {

    /* renamed from: a, reason: collision with root package name */
    protected static Context f12103a;

    /* renamed from: a, reason: collision with other field name */
    private static a f226a;

    /* renamed from: a, reason: collision with other field name */
    private static ch f227a;
    private static String c;
    private static String d;

    /* renamed from: a, reason: collision with other field name */
    private long f229a;

    /* renamed from: a, reason: collision with other field name */
    private cg f230a;

    /* renamed from: a, reason: collision with other field name */
    protected b f231a;

    /* renamed from: a, reason: collision with other field name */
    private String f232a;

    /* renamed from: a, reason: collision with other field name */
    protected final Map<String, ce> f233a;

    /* renamed from: b, reason: collision with other field name */
    private final long f234b;

    /* renamed from: b, reason: collision with other field name */
    private String f235b;

    /* renamed from: c, reason: collision with other field name */
    private long f236c;
    protected static final Map<String, cd> b = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    protected static boolean f228a = false;

    public interface a {
        ch a(Context context, cg cgVar, b bVar, String str);
    }

    public interface b {
        String a(String str);
    }

    public ch(Context context, cg cgVar, b bVar, String str) {
        this(context, cgVar, bVar, str, null, null);
    }

    private String f() {
        return "host_fallbacks";
    }

    private String g() {
        try {
            PackageInfo packageInfo = f12103a.getPackageManager().getPackageInfo(f12103a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public cd m312a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return a(new URL(str).getHost(), true);
    }

    public cd b(String str) {
        return a(str, true);
    }

    public cd c(String str) {
        ce ceVar;
        cd a2;
        synchronized (this.f233a) {
            m316a();
            ceVar = this.f233a.get(str);
        }
        if (ceVar == null || (a2 = ceVar.a()) == null) {
            return null;
        }
        return a2;
    }

    public cd d(String str) {
        cd cdVar;
        Map<String, cd> map = b;
        synchronized (map) {
            cdVar = map.get(str);
        }
        return cdVar;
    }

    public cd e(String str) {
        if (System.currentTimeMillis() - this.f236c <= this.f229a * 60000) {
            return null;
        }
        this.f236c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        cd cdVar = a(arrayList).get(0);
        if (cdVar != null) {
            this.f229a = 0L;
            return cdVar;
        }
        long j = this.f229a;
        if (j >= 15) {
            return null;
        }
        this.f229a = j + 1;
        return null;
    }

    public ch(Context context, cg cgVar, b bVar, String str, String str2, String str3) {
        this.f233a = new HashMap();
        this.f232a = "0";
        this.f229a = 0L;
        this.f234b = 15L;
        this.f236c = 0L;
        this.f235b = "isp_prov_city_country_ip";
        this.f231a = bVar;
        this.f230a = cgVar == null ? new cg() { // from class: com.xiaomi.push.ch.1
            @Override // com.xiaomi.push.cg
            public boolean a(String str4) {
                return true;
            }
        } : cgVar;
        this.f232a = str;
        c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? g() : str3;
    }

    public cd a(String str, boolean z) {
        cd e;
        com.xiaomi.channel.commonutils.logger.b.b("HostManager", "-->getFallbacksByHost(): host=", str, ", fetchRemoteIfNeed=", Boolean.valueOf(z));
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f230a.a(str)) {
            return null;
        }
        cd c2 = c(str);
        return (c2 == null || !c2.b()) ? (z && av.m234a(f12103a) && (e = e(str)) != null) ? e : new cd(str, c2) { // from class: com.xiaomi.push.ch.2

            /* renamed from: a, reason: collision with root package name */
            cd f12105a;
            final /* synthetic */ cd b;

            {
                this.b = c2;
                this.f12105a = c2;
                ((cd) this).f223b = ((cd) this).f223b;
                if (c2 != null) {
                    this.f = c2.f;
                }
            }

            @Override // com.xiaomi.push.cd
            public synchronized ArrayList<String> a(boolean z2) {
                ArrayList<String> arrayList;
                try {
                    arrayList = new ArrayList<>();
                    cd cdVar = this.f12105a;
                    if (cdVar != null) {
                        arrayList.addAll(cdVar.a(true));
                    }
                    Map<String, cd> map = ch.b;
                    synchronized (map) {
                        try {
                            cd cdVar2 = map.get(((cd) this).f223b);
                            if (cdVar2 != null) {
                                Iterator<String> it = cdVar2.a(true).iterator();
                                while (it.hasNext()) {
                                    String next = it.next();
                                    if (arrayList.indexOf(next) == -1) {
                                        arrayList.add(next);
                                    }
                                }
                                arrayList.remove(((cd) this).f223b);
                                arrayList.add(((cd) this).f223b);
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
                return arrayList;
            }

            @Override // com.xiaomi.push.cd
            public boolean b() {
                return false;
            }

            @Override // com.xiaomi.push.cd
            public synchronized void a(String str2, cc ccVar) {
                cd cdVar = this.f12105a;
                if (cdVar != null) {
                    cdVar.a(str2, ccVar);
                }
            }
        } : c2;
    }

    public String b() {
        return "resolver.msg.xiaomi.net";
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f233a) {
            try {
                for (Map.Entry<String, ce> entry : this.f233a.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append(":\n");
                    sb.append(entry.getValue().toString());
                    sb.append("\n");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    public String d() {
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        File file;
        try {
            file = new File(f12103a.getFilesDir(), f());
        } catch (Throwable th) {
            th = th;
            bufferedInputStream = null;
            fileInputStream = null;
        }
        if (!file.isFile()) {
            x.a((Closeable) null);
            x.a((Closeable) null);
            return null;
        }
        fileInputStream = new FileInputStream(file);
        try {
            bufferedInputStream = new BufferedInputStream(fileInputStream);
            try {
                String str = new String(h.a(m311a(), x.a((InputStream) bufferedInputStream)), StandardCharsets.UTF_8);
                com.xiaomi.channel.commonutils.logger.b.b("load host fallbacks = ".concat(str));
                return str;
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.xiaomi.channel.commonutils.logger.b.m131a("load host exception " + th.getMessage());
                    return null;
                } finally {
                    x.a((Closeable) bufferedInputStream);
                    x.a((Closeable) fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
        }
    }

    public String e() {
        if ("com.xiaomi.xmsf".equals(c)) {
            return c;
        }
        return c + ":pushservice";
    }

    public static synchronized ch a() {
        ch chVar;
        synchronized (ch.class) {
            chVar = f227a;
            if (chVar == null) {
                throw new IllegalStateException("the host manager is not initialized yet.");
            }
        }
        return chVar;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m317b() {
        ArrayList<String> arrayList;
        synchronized (this.f233a) {
            try {
                m316a();
                arrayList = new ArrayList<>(this.f233a.keySet());
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ce ceVar = this.f233a.get(arrayList.get(size));
                    if (ceVar != null && ceVar.a() != null) {
                        arrayList.remove(size);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<cd> a2 = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (a2.get(i) != null) {
                a(arrayList.get(i), a2.get(i));
            }
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m319c() {
        FileOutputStream fileOutputStream;
        Closeable closeable;
        BufferedOutputStream bufferedOutputStream;
        Exception e;
        synchronized (this.f233a) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    String jSONObject = m313a().toString();
                    com.xiaomi.channel.commonutils.logger.b.b("persist host fallbacks = ".concat(String.valueOf(jSONObject)));
                    if (TextUtils.isEmpty(jSONObject)) {
                        fileOutputStream = null;
                    } else {
                        fileOutputStream = f12103a.openFileOutput(f(), 0);
                        try {
                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                            try {
                                bufferedOutputStream.write(h.b(m311a(), jSONObject.getBytes(StandardCharsets.UTF_8)));
                                bufferedOutputStream.flush();
                                bufferedOutputStream2 = bufferedOutputStream;
                            } catch (Exception e2) {
                                e = e2;
                                com.xiaomi.channel.commonutils.logger.b.m131a("persist bucket failure: " + e.getMessage());
                                x.a(bufferedOutputStream);
                                x.a(fileOutputStream);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            bufferedOutputStream = null;
                            e = e;
                            com.xiaomi.channel.commonutils.logger.b.m131a("persist bucket failure: " + e.getMessage());
                            x.a(bufferedOutputStream);
                            x.a(fileOutputStream);
                        } catch (Throwable th) {
                            th = th;
                            closeable = null;
                            th = th;
                            x.a(closeable);
                            x.a(fileOutputStream);
                            throw th;
                        }
                    }
                    x.a(bufferedOutputStream2);
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream = null;
                    bufferedOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    closeable = null;
                }
                x.a(fileOutputStream);
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m320d() {
        String e = e();
        try {
            File file = new File(f12103a.getFilesDir(), e);
            if (!file.exists()) {
                com.xiaomi.channel.commonutils.logger.b.b("Old host fallbacks file " + e + " does not exist.");
                return;
            }
            boolean delete = file.delete();
            StringBuilder sb = new StringBuilder("Delete old host fallbacks file ");
            sb.append(e);
            sb.append(delete ? " successful." : " failed.");
            com.xiaomi.channel.commonutils.logger.b.m131a(sb.toString());
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Delete old host fallbacks file " + e + " error: " + e2.getMessage());
        }
    }

    /* renamed from: e, reason: collision with other method in class */
    public void m321e() {
        String next;
        synchronized (this.f233a) {
            try {
                Iterator<ce> it = this.f233a.values().iterator();
                while (it.hasNext()) {
                    it.next().a(true);
                }
                while (true) {
                    Iterator<String> it2 = this.f233a.keySet().iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (this.f233a.get(next).m306a().isEmpty()) {
                            break;
                        }
                    }
                    this.f233a.remove(next);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m310a() {
        if (f12103a == null) {
            return "unknown";
        }
        try {
            aw m227a = av.m227a();
            if (m227a == null) {
                return "unknown";
            }
            if (m227a.a() == 1) {
                return "WIFI-UNKNOWN";
            }
            return m227a.m237a() + "-" + m227a.m239b();
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m318b(String str) {
        synchronized (this.f233a) {
            try {
                this.f233a.clear();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ver") != 2) {
                    throw new JSONException("Bad version");
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        ce a2 = new ce().a(optJSONArray.getJSONObject(i));
                        this.f233a.put(a2.m305a(), a2);
                    }
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("reserved");
                if (optJSONArray2 != null) {
                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                        JSONObject jSONObject2 = optJSONArray2.getJSONObject(i2);
                        String optString = jSONObject2.optString("host");
                        if (!TextUtils.isEmpty(optString)) {
                            try {
                                cd a3 = new cd(optString).a(jSONObject2);
                                b.put(a3.f223b, a3);
                                com.xiaomi.channel.commonutils.logger.b.m131a("load local reserved host for " + a3.f223b);
                            } catch (JSONException unused) {
                                com.xiaomi.channel.commonutils.logger.b.m131a("parse reserved host fail.");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & 15) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public String a(ArrayList<String> arrayList, String str, String str2, boolean z) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<au> arrayList3 = new ArrayList();
        arrayList3.add(new as("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new as("conpt", a(av.m230a(f12103a))));
        }
        if (z) {
            arrayList3.add(new as("reserved", "1"));
        }
        arrayList3.add(new as(Constant.MAP_KEY_UUID, str2));
        arrayList3.add(new as("list", bc.a(arrayList, ",")));
        arrayList3.add(new as("countrycode", com.xiaomi.push.service.b.a(f12103a).b()));
        arrayList3.add(new as("push_sdk_vc", "60001"));
        String b2 = b();
        cd c2 = c(b2);
        String format = String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", b2);
        if (c2 == null) {
            arrayList2.add(format);
            Map<String, cd> map = b;
            synchronized (map) {
                try {
                    cd cdVar = map.get(b2);
                    if (cdVar != null) {
                        Iterator<String> it = cdVar.a(true).iterator();
                        while (it.hasNext()) {
                            arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", it.next()));
                        }
                    }
                } finally {
                }
            }
        } else {
            arrayList2 = c2.a(format);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder buildUpon = Uri.parse(it2.next()).buildUpon();
            for (au auVar : arrayList3) {
                buildUpon.appendQueryParameter(auVar.a(), auVar.b());
            }
            try {
                b bVar = this.f231a;
                return bVar == null ? av.a(f12103a, new URL(buildUpon.toString())) : bVar.a(buildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("network exception: " + e.getMessage());
        throw e;
    }

    private ArrayList<cd> a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        m321e();
        synchronized (this.f233a) {
            try {
                m316a();
                for (String str : this.f233a.keySet()) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            } finally {
            }
        }
        Map<String, cd> map = b;
        synchronized (map) {
            try {
                for (Object obj : map.values().toArray()) {
                    cd cdVar = (cd) obj;
                    if (!cdVar.b()) {
                        b.remove(cdVar.f223b);
                    }
                }
            } finally {
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<cd> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = av.d(f12103a) ? NetworkUtil.NETWORK_TYPE_WIFI : "wap";
            String a2 = a(arrayList, str2, this.f232a, true);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject3 = new JSONObject(a2);
                com.xiaomi.channel.commonutils.logger.b.b(a2);
                if (com.baidu.mobads.sdk.internal.cb.k.equalsIgnoreCase(jSONObject3.getString(ExifInterface.LATITUDE_SOUTH))) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("R");
                    String string = jSONObject4.getString(DistrictSearchQuery.KEYWORDS_PROVINCE);
                    String string2 = jSONObject4.getString("city");
                    String string3 = jSONObject4.getString("isp");
                    String string4 = jSONObject4.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
                    String string5 = jSONObject4.getString("country");
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    com.xiaomi.channel.commonutils.logger.b.c("get bucket: net=" + string3 + ", hosts=" + jSONObject5.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray optJSONArray = jSONObject5.optJSONArray(str3);
                        if (optJSONArray == null) {
                            com.xiaomi.channel.commonutils.logger.b.m131a("no bucket found for ".concat(String.valueOf(str3)));
                            jSONObject = jSONObject5;
                        } else {
                            cd cdVar2 = new cd(str3);
                            int i3 = 0;
                            while (i3 < optJSONArray.length()) {
                                String string6 = optJSONArray.getString(i3);
                                if (TextUtils.isEmpty(string6)) {
                                    jSONObject2 = jSONObject5;
                                } else {
                                    jSONObject2 = jSONObject5;
                                    cdVar2.a(new ck(string6, optJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject5 = jSONObject2;
                            }
                            jSONObject = jSONObject5;
                            arrayList2.set(i2, cdVar2);
                            cdVar2.g = string5;
                            cdVar2.c = string;
                            cdVar2.e = string3;
                            cdVar2.f = string4;
                            cdVar2.d = string2;
                            if (jSONObject4.has("stat-percent")) {
                                cdVar2.a(jSONObject4.getDouble("stat-percent"));
                            }
                            if (jSONObject4.has("stat-domain")) {
                                cdVar2.b(jSONObject4.getString("stat-domain"));
                            }
                            if (jSONObject4.has(RemoteMessageConst.TTL)) {
                                cdVar2.a(jSONObject4.getInt(RemoteMessageConst.TTL) * 1000);
                            }
                            m315a(cdVar2.a());
                        }
                        i2++;
                        jSONObject5 = jSONObject;
                    }
                    JSONObject optJSONObject = jSONObject4.optJSONObject("reserved");
                    if (optJSONObject != null) {
                        long j = jSONObject4.has("reserved-ttl") ? jSONObject4.getInt("reserved-ttl") * 1000 : 604800000L;
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray(next);
                            if (optJSONArray2 == null) {
                                com.xiaomi.channel.commonutils.logger.b.m131a("no bucket found for ".concat(String.valueOf(next)));
                            } else {
                                cd cdVar3 = new cd(next);
                                cdVar3.a(j);
                                for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                                    String string7 = optJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        cdVar3.a(new ck(string7, optJSONArray2.length() - i4));
                                    }
                                }
                                Map<String, cd> map2 = b;
                                synchronized (map2) {
                                    try {
                                        if (this.f230a.a(next)) {
                                            map2.put(next, cdVar3);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cd cdVar4 = arrayList2.get(i5);
            if (cdVar4 != null) {
                a(arrayList.get(i5), cdVar4);
            }
        }
        m319c();
        return arrayList2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public JSONObject m313a() {
        JSONObject jSONObject;
        synchronized (this.f233a) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("ver", 2);
                JSONArray jSONArray = new JSONArray();
                Iterator<ce> it = this.f233a.values().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m307a());
                }
                jSONObject.put("data", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                Iterator<cd> it2 = b.values().iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next().m302a());
                }
                jSONObject.put("reserved", jSONArray2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m314a() {
        synchronized (this.f233a) {
            this.f233a.clear();
        }
    }

    public static synchronized void a(Context context, cg cgVar, b bVar, String str, String str2, String str3) {
        synchronized (ch.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                f12103a = applicationContext;
                if (applicationContext == null) {
                    f12103a = context;
                }
                if (f227a == null) {
                    a aVar = f226a;
                    if (aVar == null) {
                        f227a = new ch(context, cgVar, bVar, str, str2, str3);
                        return;
                    }
                    f227a = aVar.a(context, cgVar, bVar, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void a(a aVar) {
        synchronized (ch.class) {
            f226a = aVar;
            f227a = null;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m315a(String str) {
        this.f235b = str;
    }

    public void a(String str, cd cdVar) {
        if (TextUtils.isEmpty(str) || cdVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + cdVar);
        }
        if (this.f230a.a(str)) {
            synchronized (this.f233a) {
                try {
                    m316a();
                    if (this.f233a.containsKey(str)) {
                        this.f233a.get(str).a(cdVar);
                    } else {
                        ce ceVar = new ce(str);
                        ceVar.a(cdVar);
                        this.f233a.put(str, ceVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void a(String str, String str2) {
        Map<String, cd> map = b;
        cd cdVar = map.get(str);
        synchronized (map) {
            try {
                if (cdVar == null) {
                    cd cdVar2 = new cd(str);
                    cdVar2.a(604800000L);
                    cdVar2.m303a(str2);
                    map.put(str, cdVar2);
                } else {
                    cdVar.m303a(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m316a() {
        synchronized (this.f233a) {
            try {
                if (f228a) {
                    return true;
                }
                f228a = true;
                this.f233a.clear();
                try {
                    String d2 = d();
                    if (!TextUtils.isEmpty(d2)) {
                        m318b(d2);
                        com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
                        return true;
                    }
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("load bucket failure: " + th.getMessage());
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private byte[] m311a() {
        return bb.m259a(f12103a.getPackageName() + "_key_salt");
    }
}
