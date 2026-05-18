package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.data.a;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.k;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.sdk.AssistPushConsts;
import com.umeng.analytics.pro.f;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class OpenAuthTask {
    public static final int Duplex = 5000;
    public static final int NOT_INSTALLED = 4001;
    public static final int OK = 9000;
    public static final int SYS_ERR = 4000;

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, Callback> f2350a = new ConcurrentHashMap();
    private static long b = -1;
    private static final int c = 122;
    private final Activity e;
    private Callback f;
    private volatile boolean d = false;
    private final Handler g = new Handler(Looper.getMainLooper());

    /* renamed from: com.alipay.sdk.app.OpenAuthTask$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2351a;

        static {
            int[] iArr = new int[BizType.values().length];
            f2351a = iArr;
            try {
                iArr[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2351a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2351a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");

        private String appId;

        BizType(String str) {
            this.appId = str;
        }
    }

    public interface Callback {
        void onResult(int i, String str, Bundle bundle);
    }

    public final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f2352a;
        final String b;
        final Bundle c;

        public /* synthetic */ a(OpenAuthTask openAuthTask, int i, String str, Bundle bundle, AnonymousClass1 anonymousClass1) {
            this(i, str, bundle);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OpenAuthTask.this.f != null) {
                OpenAuthTask.this.f.onResult(this.f2352a, this.b, this.c);
            }
        }

        private a(int i, String str, Bundle bundle) {
            this.f2352a = i;
            this.b = str;
            this.c = bundle;
        }
    }

    public OpenAuthTask(Activity activity) {
        this.e = activity;
        com.alipay.sdk.sys.b.a().a(activity);
    }

    public void execute(String str, BizType bizType, Map<String, String> map, Callback callback, boolean z) {
        com.alipay.sdk.sys.a aVar = new com.alipay.sdk.sys.a(this.e, String.valueOf(map), "oa-" + bizType);
        this.f = callback;
        if (a(aVar, str, bizType, map, z)) {
            com.alipay.sdk.app.statistic.a.b(this.e, aVar, "", aVar.q);
        }
    }

    private boolean a(com.alipay.sdk.sys.a aVar, String str, BizType bizType, Map<String, String> map, boolean z) {
        PackageInfo packageInfo;
        String str2;
        if (this.d) {
            this.g.post(new a(this, 4000, "该 OpenAuthTask 已在执行", null, null));
            return true;
        }
        this.d = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - b <= 3000) {
            this.g.post(new a(this, 5000, "3s 内重复支付", null, null));
            return true;
        }
        b = elapsedRealtime;
        com.alipay.sdk.app.a.a("");
        String a2 = k.a(32);
        HashMap hashMap = new HashMap(map);
        hashMap.put("mqpPkgName", this.e.getPackageName());
        hashMap.put("mqpScene", "sdk");
        List<a.C0074a> o = com.alipay.sdk.data.a.p().o();
        if (!com.alipay.sdk.data.a.p().f2371a || o == null) {
            o = com.alipay.sdk.app.a.f2360a;
        }
        k.a a3 = k.a(aVar, this.e, o);
        if (a3 != null && !a3.a(aVar) && !a3.a() && (packageInfo = a3.f2408a) != null) {
            try {
                if (packageInfo.versionCode >= 122) {
                    try {
                        HashMap<String, String> a4 = com.alipay.sdk.sys.a.a(aVar);
                        a4.put("ts_scheme", String.valueOf(SystemClock.elapsedRealtime()));
                        hashMap.put("mqpLoc", new JSONObject(a4).toString());
                    } catch (Throwable th) {
                        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, "OpenAuthLocEx", th);
                    }
                    String a5 = a(bizType, hashMap);
                    f2350a.put(a2, this.f);
                    try {
                        str2 = a(elapsedRealtime, a2, bizType, a5);
                    } catch (JSONException e) {
                        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.al, e);
                        str2 = null;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        this.g.post(new a(this, 4000, OauthResult.RESULT_MSG_PARAMS_INVALID, null, null));
                        return true;
                    }
                    Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, new Uri.Builder().scheme("alipays").authority("platformapi").path(com.igexin.push.core.b.q).appendQueryParameter("appId", "20001129").appendQueryParameter(AssistPushConsts.MSG_TYPE_PAYLOAD, str2).build());
                    intent.addFlags(268435456);
                    intent.setPackage(a3.f2408a.packageName);
                    try {
                        com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.S, "" + elapsedRealtime);
                        a.C0076a.a(aVar, a2);
                        this.e.startActivity(intent);
                    } catch (Throwable th2) {
                        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, "StartWalletEx", th2);
                    }
                    return false;
                }
            } catch (Throwable unused) {
                this.g.post(new a(this, 4000, "业务参数错误", null, null));
                return true;
            }
        }
        if (!z) {
            this.g.post(new a(this, 4001, "支付宝未安装或签名错误", null, null));
            return true;
        }
        hashMap.put("mqpScheme", String.valueOf(str));
        hashMap.put("mqpNotifyName", a2);
        hashMap.put("mqpScene", "landing");
        String a6 = a(bizType, hashMap);
        Intent intent2 = new Intent(this.e, (Class<?>) H5OpenAuthActivity.class);
        intent2.putExtra("url", String.format("https://render.alipay.com/p/s/i?scheme=%s", Uri.encode(a6)));
        a.C0076a.a(aVar, intent2);
        this.e.startActivity(intent2);
        return false;
    }

    private String a(BizType bizType, Map<String, String> map) {
        if (bizType != null) {
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path(com.igexin.push.core.b.q).appendQueryParameter("appId", bizType.appId);
            if (AnonymousClass1.f2351a[bizType.ordinal()] == 1) {
                appendQueryParameter.appendQueryParameter("appClearTop", "false").appendQueryParameter("startMultApp", "YES");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                appendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return appendQueryParameter.build().toString();
        }
        throw new RuntimeException("missing bizType");
    }

    private String a(long j, String str, BizType bizType, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("startTime", String.valueOf(j));
        jSONObject.put(f.aC, str);
        jSONObject.put("package", this.e.getPackageName());
        if (bizType != null) {
            jSONObject.put("appId", bizType.appId);
        }
        jSONObject.put("sdkVersion", "h.a.3.7.9");
        jSONObject.put("mqpURL", str2);
        return Base64.encodeToString(jSONObject.toString().getBytes(Charset.forName("UTF-8")), 2);
    }

    public static void a(String str, int i, String str2, Bundle bundle) {
        Callback remove = f2350a.remove(str);
        if (remove != null) {
            try {
                remove.onResult(i, str2, bundle);
            } catch (Throwable th) {
                com.alipay.sdk.util.c.a(th);
            }
        }
    }
}
