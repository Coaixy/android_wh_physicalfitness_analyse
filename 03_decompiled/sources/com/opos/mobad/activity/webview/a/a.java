package com.opos.mobad.activity.webview.a;

import android.content.Context;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.opos.mobad.activity.webview.WebDataHepler;
import com.opos.mobad.activity.webview.b;
import com.opos.mobad.activity.webview.e;
import com.opos.mobad.cmn.func.a;
import com.opos.mobad.cmn.func.adhandler.f;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.cmn.service.pkginstall.c;
import com.opos.mobad.d.c.c;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a implements com.opos.mobad.activity.webview.b.b {

    /* renamed from: a, reason: collision with root package name */
    private e f7929a;
    private AdItemData b;
    private MaterialData c;
    private com.opos.mobad.cmn.func.a d;
    private volatile com.opos.mobad.b e;
    private WebDataHepler f;
    private b.a g;
    private f h;
    private com.opos.mobad.t.a i;

    public a(com.opos.mobad.b bVar, f fVar) {
        this.e = bVar;
        this.h = fVar;
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public int a() {
        return g.g();
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public String b() {
        return g.f();
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void c() {
        try {
            e eVar = this.f7929a;
            if (eVar != null) {
                eVar.a();
            }
            b.a aVar = this.g;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("AdJsListener", "", e);
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void d() {
        com.opos.cmn.an.f.a.a("AdJsListener", "goBackOrFinish");
        if (this.f7929a != null) {
            c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.a.11
                @Override // java.lang.Runnable
                public void run() {
                    a.this.f7929a.c();
                }
            });
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public String e() {
        WebDataHepler webDataHepler = this.f;
        return webDataHepler == null ? "" : webDataHepler.b();
    }

    public void f() {
        this.e = null;
    }

    private String b(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            return jSONObject.toString();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdJsListener", "", (Throwable) e);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        e eVar;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("loadUrl=");
            sb.append(str != null ? str : com.igexin.push.core.b.m);
            com.opos.cmn.an.f.a.b("AdJsListener", sb.toString());
            if (com.opos.cmn.an.d.a.a(str) || (eVar = this.f7929a) == null) {
                return;
            }
            eVar.a(str);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdJsListener", "", (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        try {
            if (this.i != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("app_pkg", str);
                this.i.a(hashMap);
            }
        } catch (Throwable unused) {
            com.opos.cmn.an.f.a.d("AdJsListener", "notifyDlClick");
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void c(final String str, final String str2, String str3) {
        a(new Callable<Boolean>() { // from class: com.opos.mobad.activity.webview.a.a.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                if (com.opos.cmn.an.d.a.a(str) || a.this.d == null || a.this.e == null || !a.this.d.e(a.this.e.b(), str)) {
                    return Boolean.FALSE;
                }
                a.this.f(str2);
                a aVar = a.this;
                aVar.a(str2, aVar.b);
                com.opos.cmn.an.f.a.b("AdJsListener", "launchMarketDeeplinkDLApk pkgName" + str2 + " = true");
                return Boolean.TRUE;
            }
        }, str3);
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void d(final String str) {
        c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.a.6
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f7929a != null) {
                    a.this.f7929a.d(str);
                }
            }
        });
    }

    public boolean c(String str) {
        com.opos.mobad.cmn.func.a aVar;
        if (com.opos.cmn.an.d.a.a(str) || this.e == null || (aVar = this.d) == null) {
            return false;
        }
        boolean a2 = aVar.a(this.e.b(), str);
        if (a2 && this.f.a().z()) {
            g.i().c(this.f.a(), str);
        }
        return a2;
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public boolean d(final String str, String str2) {
        return b(new Callable<Boolean>() { // from class: com.opos.mobad.activity.webview.a.a.4
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return (TextUtils.isEmpty(str) || a.this.d == null || a.this.e == null) ? Boolean.FALSE : Boolean.valueOf(a.this.d.b(a.this.e.b(), str));
            }
        }, str2);
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void e(final String str, final String str2) {
        c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.a.5
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f7929a != null) {
                    a.this.f7929a.b(str, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return BridgeUtil.JAVASCRIPT_STR + str + "(" + b(i) + ")";
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public boolean c(final String str, String str2) {
        return b(new Callable<Boolean>() { // from class: com.opos.mobad.activity.webview.a.a.3
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(a.this.c(str));
            }
        }, str2);
    }

    public void a(b.a aVar) {
        this.g = aVar;
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public String b(String str, String str2) {
        String str3 = "";
        if (this.f7929a == null) {
            return "";
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.opos.mobad.cmn.service.a.b a2 = this.f7929a.a(str, str2);
            if (a2 != null && a2.f8176a == 102) {
                this.f7929a.a(str, str2, "", "");
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dlStatus", a2 != null ? a2.f8176a : 0);
                jSONObject.put("dlProcess", a2 != null ? a2.b : 0);
                str3 = jSONObject.toString();
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.a("AdJsListener", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("AdJsListener", "getDownloaderStatus :" + str3);
        return str3;
    }

    public void a(e eVar, WebDataHepler webDataHepler, com.opos.mobad.cmn.func.a aVar) {
        this.f7929a = eVar;
        this.f = webDataHepler;
        AdItemData a2 = webDataHepler.a();
        this.b = a2;
        this.c = a2.i().get(0);
        this.d = aVar;
    }

    public void a(com.opos.mobad.t.a aVar) {
        this.i = aVar;
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void b(final String str, final String str2, String str3) {
        a(new Callable<Boolean>() { // from class: com.opos.mobad.activity.webview.a.a.15
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                if (com.opos.cmn.an.d.a.a(str) || a.this.d == null || a.this.e == null || !a.this.d.d(a.this.e.b(), str)) {
                    return Boolean.FALSE;
                }
                a.this.f(str2);
                a aVar = a.this;
                aVar.a(str2, aVar.b);
                com.opos.cmn.an.f.a.b("AdJsListener", "launchMarketDeeplinkDLApk pkgName" + str2 + " = true");
                return Boolean.TRUE;
            }
        }, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final int i) {
        if (this.e == null) {
            com.opos.cmn.an.f.a.b("AdJsListener", "load but has destroy");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.a.7
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.e == null) {
                        com.opos.cmn.an.f.a.b("AdJsListener", "load but has destroy");
                    } else {
                        a aVar = a.this;
                        aVar.e(aVar.b(str, i));
                    }
                }
            });
            return;
        }
        com.opos.cmn.an.f.a.b("AdJsListener", "notify but empty funcName " + i);
    }

    public boolean b(String str) {
        if (this.e == null || com.opos.cmn.an.d.a.a(str)) {
            return false;
        }
        try {
            return com.opos.mobad.f.b.b.a(this.e.b(), com.opos.cmn.d.a.a(this.e.b(), str));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdJsListener", "", (Throwable) e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, AdItemData adItemData) {
        c.b i = g.i();
        if (this.e == null) {
            return;
        }
        com.opos.mobad.b c = this.e.c();
        if (i == null) {
            com.opos.mobad.cmn.service.pkginstall.c.a(c.b()).a(str, c, adItemData);
        } else {
            com.opos.mobad.cmn.service.pkginstall.c.a(c.b()).a(str, c, i, adItemData);
        }
    }

    private boolean b(final Callable<Boolean> callable, final String str) {
        f fVar = this.h;
        if (fVar == null || !fVar.b()) {
            return a(str, callable);
        }
        fVar.a(this.e.b(), new f.a() { // from class: com.opos.mobad.activity.webview.a.a.9
            @Override // com.opos.mobad.cmn.func.adhandler.f.a
            public void a() {
                a.this.a(str, (Callable<Boolean>) callable);
            }

            @Override // com.opos.mobad.cmn.func.adhandler.f.a
            public void b() {
                a.this.a(str, 3);
            }
        });
        return true;
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void a(String str, final String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("launchInstant instantUrl=");
            sb.append(str != null ? str : com.igexin.push.core.b.m);
            com.opos.cmn.an.f.a.b("AdJsListener", sb.toString());
            if (this.e == null || com.opos.cmn.an.d.a.a(str) || this.d == null) {
                com.opos.mobad.d.c.c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.a.13
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.e(str2);
                        com.opos.cmn.an.f.a.b("AdJsListener", "launchInstant open instant fail.open web");
                    }
                });
            } else {
                this.d.a(this.e.b(), this.f.a().d(), this.f.a().e(), str, new a.InterfaceC0919a() { // from class: com.opos.mobad.activity.webview.a.a.12
                    @Override // com.opos.mobad.cmn.func.a.InterfaceC0919a
                    public void a() {
                        com.opos.cmn.an.f.a.b("AdJsListener", "launchInstant open instant success.");
                    }

                    @Override // com.opos.mobad.cmn.func.a.InterfaceC0919a
                    public void a(int i, String str3) {
                        com.opos.mobad.d.c.c.c(new Runnable() { // from class: com.opos.mobad.activity.webview.a.a.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                                a.this.e(str2);
                                com.opos.cmn.an.f.a.b("AdJsListener", "launchInstant open instant fail.open web");
                            }
                        });
                    }
                }, this.c.o());
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdJsListener", "", (Throwable) e);
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void a(final String str, final String str2, final String str3, final String str4, final int i, final String str5) {
        com.opos.cmn.an.f.a.b("AdJsListener", "actionDownload pkgName :" + str2 + ",actionType:" + i + ",url:" + str);
        if (this.f7929a == null) {
            a(str5, 2);
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            a(str5, 2);
            return;
        }
        Callable<Boolean> callable = new Callable<Boolean>() { // from class: com.opos.mobad.activity.webview.a.a.14
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(a.this.a(i, str, str2, str3, str4, str5));
            }
        };
        if (a(i)) {
            a(callable, str5);
        } else {
            b(callable, str5);
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void a(String str, boolean z, String str2) {
        try {
            a(str, z, (String) null, (String) null, str2);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.b("AdJsListener", "", e);
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public void a(final String str, boolean z, final String str2, final String str3, String str4) {
        a(new Callable() { // from class: com.opos.mobad.activity.webview.a.a.1
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() {
                try {
                    if (a.this.f != null) {
                        a aVar = a.this;
                        return Boolean.valueOf(aVar.a(str, aVar.f.b(), a.this.c.r(), str2, str3));
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("AdJsListener", "", e);
                }
                return Boolean.FALSE;
            }
        }, str4);
    }

    private void a(final Callable<Boolean> callable, final String str) {
        f fVar = this.h;
        if (fVar != null && fVar.b() && fVar.a()) {
            fVar.b(this.e.b(), new f.a() { // from class: com.opos.mobad.activity.webview.a.a.8
                @Override // com.opos.mobad.cmn.func.adhandler.f.a
                public void a() {
                    a.this.a(str, (Callable<Boolean>) callable);
                }

                @Override // com.opos.mobad.cmn.func.adhandler.f.a
                public void b() {
                    a.this.a(str, 3);
                }
            });
        } else {
            a(str, callable);
        }
    }

    private boolean a(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i, String str, String str2, String str3, String str4, String str5) {
        switch (i) {
            case 1:
            case 3:
                a(str2, this.b);
                this.f7929a.a(str, str2, str3, str4);
                return true;
            case 2:
                this.f7929a.b(str);
                return true;
            case 4:
                this.f7929a.c(str);
                return true;
            case 5:
                return b(str);
            case 6:
                return c(str2);
            default:
                return false;
        }
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public boolean a(String str) {
        boolean z = false;
        int i = -1;
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] split = str.split(",");
                if (split != null && split.length > 0) {
                    SensorManager sensorManager = (SensorManager) this.e.b().getSystemService(bm.ac);
                    int length = split.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                            break;
                        }
                        try {
                            int parseInt = Integer.parseInt(split[i2]);
                            if (sensorManager.getDefaultSensor(parseInt) == null) {
                                i = parseInt;
                                break;
                            }
                            i2++;
                        } catch (Throwable th) {
                            com.opos.cmn.an.f.a.d("AdJsListener", "parse error", th);
                        }
                    }
                }
            } catch (Throwable th2) {
                com.opos.cmn.an.f.a.d("AdJsListener", "isSupportSensorType error", th2);
            }
        }
        com.opos.cmn.an.f.a.a("AdJsListener", "isSupportSensorType,types=" + str + ",notSupportType=" + i + ",isSupportSensors=" + z);
        return z;
    }

    @Override // com.opos.mobad.activity.webview.b.b
    public boolean a(final String str, final String str2, String str3) {
        return b(new Callable() { // from class: com.opos.mobad.activity.webview.a.a.10
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                return Boolean.valueOf(a.this.d.a(a.this.e.b(), a.this.b.ad(), str, str2));
            }
        }, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, String str2, String str3, String str4, String str5) {
        if (!com.opos.cmn.an.d.a.a(str) && this.d != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("downloadApk pkgName=");
            sb.append(str);
            sb.append(",posId=");
            sb.append(str2);
            sb.append(",channelPkg=");
            String str6 = com.igexin.push.core.b.m;
            sb.append(str3 != null ? str3 : com.igexin.push.core.b.m);
            sb.append(",trackContent=");
            sb.append(str4 != null ? str4 : com.igexin.push.core.b.m);
            sb.append(",trackReference=");
            if (str5 != null) {
                str6 = str5;
            }
            sb.append(str6);
            com.opos.cmn.an.f.a.b("AdJsListener", sb.toString());
            if (this.e != null) {
                com.opos.mobad.cmn.func.a aVar = this.d;
                Context b = this.e.b();
                MaterialData materialData = this.c;
                String o = materialData != null ? materialData.o() : "";
                AdItemData adItemData = this.b;
                if (aVar.a(b, str, str2, str3, o, str4, str5, adItemData != null ? adItemData.af() : "")) {
                    f(str);
                    a(str, this.b);
                    com.opos.cmn.an.f.a.b("AdJsListener", "downloadApk pkgName" + str + " = true");
                    return true;
                }
            }
            com.opos.cmn.an.f.a.b("AdJsListener", "downloadApk pkgName=" + str + " = false");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, Callable<Boolean> callable) {
        if (callable != null) {
            try {
                if (callable.call().booleanValue()) {
                    a(str, 1);
                    return true;
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("AdJsListener", "", e);
            }
        }
        a(str, 2);
        return false;
    }
}
