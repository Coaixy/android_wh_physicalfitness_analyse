package com.igexin.push.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.igexin.push.c.a;
import com.igexin.push.c.b;
import com.igexin.push.c.e.AnonymousClass1;
import com.igexin.push.config.SDKUrlConfig;
import com.igexin.push.core.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class h {
    private static final String e = b.f6027a + h.class.getName();

    /* renamed from: a, reason: collision with root package name */
    protected long f6035a;
    private Handler i;
    protected final Map<String, e> b = new LinkedHashMap();
    protected final Map<String, d> c = new HashMap();
    private final Object f = new Object();
    private final Object g = new Object();
    protected a d = new a();
    private final Comparator<Map.Entry<String, d>> h = new Comparator<Map.Entry<String, d>>() { // from class: com.igexin.push.c.h.1
        private static int a(Map.Entry<String, d> entry, Map.Entry<String, d> entry2) {
            return (int) (entry.getValue().c() - entry2.getValue().c());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Map.Entry<String, d> entry, Map.Entry<String, d> entry2) {
            return (int) (entry.getValue().c() - entry2.getValue().c());
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.c.h.<init>(java.lang.String, java.lang.String):void");
    }

    private static d a(JSONObject jSONObject) throws Exception {
        if (!jSONObject.has("domain")) {
            return null;
        }
        d dVar = new d();
        dVar.a(jSONObject.getString("domain"));
        if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT)) {
            dVar.b = jSONObject.getInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT);
        }
        if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP)) {
            dVar.f6031a = jSONObject.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
        }
        if (jSONObject.has("consumeTime")) {
            dVar.c = jSONObject.getLong("consumeTime");
        }
        if (jSONObject.has("detectSuccessTime")) {
            dVar.d = jSONObject.getLong("detectSuccessTime");
        }
        if (jSONObject.has("isDomain")) {
            dVar.e = jSONObject.getBoolean("isDomain");
        }
        return dVar;
    }

    private static List<String> b() {
        return SDKUrlConfig.getDefaultXfrList();
    }

    private void c(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            com.igexin.c.a.c.a.a(e2);
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        if (jSONObject.has("loginFailedlCnt")) {
            try {
                this.d.g = jSONObject.getInt("loginFailedlCnt");
            } catch (JSONException e3) {
                com.igexin.c.a.c.a.a(e3);
            }
        }
        if (jSONObject.has("lastChange2BackupTime")) {
            try {
                this.d.h = jSONObject.getLong("lastChange2BackupTime");
            } catch (JSONException e4) {
                com.igexin.c.a.c.a.a(e4);
            }
        }
        if (jSONObject.has("lastOfflineTime")) {
            try {
                this.d.i = jSONObject.getLong("lastOfflineTime");
            } catch (JSONException e5) {
                com.igexin.c.a.c.a.a(e5);
            }
        }
        if (jSONObject.has("domainType")) {
            try {
                this.d.e = a.EnumC0583a.a(jSONObject.getInt("domainType"));
                if (this.d.e == a.EnumC0583a.BACKUP) {
                    this.d.f.set(true);
                }
            } catch (JSONException e6) {
                com.igexin.c.a.c.a.a(e6);
            }
        }
    }

    private static d d(String str) {
        d dVar = new d();
        String[] a2 = com.igexin.c.a.b.g.a(str);
        dVar.a(str);
        dVar.b = Integer.parseInt(a2[2]);
        return dVar;
    }

    public static void k() {
        com.igexin.push.core.e.f.a().b(com.igexin.push.core.b.m, true);
        com.igexin.push.core.e.f.a().b(com.igexin.push.core.b.m, false);
    }

    private void p() {
        synchronized (this.f) {
            this.c.clear();
        }
    }

    private boolean q() {
        long abs = Math.abs(System.currentTimeMillis() - this.f6035a);
        long j = b.c;
        if (abs >= (2 * j) - 3600) {
            com.igexin.c.a.c.a.a(e + "|current time - last detect time > " + (j / 1000) + " s, detect = true", new Object[0]);
            f.f6034a.set(true);
            return true;
        }
        if (!f.f6034a.getAndSet(true)) {
            long abs2 = Math.abs(j - abs);
            f.g().a(abs2, TimeUnit.MILLISECONDS);
            com.igexin.c.a.c.a.a(e + "|set next detect time = " + abs2, new Object[0]);
        }
        return false;
    }

    private boolean r() {
        return c() == b.EnumC0584b.b;
    }

    public abstract int c();

    public abstract i d();

    public final void e() {
        long abs = Math.abs(System.currentTimeMillis() - this.f6035a);
        long j = b.c;
        if (abs < (2 * j) - 3600) {
            if (!f.f6034a.getAndSet(true)) {
                long abs2 = Math.abs(j - abs);
                f.g().a(abs2, TimeUnit.MILLISECONDS);
                com.igexin.c.a.c.a.a(e + "|set next detect time = " + abs2, new Object[0]);
            }
            com.igexin.c.a.c.a.a(e + "|startDetect detect = false, return !!!", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder();
        String str = e;
        sb.append(str);
        sb.append("|current time - last detect time > ");
        sb.append(j / 1000);
        sb.append(" s, detect = true");
        com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
        f.f6034a.set(true);
        com.igexin.c.a.c.a.a(str + "|startDetect detect = true, start detect !!!", new Object[0]);
        i();
    }

    public final void f() {
        synchronized (this.g) {
            try {
                for (Map.Entry<String, e> entry : this.b.entrySet()) {
                    entry.getValue().a((i) null);
                    entry.getValue().a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        f();
        p();
        List<String> defaultXfrList = SDKUrlConfig.getDefaultXfrList();
        synchronized (this.g) {
            try {
                int size = this.b.size();
                if (defaultXfrList.size() < size) {
                    int size2 = size - defaultXfrList.size();
                    Iterator<Map.Entry<String, e>> it = this.b.entrySet().iterator();
                    for (int i = 0; it.hasNext() && i < size2; i++) {
                        it.next().getValue().b();
                        it.remove();
                    }
                }
                ArrayList arrayList = new ArrayList(this.b.values());
                this.b.clear();
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < defaultXfrList.size(); i2++) {
                    d dVar = new d();
                    String[] a2 = com.igexin.c.a.b.g.a(defaultXfrList.get(i2));
                    dVar.a(defaultXfrList.get(i2));
                    dVar.b = Integer.parseInt(a2[2]);
                    if (i2 < size) {
                        e eVar = (e) arrayList.get(i2);
                        eVar.b = dVar;
                        this.b.put(dVar.a(), eVar);
                    } else {
                        b(dVar);
                    }
                    arrayList2.add(dVar);
                }
                this.d.b(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        f();
        p();
        List<String> defaultXfrList = SDKUrlConfig.getDefaultXfrList();
        synchronized (this.g) {
            try {
                Iterator<Map.Entry<String, e>> it = this.b.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().b();
                }
                this.b.clear();
                ArrayList arrayList = new ArrayList();
                d dVar = new d();
                String[] a2 = com.igexin.c.a.b.g.a(defaultXfrList.get(0));
                dVar.a(defaultXfrList.get(0));
                dVar.b = Integer.parseInt(a2[2]);
                arrayList.add(dVar);
                this.d.b(arrayList);
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        this.f6035a = System.currentTimeMillis();
        synchronized (this.g) {
            try {
                for (Map.Entry<String, e> entry : this.b.entrySet()) {
                    entry.getValue();
                    entry.getValue().a(d());
                    if (entry.getValue().b != null) {
                        entry.getValue().b.b();
                    }
                    e value = entry.getValue();
                    synchronized (i.class) {
                        try {
                            if (value.c != null) {
                                value.f6032a = com.igexin.b.a.a().f5931a.submit(value.new AnonymousClass1());
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void j() {
        this.f6035a = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        synchronized (this.g) {
            try {
                jSONObject.put("lastDetectTime", this.f6035a);
                jSONObject.put("list", jSONArray);
                Iterator<Map.Entry<String, e>> it = this.b.entrySet().iterator();
                while (it.hasNext()) {
                    JSONObject f = it.next().getValue().b.f();
                    if (f != null) {
                        jSONArray.put(f);
                    }
                }
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
            }
        }
        if (jSONObject.length() > 0) {
            if (r()) {
                com.igexin.push.core.e.f.a().b(jSONObject.toString(), true);
                return;
            }
            com.igexin.push.core.e.f.a().b(jSONObject.toString(), false);
        }
    }

    public final synchronized void l() {
        a aVar = this.d;
        a.EnumC0583a enumC0583a = aVar.e;
        com.igexin.c.a.c.a.a(a.f6022a + "|detect success, current type = " + aVar.e, new Object[0]);
        if (aVar.e == a.EnumC0583a.BACKUP) {
            aVar.a(a.EnumC0583a.TRY_NORMAL);
            com.igexin.push.core.d unused = d.a.f6125a;
            com.igexin.push.e.a.a(true);
        }
    }

    public final void m() {
        synchronized (h.class) {
            try {
                if (this.i == null) {
                    HandlerThread handlerThread = new HandlerThread("NetDetect-T");
                    handlerThread.start();
                    this.i = new Handler(handlerThread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i.removeCallbacksAndMessages("detToken");
        this.i.postAtTime(new Runnable() { // from class: com.igexin.push.c.h.2
            @Override // java.lang.Runnable
            public final void run() {
                String unused = h.e;
                try {
                    h.this.j();
                } catch (Throwable th2) {
                    com.igexin.c.a.c.a.a(th2);
                }
            }
        }, "detToken", SystemClock.uptimeMillis() + 5000);
    }

    public final synchronized void n() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loginFailedlCnt", this.d.g);
            jSONObject.put("lastChange2BackupTime", this.d.h);
            jSONObject.put("lastOfflineTime", this.d.i);
            jSONObject.put("domainType", this.d.e.d);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
        if (jSONObject.length() > 0) {
            if (r()) {
                com.igexin.push.core.e.f.a().a(jSONObject.toString(), true);
                return;
            }
            com.igexin.push.core.e.f.a().a(jSONObject.toString(), false);
        }
    }

    private void b(d dVar) {
        e eVar = new e();
        eVar.d = c() == b.EnumC0584b.f6029a;
        eVar.a(d());
        eVar.b = dVar;
        synchronized (this.g) {
            this.b.put(dVar.a(), eVar);
        }
    }

    public final e a(String str) {
        synchronized (this.g) {
            try {
                for (Map.Entry<String, e> entry : this.b.entrySet()) {
                    if (entry.getKey().equals(str)) {
                        return entry.getValue();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static List<String> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(jSONArray.getJSONObject(i).getString("domain"));
            } catch (Exception e2) {
                com.igexin.c.a.c.a.a(e2);
            }
        }
        return arrayList;
    }

    private void b(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            a();
            return;
        }
        JSONArray jSONArray = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e2) {
            com.igexin.c.a.c.a.a(e2);
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            a();
            return;
        }
        if (jSONObject.has("lastDetectTime")) {
            try {
                this.f6035a = jSONObject.getLong("lastDetectTime");
            } catch (JSONException e3) {
                com.igexin.c.a.c.a.a(e3);
            }
        }
        if (Math.abs(System.currentTimeMillis() - this.f6035a) >= b.c) {
            a();
            return;
        }
        if (jSONObject.has("list")) {
            try {
                jSONArray = jSONObject.getJSONArray("list");
            } catch (JSONException e4) {
                com.igexin.c.a.c.a.a(e4);
            }
        }
        if (jSONArray == null || jSONArray.length() == 0) {
            a();
            return;
        }
        List<String> a2 = a(jSONArray);
        if (a2.isEmpty()) {
            a();
            return;
        }
        List<String> defaultXfrList = SDKUrlConfig.getDefaultXfrList();
        ArrayList arrayList = new ArrayList(defaultXfrList);
        arrayList.retainAll(a2);
        if (arrayList.size() == a2.size()) {
            String str2 = e;
            com.igexin.c.a.c.a.a(str2, "db cache xfr == default, use cache");
            com.igexin.c.a.c.a.a(str2 + " | db cache xfr == default, use cache", new Object[0]);
            b(jSONArray);
            return;
        }
        String str3 = e;
        com.igexin.c.a.c.a.a(str3, "db cache xfr != default, use default");
        com.igexin.c.a.c.a.a(str3 + " | db cache xfr != default, use default", new Object[0]);
        arrayList.clear();
        defaultXfrList.clear();
        a2.clear();
        a();
    }

    private void a() {
        this.f6035a = 0L;
        if (r()) {
            if (com.igexin.push.core.e.ap != null) {
                com.igexin.push.core.e.f.a().b(com.igexin.push.core.b.m, true);
            }
        } else if (com.igexin.push.core.e.aq != null) {
            com.igexin.push.core.e.f.a().b(com.igexin.push.core.b.m, false);
        }
        List<String> defaultXfrList = SDKUrlConfig.getDefaultXfrList();
        ArrayList arrayList = new ArrayList();
        for (String str : defaultXfrList) {
            d dVar = new d(str, Integer.parseInt(com.igexin.c.a.b.g.a(str)[2]));
            if (defaultXfrList.size() > 1) {
                b(dVar);
            }
            arrayList.add(dVar);
        }
        this.d.b(arrayList);
        defaultXfrList.clear();
    }

    private void b(JSONArray jSONArray) {
        d dVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject.has("domain")) {
                    dVar = new d();
                    dVar.a(jSONObject.getString("domain"));
                    if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT)) {
                        dVar.b = jSONObject.getInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_PORT);
                    }
                    if (jSONObject.has(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP)) {
                        dVar.f6031a = jSONObject.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
                    }
                    if (jSONObject.has("consumeTime")) {
                        dVar.c = jSONObject.getLong("consumeTime");
                    }
                    if (jSONObject.has("detectSuccessTime")) {
                        dVar.d = jSONObject.getLong("detectSuccessTime");
                    }
                    if (jSONObject.has("isDomain")) {
                        dVar.e = jSONObject.getBoolean("isDomain");
                    }
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    this.c.put(dVar.a(), dVar);
                } else {
                    try {
                        dVar = d(jSONObject.getString("domain"));
                    } catch (Exception e2) {
                        com.igexin.c.a.c.a.a(e2);
                        com.igexin.c.a.c.a.a(e + "|initWithCacheData exception " + e2.toString(), new Object[0]);
                        this.c.clear();
                        a();
                        return;
                    }
                }
                if (dVar != null) {
                    b(dVar);
                    arrayList.add(dVar);
                }
            } catch (Exception e3) {
                com.igexin.c.a.c.a.a(e3);
                com.igexin.c.a.c.a.a(e + "|initWithCacheData exception " + e3.toString(), new Object[0]);
                return;
            }
        }
        this.d.b(arrayList);
    }

    public final void a(d dVar) {
        synchronized (this.f) {
            this.c.put(dVar.a(), dVar);
        }
        a aVar = this.d;
        synchronized (aVar.d) {
            aVar.b = 0;
            Collections.sort(aVar.c, aVar.k);
        }
    }
}
