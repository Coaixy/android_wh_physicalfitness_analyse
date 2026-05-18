package com.cmic.promopush;

import android.content.Context;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.cmic.promopush.PromoPush;
import com.cmic.promopush.d;
import com.cmic.promopush.utils.c;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.j;
import com.cmic.tyrz_android_common.utils.l;
import com.cmic.tyrz_android_common.utils.n;
import com.cmic.tyrz_android_common.utils.o;
import com.cmic.tyrz_android_common.utils.p;
import com.cmic.tyrz_android_common.utils.q;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tencent.open.SocialConstants;
import java.lang.Thread;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final String f4019a;
    private final String b;
    private final Context c;

    public d(Context context, String str, String str2) {
        this.c = context.getApplicationContext();
        this.f4019a = str;
        this.b = str2;
    }

    public void a(String str, String str2, String str3, String str4, boolean z, final PromoPush.OnMobileCallBack onMobileCallBack) {
        RzLogUtils.d("GetTokenBusiness", "start get token");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            String packageName = this.c.getPackageName();
            String b2 = q.b();
            String a2 = p.a();
            final com.cmic.tyrz_android_common.utils.b a3 = g.a();
            g.n(a3, b2);
            g.i(a3, "eventGetToken");
            g.h(a3, a2);
            g.m(a3, "nm_promo_push_android_1.0.0");
            o.a(new a(new Thread.UncaughtExceptionHandler() { // from class: nk1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    d.this.a(a3, onMobileCallBack, thread, th);
                }
            }, a2, b2, packageName, str, str2, str3, str4, z, a3, onMobileCallBack));
            return;
        }
        RzLogUtils.e("GetTokenBusiness", "参数错误！");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.cmic.tyrz_android_common.utils.b bVar, PromoPush.OnMobileCallBack onMobileCallBack, Thread thread, Throwable th) {
        RzLogUtils.e("GetTokenBusiness", th);
        String a2 = q.a(th);
        HashMap hashMap = new HashMap();
        hashMap.put(ErrorCode.RESULT_CODE, "200025");
        hashMap.put(SocialConstants.PARAM_APP_DESC, a2);
        a(com.cmic.tyrz_android_common.utils.d.b(hashMap), bVar, onMobileCallBack);
    }

    public class b implements com.cmic.tyrz_android_common.http.g {

        /* renamed from: a, reason: collision with root package name */
        private final com.cmic.promopush.bean.a f4020a;
        private final PromoPush.OnMobileCallBack b;
        private final com.cmic.tyrz_android_common.utils.b c;

        public b(com.cmic.tyrz_android_common.utils.b bVar, com.cmic.promopush.bean.a aVar, PromoPush.OnMobileCallBack onMobileCallBack) {
            this.f4020a = aVar;
            this.b = onMobileCallBack;
            this.c = bVar;
        }

        @Override // com.cmic.tyrz_android_common.http.g
        public void a(com.cmic.tyrz_android_common.http.f fVar) {
            try {
                JSONObject jSONObject = new JSONObject(fVar.a());
                String optString = jSONObject.optString(ErrorCode.RESULT_CODE);
                String optString2 = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                JSONObject jSONObject2 = new JSONObject();
                if (optJSONObject != null && optJSONObject.has("respData")) {
                    jSONObject2 = new JSONObject(com.cmic.tyrz_android_common.utils.a.a(this.f4020a.b(), optJSONObject.optString("respData")));
                }
                jSONObject2.put(ErrorCode.RESULT_CODE, optString);
                jSONObject2.put(SocialConstants.PARAM_APP_DESC, optString2);
                RzLogUtils.d("GetTokenBusiness", "result: " + jSONObject2);
                d.this.a(jSONObject2, this.c, this.b);
            } catch (JSONException e) {
                RzLogUtils.e("GetTokenBusiness", e);
                String message = TextUtils.isEmpty(e.getMessage()) ? com.heytap.msp.opos.sv.api.params.ErrorCode.ERROR_MSG_UNKNOWN_ERROR : e.getMessage();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(ErrorCode.RESULT_CODE, "102223");
                    jSONObject3.put(SocialConstants.PARAM_APP_DESC, message);
                } catch (Exception unused) {
                    RzLogUtils.e("GetTokenBusiness", e);
                }
                d.this.a(jSONObject3, this.c, this.b);
            }
        }

        @Override // com.cmic.tyrz_android_common.http.g
        public void a(com.cmic.tyrz_android_common.http.d dVar) {
            int a2 = dVar.a();
            String b = dVar.b();
            RzLogUtils.d("GetTokenBusiness", a2 + PPSLabelView.Code + b);
            HashMap hashMap = new HashMap();
            hashMap.put(ErrorCode.RESULT_CODE, String.valueOf(a2));
            hashMap.put(SocialConstants.PARAM_APP_DESC, b);
            d.this.a(com.cmic.tyrz_android_common.utils.d.b(hashMap), this.c, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final JSONObject jSONObject, com.cmic.tyrz_android_common.utils.b bVar, final PromoPush.OnMobileCallBack onMobileCallBack) {
        j.a(this.c, this.f4019a, bVar);
        try {
            try {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: yk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PromoPush.OnMobileCallBack.this.onResult(jSONObject);
                    }
                });
            } catch (Exception e) {
                RzLogUtils.e("GetTokenBusiness", e);
            }
        } finally {
            com.cmic.promopush.utils.c.a(this.c).a();
        }
    }

    public class a extends o.a {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ boolean j;
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b k;
        final /* synthetic */ PromoPush.OnMobileCallBack l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, com.cmic.tyrz_android_common.utils.b bVar, PromoPush.OnMobileCallBack onMobileCallBack) {
            super(uncaughtExceptionHandler);
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
            this.g = str5;
            this.h = str6;
            this.i = str7;
            this.j = z;
            this.k = bVar;
            this.l = onMobileCallBack;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            final HashMap hashMap = new HashMap();
            hashMap.put("interfaceVersion", "1.0");
            hashMap.put("timestamp", this.c);
            hashMap.put("traceId", this.d);
            hashMap.put("appId", d.this.f4019a);
            hashMap.put("sdkVersion", "nm_promo_push_android_1.0.0");
            hashMap.put("clientType", "0");
            int b = l.b(d.this.c);
            String b2 = com.cmic.tyrz_android_common.utils.f.b(n.a(d.this.c, this.e));
            final com.cmic.promopush.bean.a aVar = new com.cmic.promopush.bean.a();
            aVar.a(b2);
            aVar.b(this.f);
            aVar.c(this.g);
            aVar.d(this.h);
            aVar.j(this.i);
            aVar.h("1");
            aVar.i(String.valueOf(b));
            aVar.e(this.j ? "300" : "");
            final String str = com.cmic.promopush.utils.a.c() + "/open/push/getmobile";
            final b bVar = d.this.new b(this.k, aVar, this.l);
            if (3 == b) {
                com.cmic.promopush.utils.c a2 = com.cmic.promopush.utils.c.a(d.this.c);
                final String str2 = this.c;
                final String str3 = this.d;
                a2.a(new c.b() { // from class: com.cmic.promopush.OooO00o
                    @Override // com.cmic.promopush.utils.c.b
                    public final void a(Network network) {
                        d.a.this.a(aVar, str2, str3, str, hashMap, bVar, network);
                    }
                });
                return;
            }
            if (1 == b) {
                String[] a3 = com.cmic.promopush.utils.b.a(true);
                aVar.f(a3[0]);
                aVar.g(a3[1]);
                new com.cmic.tyrz_android_common.http.c().b(str, hashMap, aVar.a(d.this.f4019a, this.c, this.d, d.this.b), bVar);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(ErrorCode.RESULT_CODE, "102101");
            hashMap2.put(SocialConstants.PARAM_APP_DESC, "无网络状态");
            d.this.a(com.cmic.tyrz_android_common.utils.d.b(hashMap2), this.k, this.l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(com.cmic.promopush.bean.a aVar, String str, String str2, String str3, HashMap hashMap, com.cmic.tyrz_android_common.http.g gVar, Network network) {
            String[] a2 = com.cmic.promopush.utils.b.a(true);
            aVar.f(a2[0]);
            aVar.g(a2[1]);
            new com.cmic.tyrz_android_common.http.c().a(str3, hashMap, aVar.a(d.this.f4019a, str, str2, d.this.b), network, gVar);
        }
    }
}
