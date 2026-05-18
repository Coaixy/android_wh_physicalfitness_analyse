package com.opos.mobad.video.player.c.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.opos.cmn.func.a.a.d;
import com.opos.cmn.func.a.a.e;
import com.opos.mobad.video.player.c.a.a;
import com.opos.mobad.video.player.c.a.a.a.b;
import com.opos.mobad.video.player.c.a.a.d;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements a.InterfaceC1008a, a.c.InterfaceC1011a, d.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f9686a;
    private a.d b;
    private a.c c;
    private a d;
    private a.InterfaceC1008a e;
    private volatile com.opos.mobad.video.player.c.a.a.a.b f;
    private volatile com.opos.mobad.video.player.c.a.a.a.b g;
    private volatile com.opos.mobad.video.player.c.a.a.a.b h;
    private com.opos.mobad.video.player.c.a.a<com.opos.mobad.video.player.c.a.b> i;
    private boolean l;
    private long j = -1;
    private long k = -1;
    private final Handler m = new Handler(Looper.getMainLooper());

    public c(Context context, com.opos.mobad.video.player.c.a.a<com.opos.mobad.video.player.c.a.b> aVar) {
        this.f9686a = context;
        this.i = aVar;
    }

    @JavascriptInterface
    public void adsConvert(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL adsConvert:" + str + ",mListener=" + this.e);
        final a.InterfaceC1008a interfaceC1008a = this.e;
        if (interfaceC1008a == null) {
            return;
        }
        try {
            JSONObject jSONObject = new com.opos.mobad.video.player.c.a.a.a.a(str).b;
            final int optInt = jSONObject != null ? jSONObject.optInt("clickArea", 1) : 1;
            final JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("clickInfo") : null;
            a(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.c.2
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2 = optJSONObject;
                    int optInt2 = jSONObject2 != null ? jSONObject2.optInt("down_x", -999) : -999;
                    JSONObject jSONObject3 = optJSONObject;
                    int optInt3 = jSONObject3 != null ? jSONObject3.optInt("down_y", -999) : -999;
                    JSONObject jSONObject4 = optJSONObject;
                    int optInt4 = jSONObject4 != null ? jSONObject4.optInt("up_x", -999) : -999;
                    JSONObject jSONObject5 = optJSONObject;
                    int optInt5 = jSONObject5 != null ? jSONObject5.optInt("up_y", -999) : -999;
                    if (optInt2 != -999) {
                        optInt2 = com.opos.cmn.an.h.f.a.a(c.this.f9686a, optInt2);
                    }
                    if (optInt3 != -999) {
                        optInt3 = com.opos.cmn.an.h.f.a.a(c.this.f9686a, optInt3);
                    }
                    if (optInt4 != -999) {
                        optInt4 = com.opos.cmn.an.h.f.a.a(c.this.f9686a, optInt4);
                    }
                    if (optInt5 != -999) {
                        optInt5 = com.opos.cmn.an.h.f.a.a(c.this.f9686a, optInt5);
                    }
                    interfaceC1008a.a(optInt, new int[]{optInt2, optInt3, optInt4, optInt5});
                }
            });
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TTLightJsEngine", "adsConvert error", th);
        }
    }

    @JavascriptInterface
    public void closeWebview(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL closeWebview:" + str);
        d();
    }

    @JavascriptInterface
    public void getAdsData(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL getAdsData:" + str);
        a aVar = this.d;
        com.opos.mobad.video.player.c.a.a.a.b bVar = new com.opos.mobad.video.player.c.a.a.a.b(new com.opos.mobad.video.player.c.a.a.a.a(str));
        b.a aVar2 = new b.a();
        bVar.d = aVar2;
        aVar2.f9678a = a(str) ? 1 : 0;
        bVar.d.b = a(str) ? aVar.a() : new JSONObject();
        a(bVar);
    }

    @JavascriptInterface
    public void registerFocusStateChange(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL registerFocusStateChange:" + str);
    }

    @JavascriptInterface
    public void registerVideoStateChange(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL registerVideoStateChange:" + str);
        this.f = new com.opos.mobad.video.player.c.a.a.a.b(new com.opos.mobad.video.player.c.a.a.a.a(str));
    }

    @JavascriptInterface
    public void registerVisibilityStateChange(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL registerVisibilityStateChange:" + str);
        this.g = new com.opos.mobad.video.player.c.a.a.a.b(new com.opos.mobad.video.player.c.a.a.a.a(str));
    }

    @JavascriptInterface
    public void requestVideoCallback(String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL requestVideoCallback:" + str);
        this.h = new com.opos.mobad.video.player.c.a.a.a.b(new com.opos.mobad.video.player.c.a.a.a.a(str));
    }

    @JavascriptInterface
    public void sendTrack(final String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL sendTrack:" + str);
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.c.3
            @Override // java.lang.Runnable
            public void run() {
                String c = c.this.d != null ? c.this.d.c() : "";
                if (TextUtils.isEmpty(c) || TextUtils.isEmpty(str)) {
                    return;
                }
                JSONObject jSONObject = new com.opos.mobad.video.player.c.a.a.a.a(str).b;
                if (jSONObject != null) {
                    c = c.replace("__LABEL__", jSONObject.optString("label")).replace("__PARAMS__", jSONObject.optString("params"));
                }
                e a2 = com.opos.cmn.func.a.a.b.a().a(c.this.f9686a, new d.a().a("GET").b(c).a());
                com.opos.cmn.an.f.a.a("TTLightJsEngine", "sendTrack isSuccess=" + (a2 != null && 200 == a2.f7407a) + ",url=" + c);
            }
        });
    }

    @JavascriptInterface
    public void setVideoState(final String str) {
        com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALL setVideoState:" + str + ",mPlayer=" + this.c);
        final a.c cVar = this.c;
        if (cVar == null) {
            return;
        }
        a(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int optInt = new com.opos.mobad.video.player.c.a.a.a.a(str).b.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    if (optInt == 0) {
                        cVar.d();
                    } else if (optInt == 1) {
                        cVar.e();
                    }
                } catch (Throwable th) {
                    com.opos.cmn.an.f.a.d("TTLightJsEngine", "setVideoState error", th);
                }
            }
        });
    }

    private void d() {
        a(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.c.4
            @Override // java.lang.Runnable
            public void run() {
                c.this.i.b();
            }
        });
    }

    @Override // com.opos.mobad.video.player.c.a.a.InterfaceC1008a
    public void a() {
        this.l = false;
        if (this.h != null) {
            this.h.d = new b.a();
            a(this.h);
        }
    }

    @Override // com.opos.mobad.video.player.c.a.a.InterfaceC1008a
    public void b() {
        this.l = true;
    }

    @Override // com.opos.mobad.video.player.c.a.a.c.InterfaceC1011a
    public void c() {
        a(new b.C1009b(3, this.j));
    }

    @Override // com.opos.mobad.video.player.c.a.a.InterfaceC1008a
    public void a(int i, int[] iArr) {
        a.c cVar = this.c;
        if (cVar != null) {
            cVar.d();
        }
        d();
    }

    @Override // com.opos.mobad.video.player.c.a.a.c.InterfaceC1011a
    public void b(long j, long j2) {
        a(new b.C1009b(2, this.j));
    }

    @Override // com.opos.mobad.video.player.c.a.a.c.InterfaceC1011a
    public void c(long j, long j2) {
        a(new b.C1009b(4, this.k));
    }

    @Override // com.opos.mobad.video.player.c.a.a.c.InterfaceC1011a
    public void a(long j, long j2) {
        this.j = j;
        this.k = j2;
        a(new b.C1009b(1, j));
    }

    public void a(a.InterfaceC1008a interfaceC1008a) {
        this.e = interfaceC1008a;
    }

    public void a(a.c cVar) {
        this.c = cVar;
    }

    public void a(a.d dVar) {
        this.b = dVar;
    }

    private void a(b.C1009b c1009b) {
        if (this.f != null) {
            b.a aVar = new b.a();
            aVar.b = c1009b.a();
            this.f.d = aVar;
            a(this.f);
        }
    }

    private void a(com.opos.mobad.video.player.c.a.a.a.b bVar) {
        try {
            if (!this.l && this.b != null && bVar != null) {
                final String str = "javascript:JSBridge._handleMessageFromApp(" + bVar.a().toString() + ")";
                com.opos.cmn.an.f.a.b("TTLightJsEngine", "JS_CALLBACK=" + str);
                a(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.c.5
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.b.b(str);
                    }
                });
                return;
            }
            com.opos.cmn.an.f.a.a("TTLightJsEngine", "evaluateJs,web closed or param error!");
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TTLightJsEngine", "evaluateJavascript error", th);
        }
    }

    public void a(a aVar) {
        this.d = aVar;
    }

    private void a(final Runnable runnable) {
        this.m.post(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.c.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                } catch (Throwable th) {
                    com.opos.cmn.an.f.a.d("TTLightJsEngine", "callOnMainThread error", th);
                }
            }
        });
    }

    @Override // com.opos.mobad.video.player.c.a.a.d.a
    public void a(boolean z) {
        if (this.g != null) {
            b.c cVar = new b.c(z ? 1 : 0);
            b.a aVar = new b.a();
            aVar.b = cVar.a();
            this.g.d = aVar;
            a(this.g);
        }
    }

    private boolean a(String str) {
        return (this.d == null || TextUtils.isEmpty(str)) ? false : true;
    }
}
