package com.alipay.sdk.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.k;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.g.q;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2397a = "failed";
    public static final String b = "scheme_failed";
    private Activity c;
    private volatile IAlixPay d;
    private boolean f;
    private c g;
    private final com.alipay.sdk.sys.a h;
    private final Object e = IAlixPay.class;
    private String i = null;

    public class a extends IRemoteServiceCallback.Stub {
        private a() {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public int getVersion() throws RemoteException {
            return 3;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public boolean isHideLoadingScreen() throws RemoteException {
            return false;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void payEnd(boolean z, String str) throws RemoteException {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            com.alipay.sdk.app.statistic.a.b(e.this.h, com.alipay.sdk.app.statistic.b.g, str, str2);
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            if (bundle == null) {
                bundle = new Bundle();
            }
            try {
                bundle.putInt("CallingPid", i);
                intent.putExtras(bundle);
            } catch (Exception e) {
                com.alipay.sdk.app.statistic.a.a(e.this.h, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.T, e);
            }
            intent.setClassName(str, str2);
            try {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                com.alipay.sdk.app.statistic.a.b(e.this.h, com.alipay.sdk.app.statistic.b.b, "isFg", runningAppProcessInfo.processName + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + runningAppProcessInfo.importance + HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            } catch (Throwable unused) {
            }
            try {
                if (e.this.c != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    e.this.c.startActivity(intent);
                    com.alipay.sdk.app.statistic.a.b(e.this.h, com.alipay.sdk.app.statistic.b.b, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                } else {
                    com.alipay.sdk.app.statistic.a.a(e.this.h, com.alipay.sdk.app.statistic.b.b, "ErrActNull", "");
                    Context d = e.this.h.d();
                    if (d != null) {
                        d.startActivity(intent);
                    }
                }
                e.this.g.b();
            } catch (Throwable th) {
                com.alipay.sdk.app.statistic.a.a(e.this.h, com.alipay.sdk.app.statistic.b.b, "ErrActNull", th);
                throw th;
            }
        }
    }

    public class b implements ServiceConnection {
        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.alipay.sdk.app.statistic.a.a(e.this.h, com.alipay.sdk.app.statistic.b.b, "srvCon");
            synchronized (e.this.e) {
                e.this.d = IAlixPay.Stub.asInterface(iBinder);
                e.this.e.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.alipay.sdk.app.statistic.a.a(e.this.h, com.alipay.sdk.app.statistic.b.b, "srvDis");
            e.this.d = null;
        }
    }

    public interface c {
        void a();

        void b();
    }

    public e(Activity activity, com.alipay.sdk.sys.a aVar, c cVar) {
        this.c = activity;
        this.h = aVar;
        this.g = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #0 {all -> 0x004f, blocks: (B:3:0x0003, B:6:0x0017, B:9:0x0023, B:11:0x002b, B:14:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004a, B:24:0x0055, B:27:0x005a, B:29:0x0064, B:33:0x0051, B:35:0x0015), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.data.a r2 = com.alipay.sdk.data.a.p()     // Catch: java.lang.Throwable -> L4f
            java.util.List r2 = r2.o()     // Catch: java.lang.Throwable -> L4f
            com.alipay.sdk.data.a r3 = com.alipay.sdk.data.a.p()     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.f2371a     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L15
            if (r2 != 0) goto L17
        L15:
            java.util.List<com.alipay.sdk.data.a$a> r2 = com.alipay.sdk.app.a.f2360a     // Catch: java.lang.Throwable -> L4f
        L17:
            com.alipay.sdk.sys.a r3 = r6.h     // Catch: java.lang.Throwable -> L4f
            android.app.Activity r4 = r6.c     // Catch: java.lang.Throwable -> L4f
            com.alipay.sdk.util.k$a r2 = com.alipay.sdk.util.k.a(r3, r4, r2)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L68
            com.alipay.sdk.sys.a r4 = r6.h     // Catch: java.lang.Throwable -> L4f
            boolean r4 = r2.a(r4)     // Catch: java.lang.Throwable -> L4f
            if (r4 != 0) goto L68
            boolean r4 = r2.a()     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L32
            goto L68
        L32:
            android.content.pm.PackageInfo r4 = r2.f2408a     // Catch: java.lang.Throwable -> L4f
            boolean r4 = com.alipay.sdk.util.k.a(r4)     // Catch: java.lang.Throwable -> L4f
            if (r4 == 0) goto L3b
            return r3
        L3b:
            android.content.pm.PackageInfo r3 = r2.f2408a     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L51
            java.lang.String r4 = "com.eg.android.AlipayGphone"
            java.lang.String r3 = r3.packageName     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r4.equals(r3)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L4a
            goto L51
        L4a:
            android.content.pm.PackageInfo r3 = r2.f2408a     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = r3.packageName     // Catch: java.lang.Throwable -> L4f
            goto L55
        L4f:
            r2 = move-exception
            goto L69
        L51:
            java.lang.String r0 = com.alipay.sdk.util.k.a()     // Catch: java.lang.Throwable -> L4f
        L55:
            android.content.pm.PackageInfo r3 = r2.f2408a     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L5a
            r1 = r3
        L5a:
            com.alipay.sdk.data.a r3 = com.alipay.sdk.data.a.p()     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.m()     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L72
            r6.a(r2)     // Catch: java.lang.Throwable -> L4f
            goto L72
        L68:
            return r3
        L69:
            com.alipay.sdk.sys.a r3 = r6.h
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.statistic.a.a(r3, r4, r5, r2)
        L72:
            java.lang.String r7 = r6.a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String):java.lang.String");
    }

    private void a(k.a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar == null || (packageInfo = aVar.f2408a) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.c.startActivity(intent);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.X, th);
        }
        Thread.sleep(200L);
    }

    private String a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        com.alipay.sdk.sys.a aVar;
        int i = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay bind or scheme");
        com.alipay.sdk.app.statistic.a.b(this.h, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.R, str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str4);
        if (k.e()) {
            com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BindSkipByModel");
            str3 = f2397a;
        } else {
            Pair<String, Boolean> a2 = a(str, str2, this.h);
            str3 = (String) a2.first;
            try {
                if (f2397a.equals(str3) && ((Boolean) a2.second).booleanValue() && com.alipay.sdk.data.a.p().l()) {
                    com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BindRetry");
                    str3 = (String) a(str, str2, this.h).first;
                }
            } catch (Throwable th) {
                com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BindRetryEx", th);
            }
        }
        com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay bind result: " + str3);
        Activity activity = this.c;
        com.alipay.sdk.sys.a aVar2 = this.h;
        com.alipay.sdk.app.statistic.a.a(activity, aVar2, str, aVar2.q);
        if (f2397a.equals(str3)) {
            if (!com.alipay.sdk.data.a.p().c()) {
                com.alipay.sdk.app.statistic.a.b(this.h, com.alipay.sdk.app.statistic.b.b, "BSPNotStartByConfig", "");
                return str3;
            }
            if (c.q.hnadsb.equals(str2) && i > 125) {
                if (com.alipay.sdk.data.a.p().i() && (aVar = this.h) != null && k.b(aVar.s) != 0) {
                    com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPNotStartByUsr");
                    return str3;
                }
                Activity activity2 = this.c;
                if (activity2 != null && a(str2, activity2, this.h)) {
                    return a(str, str2);
                }
                return b;
            }
            com.alipay.sdk.app.statistic.a.b(this.h, com.alipay.sdk.app.statistic.b.b, "BSPNotStartByPkg", str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i);
        }
        return str3;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private String a(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject;
        String str7 = str;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        String a2 = k.a(32);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.alipay.sdk.app.statistic.a.b(this.h, com.alipay.sdk.app.statistic.b.b, "BSPStart", a2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + elapsedRealtime);
        a.C0076a.a(this.h, a2);
        AlipayResultActivity.f2345a.put(a2, new AlipayResultActivity.a() { // from class: com.alipay.sdk.util.e.1
            @Override // com.alipay.sdk.app.AlipayResultActivity.a
            public void a(int i, String str8, String str9) {
                e.this.i = com.alipay.sdk.app.b.a(i, str8, str9);
                countDownLatch.countDown();
            }
        });
        try {
            try {
                String[] split = str7.split("&", -1);
                int length = split.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str4 = null;
                        str5 = "";
                        str6 = str5;
                        jSONObject = null;
                        break;
                    }
                    str4 = split[i];
                    if (str4.startsWith(com.alipay.sdk.sys.a.d)) {
                        String substring = str4.substring(str4.indexOf("{"), str4.lastIndexOf(f.d) + 1);
                        int indexOf = str4.indexOf(substring);
                        str6 = str4.substring(0, indexOf);
                        str5 = str4.substring(indexOf + substring.length());
                        jSONObject = new JSONObject(substring);
                        if (jSONObject.optString(q.e).equals("h5tonative")) {
                            jSONObject.put(q.e, "h5tonative_scheme");
                        } else {
                            jSONObject.put(q.e, "h5tonative_sdkscheme");
                        }
                    } else {
                        i++;
                    }
                }
            } catch (Throwable th) {
                com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPEx", th);
                return b;
            }
        } catch (Exception e) {
            try {
                com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPSCReplaceEx", e, Base64.encodeToString(str.getBytes(), 2));
            } catch (InterruptedException e2) {
                com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPWaiting", e2);
                com.alipay.sdk.app.c cVar = com.alipay.sdk.app.c.PAY_WAITTING;
                return com.alipay.sdk.app.b.a(cVar.a(), cVar.b(), "");
            }
        }
        if (!TextUtils.isEmpty(str4)) {
            if (str7.indexOf(str4) == str7.lastIndexOf(str4)) {
                str7 = str7.replace(str4, str6 + jSONObject.toString() + str5);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("sourcePid", Binder.getCallingPid());
                jSONObject2.put(com.alipay.sdk.cons.b.d, str7);
                jSONObject2.put("pkgName", this.c.getPackageName());
                jSONObject2.put(com.umeng.analytics.pro.f.aC, a2);
                String encodeToString = Base64.encodeToString(jSONObject2.toString().getBytes("UTF-8"), 2);
                Uri.Builder appendQueryParameter = new Uri.Builder().scheme("alipays").authority("platformapi").path(com.igexin.push.core.b.q).appendQueryParameter("appId", "20000125");
                appendQueryParameter.appendQueryParameter("mqpSchemePay", encodeToString);
                try {
                    HashMap<String, String> a3 = com.alipay.sdk.sys.a.a(this.h);
                    a3.put("ts_scheme", String.valueOf(elapsedRealtime));
                    appendQueryParameter.appendQueryParameter("mqpLoc", new JSONObject(a3).toString());
                } catch (Throwable th2) {
                    com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPLocEx", th2);
                }
                String uri = appendQueryParameter.build().toString();
                Intent intent = new Intent();
                intent.setPackage(str2);
                intent.addFlags(268435456);
                intent.setData(Uri.parse(uri));
                Activity activity = this.c;
                com.alipay.sdk.sys.a aVar = this.h;
                com.alipay.sdk.app.statistic.a.a(activity, aVar, str7, aVar.q);
                this.c.startActivity(intent);
                com.alipay.sdk.data.a.p().a(this.h, this.c.getApplicationContext());
                com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay scheme waiting " + uri);
                countDownLatch.await();
                String str8 = this.i;
                try {
                    str3 = i.a(this.h, str8).get(i.f2404a);
                    if (str3 == null) {
                        str3 = com.igexin.push.core.b.m;
                    }
                } catch (Throwable th3) {
                    com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPStatEx", th3);
                    str3 = "unknown";
                }
                com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPDone-" + str3);
                if (!TextUtils.isEmpty(str8)) {
                    return str8;
                }
                com.alipay.sdk.app.statistic.a.a(this.h, com.alipay.sdk.app.statistic.b.b, "BSPEmpty");
                return b;
            }
            throw new RuntimeException("multi ctx_args");
        }
        throw new RuntimeException("empty ctx_args");
    }

    private static boolean a(String str, Context context, com.alipay.sdk.sys.a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0272 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.String, java.lang.Boolean> a(java.lang.String r18, java.lang.String r19, com.alipay.sdk.sys.a r20) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String, java.lang.String, com.alipay.sdk.sys.a):android.util.Pair");
    }

    public void a() {
        this.c = null;
        this.g = null;
    }
}
