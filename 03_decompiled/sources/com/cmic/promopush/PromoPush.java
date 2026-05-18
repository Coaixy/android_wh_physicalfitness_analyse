package com.cmic.promopush;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.promopush.PromoPush;
import com.cmic.tyrz_android_common.utils.IRzLogger;
import com.cmic.tyrz_android_common.utils.RzLogUtils;
import com.cmic.tyrz_android_common.utils.j;
import com.cmic.tyrz_android_common.utils.n;
import com.cmic.tyrz_android_common.utils.o;
import com.cmic.tyrz_android_common.utils.p;
import com.cmic.tyrz_android_common.utils.q;
import com.gtups.sdk.core.ErrorCode;
import com.tencent.open.SocialConstants;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PromoPush {
    public static final String TAG = "PromoPush";
    private static volatile boolean isInit;
    private static volatile PromoPush mInstance;
    private static volatile boolean sEnableEventReport;
    private final String mAppId;
    private final String mAppKey;
    private final Context mContext;
    private volatile String mRzzzId;
    private final d mTokenBusiness;

    public interface OnMobileCallBack {
        void onResult(JSONObject jSONObject);
    }

    public interface OnPushCallBack {
        void onResult(String str, List<JSONObject> list, String str2);
    }

    private PromoPush(Context context, String str, String str2) {
        RzLogUtils.d(TAG, "start new PromoPush");
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mAppId = str;
        this.mAppKey = str2;
        this.mTokenBusiness = new d(applicationContext, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[Catch: Exception -> 0x0025, TryCatch #1 {Exception -> 0x0025, blocks: (B:3:0x0014, B:5:0x001c, B:8:0x002b, B:10:0x0039, B:11:0x003d, B:13:0x0043, B:16:0x006e, B:18:0x0074, B:19:0x0078, B:20:0x007b, B:22:0x009d, B:24:0x00b6, B:26:0x00ce, B:28:0x00d4, B:31:0x00d8, B:30:0x00db, B:34:0x00a5, B:36:0x00af, B:49:0x00e6, B:51:0x00f3, B:53:0x00fb, B:55:0x00ff, B:56:0x0028), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0119 A[Catch: JSONException -> 0x015b, LOOP:1: B:39:0x0113->B:41:0x0119, LOOP_END, TryCatch #0 {JSONException -> 0x015b, blocks: (B:38:0x010a, B:39:0x0113, B:41:0x0119, B:43:0x0149), top: B:37:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6 A[Catch: Exception -> 0x0025, TryCatch #1 {Exception -> 0x0025, blocks: (B:3:0x0014, B:5:0x001c, B:8:0x002b, B:10:0x0039, B:11:0x003d, B:13:0x0043, B:16:0x006e, B:18:0x0074, B:19:0x0078, B:20:0x007b, B:22:0x009d, B:24:0x00b6, B:26:0x00ce, B:28:0x00d4, B:31:0x00d8, B:30:0x00db, B:34:0x00a5, B:36:0x00af, B:49:0x00e6, B:51:0x00f3, B:53:0x00fb, B:55:0x00ff, B:56:0x0028), top: B:2:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void callBackOnMainThread(android.content.Context r17, java.lang.String r18, java.util.List<com.cmic.promopush.bean.b> r19, com.cmic.tyrz_android_common.utils.b r20, com.cmic.tyrz_android_common.utils.b r21, final com.cmic.promopush.PromoPush.OnPushCallBack r22, final java.lang.String r23, java.util.List<com.cmic.promopush.bean.b> r24, final java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cmic.promopush.PromoPush.callBackOnMainThread(android.content.Context, java.lang.String, java.util.List, com.cmic.tyrz_android_common.utils.b, com.cmic.tyrz_android_common.utils.b, com.cmic.promopush.PromoPush$OnPushCallBack, java.lang.String, java.util.List, java.lang.String):void");
    }

    public static PromoPush getInstance(Context context, String str, String str2) {
        if (mInstance == null) {
            synchronized (PromoPush.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new PromoPush(context, str, str2);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resPreload$0(String str, com.cmic.tyrz_android_common.utils.b bVar, com.cmic.tyrz_android_common.utils.b bVar2, OnPushCallBack onPushCallBack, Thread thread, Throwable th) {
        RzLogUtils.e(TAG, th);
        try {
            callBackOnMainThread(this.mContext, str, new ArrayList(), bVar, bVar2, onPushCallBack, com.cmic.tyrz_android_common.base.a.d, new ArrayList(), q.a(th));
        } catch (Exception unused) {
            callBackOnMainThread(this.mContext, str, new ArrayList(), bVar, bVar2, onPushCallBack, com.cmic.tyrz_android_common.base.a.d, new ArrayList(), "new Exception");
        }
    }

    public static void setIsDebug(IRzLogger iRzLogger) {
        RzLogUtils.setDebugImp(iRzLogger);
    }

    public void getMobile(String str, String str2, String str3, String str4, boolean z, OnMobileCallBack onMobileCallBack) {
        this.mTokenBusiness.a(str, str2, str3, str4, z, onMobileCallBack);
    }

    public String getRzzzId() {
        return this.mRzzzId;
    }

    public boolean initPush(String str, boolean z) {
        RzLogUtils.d(TAG, "start init PromoPush");
        if (TextUtils.isEmpty(str)) {
            RzLogUtils.d(TAG, "token 不能为 null");
            isInit = false;
            return false;
        }
        if (TextUtils.isEmpty(this.mRzzzId)) {
            this.mRzzzId = q.b();
        }
        sEnableEventReport = z;
        if (sEnableEventReport) {
            f.a(this.mContext, this.mAppId, str, this.mRzzzId);
            uploadLog();
            c.c().a(this.mContext);
        }
        isInit = true;
        return true;
    }

    public void resPreload(final String str, String str2, String str3, final OnPushCallBack onPushCallBack) {
        RzLogUtils.d(TAG, "start Preload resource");
        String str4 = ("0".equals(str3) || "1".equals(str3)) ? str3 : "0";
        final com.cmic.tyrz_android_common.utils.b a2 = b.a();
        b.e(a2, "$eventReachbyPull");
        String b = q.b();
        String a3 = p.a();
        String b2 = com.cmic.tyrz_android_common.utils.f.b(n.a(this.mContext, this.mContext.getPackageName()));
        final com.cmic.tyrz_android_common.utils.b a4 = g.a();
        g.n(a4, b);
        g.i(a4, "eventReachbyPull");
        g.l(a4, this.mRzzzId);
        g.g(a4, str);
        g.h(a4, a3);
        g.m(a4, "nm_promo_push_android_1.0.0");
        if (!isInit) {
            callBackOnMainThread(this.mContext, str, new ArrayList(), a2, a4, onPushCallBack, "102203", new ArrayList(), "请调用 initPush 初始化SDK！");
        } else if (sEnableEventReport) {
            o.a(new a(new Thread.UncaughtExceptionHandler() { // from class: pk0
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    PromoPush.this.lambda$resPreload$0(str, a2, a4, onPushCallBack, thread, th);
                }
            }, a3, b, str, b2, str4, str2, a4, a2, onPushCallBack));
        } else {
            callBackOnMainThread(this.mContext, str, new ArrayList(), a2, a4, onPushCallBack, "200090", new ArrayList(), "功能已关闭");
        }
    }

    public void uploadLog() {
        com.cmic.tyrz_android_common.utils.b bVar = new com.cmic.tyrz_android_common.utils.b();
        g.i(bVar, "AndroidPromoInit");
        g.n(bVar, q.b());
        g.m(bVar, "nm_promo_push_android_1.0.0");
        g.h(bVar, p.a());
        g.j(bVar, p.a());
        g.k(bVar, com.cmic.tyrz_android_common.base.a.f4028a);
        j.a(this.mContext, this.mAppId, bVar);
    }

    public class a extends o.a {
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b i;
        final /* synthetic */ com.cmic.tyrz_android_common.utils.b j;
        final /* synthetic */ OnPushCallBack k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, String str, String str2, String str3, String str4, String str5, String str6, com.cmic.tyrz_android_common.utils.b bVar, com.cmic.tyrz_android_common.utils.b bVar2, OnPushCallBack onPushCallBack) {
            super(uncaughtExceptionHandler);
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
            this.g = str5;
            this.h = str6;
            this.i = bVar;
            this.j = bVar2;
            this.k = onPushCallBack;
        }

        @Override // com.cmic.tyrz_android_common.utils.o.a
        public void a() {
            HashMap hashMap = new HashMap();
            hashMap.put("interfaceVersion", "4.0");
            hashMap.put("timestamp", this.c);
            hashMap.put("traceId", this.d);
            hashMap.put("appId", PromoPush.this.mAppId);
            hashMap.put("sdkVersion", "nm_promo_push_android_1.0.0");
            hashMap.put("clientType", "0");
            com.cmic.promopush.bean.d dVar = new com.cmic.promopush.bean.d();
            dVar.e(this.e);
            dVar.a(this.f);
            dVar.d(this.g);
            dVar.b(this.h);
            dVar.c("");
            new com.cmic.tyrz_android_common.http.c().b(com.cmic.promopush.utils.a.d() + "/open/push/token/getPushContent", hashMap, dVar.a(PromoPush.this.mAppId, this.c, this.d, PromoPush.this.mAppKey), new C0362a());
        }

        /* renamed from: com.cmic.promopush.PromoPush$a$a, reason: collision with other inner class name */
        public class C0362a implements com.cmic.tyrz_android_common.http.g {
            public C0362a() {
            }

            @Override // com.cmic.tyrz_android_common.http.g
            public void a(com.cmic.tyrz_android_common.http.f fVar) {
                try {
                    JSONObject jSONObject = new JSONObject(fVar.a());
                    String string = jSONObject.getString(ErrorCode.RESULT_CODE);
                    String string2 = jSONObject.getString(SocialConstants.PARAM_APP_DESC);
                    RzLogUtils.d(PromoPush.TAG, "resultCode :" + string);
                    if (!"103000".equals(string)) {
                        if ("104008".equals(string)) {
                            boolean unused = PromoPush.isInit = false;
                        }
                        PromoPush promoPush = PromoPush.this;
                        Context context = promoPush.mContext;
                        String str = a.this.e;
                        ArrayList arrayList = new ArrayList();
                        a aVar = a.this;
                        promoPush.callBackOnMainThread(context, str, arrayList, aVar.j, aVar.i, aVar.k, string, new ArrayList(), string2);
                        return;
                    }
                    List<com.cmic.promopush.bean.b> a2 = com.cmic.promopush.a.a().a(jSONObject.getJSONArray("data").toString());
                    if (a2.isEmpty()) {
                        g.e(a.this.i, "0");
                        b.i(a.this.j, "0");
                        if (!TextUtils.isEmpty(a.this.h)) {
                            a aVar2 = a.this;
                            b.c(aVar2.j, aVar2.h);
                            a aVar3 = a.this;
                            g.o(aVar3.i, aVar3.h);
                        }
                        if (com.cmic.promopush.a.a().b()) {
                            b.f(a.this.j, "eventDel");
                            g.b(a.this.i, "eventDel");
                        } else {
                            b.f(a.this.j, "eventKeep");
                            g.b(a.this.i, "eventKeep");
                        }
                    } else {
                        g.e(a.this.i, "1");
                        b.i(a.this.j, "1");
                    }
                    PromoPush promoPush2 = PromoPush.this;
                    Context context2 = promoPush2.mContext;
                    a aVar4 = a.this;
                    promoPush2.callBackOnMainThread(context2, aVar4.e, a2, aVar4.j, aVar4.i, aVar4.k, string, a2, string2);
                } catch (Exception e) {
                    RzLogUtils.e(PromoPush.TAG, e);
                    String message = TextUtils.isEmpty(e.getMessage()) ? com.heytap.msp.opos.sv.api.params.ErrorCode.ERROR_MSG_UNKNOWN_ERROR : e.getMessage();
                    PromoPush promoPush3 = PromoPush.this;
                    Context context3 = promoPush3.mContext;
                    String str2 = a.this.e;
                    ArrayList arrayList2 = new ArrayList();
                    a aVar5 = a.this;
                    promoPush3.callBackOnMainThread(context3, str2, arrayList2, aVar5.j, aVar5.i, aVar5.k, "102223", new ArrayList(), message);
                }
            }

            @Override // com.cmic.tyrz_android_common.http.g
            public void a(com.cmic.tyrz_android_common.http.d dVar) {
                RzLogUtils.d(PromoPush.TAG, "error response: " + dVar.a());
                int a2 = dVar.a();
                PromoPush promoPush = PromoPush.this;
                Context context = promoPush.mContext;
                String str = a.this.e;
                ArrayList arrayList = new ArrayList();
                a aVar = a.this;
                promoPush.callBackOnMainThread(context, str, arrayList, aVar.j, aVar.i, aVar.k, String.valueOf(a2), new ArrayList(), dVar.b());
            }
        }
    }
}
