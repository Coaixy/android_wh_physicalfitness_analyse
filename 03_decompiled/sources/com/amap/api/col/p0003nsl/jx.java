package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.kn;
import com.amap.api.col.p0003nsl.mg;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class jx {

    /* renamed from: a, reason: collision with root package name */
    public static mr f2799a;
    private static jx b;
    private static Context c;
    private a d;
    private HandlerThread e = new HandlerThread("manifestThread") { // from class: com.amap.api.col.3nsl.jx.1
        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            Thread.currentThread().setName("ManifestConfigThread");
            mr a2 = jn.a(false);
            jx.c(jx.c);
            mg.a(jx.c, a2, "11K;001;184;185", new mg.a() { // from class: com.amap.api.col.3nsl.jx.1.1
                @Override // com.amap.api.col.3nsl.mg.a
                public final void a(mg.b bVar) {
                    a aVar;
                    JSONObject jSONObject;
                    JSONObject optJSONObject;
                    JSONObject jSONObject2;
                    JSONObject optJSONObject2;
                    Message message = new Message();
                    if (bVar != null) {
                        try {
                            mg.b.a aVar2 = bVar.g;
                            if (aVar2 != null) {
                                message.obj = new jy(aVar2.b, aVar2.f2960a);
                            }
                        } catch (Throwable th) {
                            try {
                                jo.a(th, "ManifestConfig", "run");
                                if (aVar == null) {
                                    return;
                                }
                            } finally {
                                message.what = 3;
                                if (jx.this.d != null) {
                                    jx.this.d.sendMessage(message);
                                }
                            }
                        }
                    }
                    if (bVar != null && (jSONObject2 = bVar.f) != null && (optJSONObject2 = jSONObject2.optJSONObject("184")) != null) {
                        jx.d(optJSONObject2);
                        kw.a(jx.c, "amap_search", "cache_control", optJSONObject2.toString());
                    }
                    if (bVar != null && (jSONObject = bVar.f) != null && (optJSONObject = jSONObject.optJSONObject("185")) != null) {
                        jx.c(optJSONObject);
                        kw.a(jx.c, "amap_search", "parm_control", optJSONObject.toString());
                    }
                    message.what = 3;
                    if (jx.this.d == null) {
                    }
                }
            });
            try {
                Thread.sleep(10000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    };

    public class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        String f2802a;

        public a(Looper looper) {
            super(looper);
            this.f2802a = "handleMessage";
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message != null && message.what == 3) {
                try {
                    jy jyVar = (jy) message.obj;
                    if (jyVar == null) {
                        jyVar = new jy(false, false);
                    }
                    nv.a(jx.c, jn.a(jyVar.a()));
                    jx.f2799a = jn.a(jyVar.a());
                } catch (Throwable th) {
                    jo.a(th, "ManifestConfig", this.f2802a);
                }
            }
        }
    }

    private jx(Context context) {
        c = context;
        f2799a = jn.a(false);
        try {
            b();
            this.d = new a(Looper.getMainLooper());
            this.e.start();
        } catch (Throwable th) {
            jo.a(th, "ManifestConfig", "ManifestConfig");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context) {
        try {
            String str = (String) kw.b(context, "amap_search", "cache_control", "");
            if (!TextUtils.isEmpty(str)) {
                d(new JSONObject(str));
            }
            String str2 = (String) kw.b(context, "amap_search", "parm_control", "");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            c(new JSONObject(str2));
        } catch (Throwable th) {
            jo.a(th, "ManifestConfig", "ManifestConfig-readAuthFromCache");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("able")) {
                    kn.a a2 = a(jSONObject, true, (kn.a) null);
                    kn.a().a(a2);
                    if (a2.a()) {
                        a("regeo", jSONObject, a2);
                        a(com.hihonor.adsdk.base.g.j.e.a.H0, jSONObject, a2);
                        a("placeText", jSONObject, a2);
                        a("placeAround", jSONObject, a2);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void b() {
        km.a();
    }

    public static jx a(Context context) {
        if (b == null) {
            b = new jx(context);
        }
        return b;
    }

    private static void a(String str, JSONObject jSONObject, kn.a aVar) {
        if (jSONObject != null && jSONObject.has(str)) {
            kn.a().a(str, a(jSONObject.optJSONObject(str), false, aVar));
        }
    }

    private static kn.a a(JSONObject jSONObject, boolean z, kn.a aVar) {
        kn.a aVar2;
        boolean z2;
        boolean optBoolean;
        kn.a aVar3 = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            aVar2 = new kn.a();
            z2 = true;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (z) {
                String optString = jSONObject.optString("able");
                if (aVar != null && !aVar.a()) {
                    z2 = false;
                }
                optBoolean = mg.a(optString, z2);
            } else {
                if (aVar != null && !aVar.a()) {
                    z2 = false;
                }
                optBoolean = jSONObject.optBoolean("able", z2);
            }
            int optInt = jSONObject.optInt("timeoffset", aVar != null ? (int) aVar.b() : 86400);
            int optInt2 = jSONObject.optInt("num", aVar != null ? aVar.c() : 10);
            double optDouble = jSONObject.optDouble("limitDistance", aVar != null ? aVar.d() : 0.0d);
            aVar2.a(optBoolean);
            aVar2.a(optInt);
            aVar2.a(optInt2);
            aVar2.a(optDouble);
            return aVar2;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = aVar2;
            th.printStackTrace();
            return aVar3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean a2 = mg.a(jSONObject.optString("passAreaAble"), true);
                boolean a3 = mg.a(jSONObject.optString("truckAble"), true);
                boolean a4 = mg.a(jSONObject.optString("poiPageAble"), true);
                boolean a5 = mg.a(jSONObject.optString("rideAble"), true);
                boolean a6 = mg.a(jSONObject.optString("walkAble"), true);
                boolean a7 = mg.a(jSONObject.optString("passPointAble"), true);
                boolean a8 = mg.a(jSONObject.optString("keyWordLenAble"), true);
                int optInt = jSONObject.optInt("poiPageMaxSize", 25);
                int optInt2 = jSONObject.optInt("passAreaMaxCount", 100);
                int optInt3 = jSONObject.optInt("walkMaxLength", 100);
                int optInt4 = jSONObject.optInt("passPointMaxCount", 6);
                int optInt5 = jSONObject.optInt("poiPageMaxNum", 100);
                int optInt6 = jSONObject.optInt("truckMaxLength", 5000);
                int optInt7 = jSONObject.optInt("rideMaxLength", 1200);
                int optInt8 = jSONObject.optInt("passAreaMaxArea", 100000000);
                int optInt9 = jSONObject.optInt("passAreaPointCount", 16);
                int optInt10 = jSONObject.optInt("keyWordLenMaxNum", 100);
                kq.a().a(a2);
                kq.a().c(optInt2);
                kq.a().i(optInt8);
                kq.a().j(optInt9);
                kq.a().b(a3);
                kq.a().g(optInt6);
                kq.a().c(a4);
                kq.a().f(optInt5);
                kq.a().a(optInt);
                kq.a().b(optInt10);
                kq.a().g(a8);
                kq.a().d(a5);
                kq.a().h(optInt7);
                kq.a().e(a6);
                kq.a().d(optInt3);
                kq.a().f(a7);
                kq.a().e(optInt4);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
