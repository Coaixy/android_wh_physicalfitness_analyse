package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.data.a;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.f;
import com.alipay.sdk.util.i;
import com.alipay.sdk.util.k;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.g.s;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PayTask {

    /* renamed from: a, reason: collision with root package name */
    static final Object f2356a = e.class;
    private static long i = 0;
    private static final long j = 3000;
    private static long k = -1;
    private Activity b;
    private com.alipay.sdk.widget.a c;
    private final String d = "wappaygw.alipay.com/service/rest.htm";
    private final String e = "mclient.alipay.com/service/rest.htm";
    private final String f = "mclient.alipay.com/home/exterfaceAssign.htm";
    private final String g = "mclient.alipay.com/cashier/mobilepay.htm";
    private Map<String, a> h = new HashMap();

    public class a {
        private String b;
        private String c;
        private String d;
        private String e;

        private a() {
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = "";
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.d;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.e;
        }

        public void a(String str) {
            this.b = str;
        }

        public void b(String str) {
            this.d = str;
        }

        public void c(String str) {
            this.c = str;
        }

        public void d(String str) {
            this.e = str;
        }
    }

    public PayTask(Activity activity) {
        this.b = activity;
        com.alipay.sdk.sys.b.a().a(this.b);
        this.c = new com.alipay.sdk.widget.a(activity, com.alipay.sdk.widget.a.b);
    }

    private static boolean b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - k < 3000) {
            return true;
        }
        k = elapsedRealtime;
        return false;
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                com.alipay.sdk.sys.b.a().a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - i < com.alipay.sdk.data.a.p().f()) {
                    return false;
                }
                i = elapsedRealtime;
                com.alipay.sdk.data.a.p().a(com.alipay.sdk.sys.a.a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                com.alipay.sdk.util.c.a(e);
                return false;
            }
        }
    }

    public void dismissLoading() {
        com.alipay.sdk.widget.a aVar = this.c;
        if (aVar != null) {
            aVar.c();
            this.c = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x009a A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #1 {all -> 0x001c, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0013, B:10:0x0078, B:12:0x0080, B:14:0x00e1, B:16:0x00e9, B:18:0x014c, B:20:0x015d, B:22:0x016b, B:24:0x0189, B:26:0x01b5, B:29:0x01ea, B:35:0x0220, B:38:0x01c6, B:40:0x01cc, B:42:0x01da, B:45:0x0292, B:47:0x029a, B:49:0x02a2, B:51:0x02a8, B:54:0x02b2, B:56:0x02bc, B:58:0x02cc, B:61:0x0327, B:64:0x0338, B:67:0x0349, B:69:0x0385, B:71:0x038b, B:73:0x0391, B:79:0x03c7, B:82:0x00f1, B:84:0x00f9, B:86:0x0101, B:88:0x0113, B:91:0x0088, B:93:0x009a, B:96:0x001f, B:98:0x0031), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.String fetchOrderInfoFromH5PayUrl(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.fetchOrderInfoFromH5PayUrl(java.lang.String):java.lang.String");
    }

    public synchronized String fetchTradeToken() {
        return f.a(new com.alipay.sdk.sys.a(this.b, "", "fetchTradeToken"), this.b.getApplicationContext());
    }

    public String getVersion() {
        return "15.7.9";
    }

    public synchronized H5PayResultModel h5Pay(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        try {
            String[] split = a(aVar, str, z).split(";");
            HashMap hashMap = new HashMap();
            for (String str2 : split) {
                int indexOf = str2.indexOf("={");
                if (indexOf >= 0) {
                    String substring = str2.substring(0, indexOf);
                    hashMap.put(substring, a(str2, substring));
                }
            }
            if (hashMap.containsKey(i.f2404a)) {
                h5PayResultModel.setResultCode(hashMap.get(i.f2404a));
            }
            h5PayResultModel.setReturnUrl(a(str, hashMap));
            if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl())) {
                com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ah, "");
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ai, th);
            com.alipay.sdk.util.c.a(th);
        }
        return h5PayResultModel;
    }

    public synchronized String pay(String str, boolean z) {
        return a(new com.alipay.sdk.sys.a(this.b, str, "pay"), str, z);
    }

    public synchronized boolean payInterceptorWithUrl(String str, final boolean z, final H5PayCallback h5PayCallback) {
        final String fetchOrderInfoFromH5PayUrl;
        try {
            fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
            if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
                com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "intercepted: " + fetchOrderInfoFromH5PayUrl);
                new Thread(new Runnable() { // from class: com.alipay.sdk.app.PayTask.1
                    @Override // java.lang.Runnable
                    public void run() {
                        H5PayResultModel h5Pay = PayTask.this.h5Pay(new com.alipay.sdk.sys.a(PayTask.this.b, fetchOrderInfoFromH5PayUrl, "payInterceptorWithUrl"), fetchOrderInfoFromH5PayUrl, z);
                        com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "inc finished: " + h5Pay.getResultCode());
                        h5PayCallback.onPayResult(h5Pay);
                    }
                }).start();
            }
        } catch (Throwable th) {
            throw th;
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        com.alipay.sdk.sys.a aVar;
        aVar = new com.alipay.sdk.sys.a(this.b, str, "payV2");
        return i.a(aVar, a(aVar, str, z));
    }

    public void showLoading() {
        com.alipay.sdk.widget.a aVar = this.c;
        if (aVar != null) {
            aVar.b();
        }
    }

    private synchronized String a(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        Context applicationContext;
        String str2;
        if (b()) {
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, "RepPay", "");
            return b.d();
        }
        if (z) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            String substring = str.substring(str.indexOf("payment_inst=") + 13);
            int indexOf = substring.indexOf(38);
            if (indexOf > 0) {
                substring = substring.substring(0, indexOf);
            }
            com.alipay.sdk.app.a.a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            com.alipay.sdk.app.a.a("");
        }
        if (str.contains(com.alipay.sdk.cons.a.t)) {
            com.alipay.sdk.cons.a.u = true;
        }
        if (com.alipay.sdk.cons.a.u) {
            if (str.startsWith(com.alipay.sdk.cons.a.v)) {
                str = str.substring(str.indexOf(com.alipay.sdk.cons.a.v) + 53);
            } else if (str.startsWith(com.alipay.sdk.cons.a.w)) {
                str = str.substring(str.indexOf(com.alipay.sdk.cons.a.w) + 52);
            }
        }
        String str3 = "";
        try {
            com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay prepared: " + str);
            str3 = a(str, aVar);
            com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay raw result: " + str3);
            f.a(aVar, this.b.getApplicationContext(), str3);
            com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.P, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.Q, i.a(str3, i.f2404a) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i.a(str3, i.b));
            if (!com.alipay.sdk.data.a.p().n()) {
                com.alipay.sdk.data.a.p().a(aVar, this.b.getApplicationContext());
            }
            dismissLoading();
            applicationContext = this.b.getApplicationContext();
            str2 = aVar.q;
        } catch (Throwable th) {
            try {
                str3 = b.c();
                com.alipay.sdk.util.c.a(th);
                com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.P, "" + SystemClock.elapsedRealtime());
                com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.Q, i.a(str3, i.f2404a) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i.a(str3, i.b));
                if (!com.alipay.sdk.data.a.p().n()) {
                    com.alipay.sdk.data.a.p().a(aVar, this.b.getApplicationContext());
                }
                dismissLoading();
                applicationContext = this.b.getApplicationContext();
                str2 = aVar.q;
            } catch (Throwable th2) {
                com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.P, "" + SystemClock.elapsedRealtime());
                com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.Q, i.a(str3, i.f2404a) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i.a(str3, i.b));
                if (!com.alipay.sdk.data.a.p().n()) {
                    com.alipay.sdk.data.a.p().a(aVar, this.b.getApplicationContext());
                }
                dismissLoading();
                com.alipay.sdk.app.statistic.a.b(this.b.getApplicationContext(), aVar, str, aVar.q);
                throw th2;
            }
        }
        com.alipay.sdk.app.statistic.a.b(applicationContext, aVar, str, str2);
        com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay returning: " + str3);
        return str3;
    }

    private static final String a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    private boolean a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                String str3 = strArr[i2];
                if (!TextUtils.isEmpty(map.get(str3))) {
                    str2 = map.get(str3);
                    break;
                }
                i2++;
            } else {
                str2 = "";
                break;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append("&");
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append("\"");
        return true;
    }

    private String a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        String str2;
        String str3;
        boolean equals = "9000".equals(map.get(i.f2404a));
        String str4 = map.get("result");
        a remove = this.h.remove(str);
        if (remove == null) {
            str2 = "";
        } else {
            str2 = remove.b();
        }
        if (remove == null) {
            str3 = "";
        } else {
            str3 = remove.d();
        }
        a(str2, str3);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str4.length() > 15) {
            String a2 = a(k.a("&callBackUrl=\"", "\"", str4), k.a("&call_back_url=\"", "\"", str4), k.a(com.alipay.sdk.cons.a.r, "\"", str4), URLDecoder.decode(k.a(com.alipay.sdk.cons.a.s, "&", str4), s.b), URLDecoder.decode(k.a("&callBackUrl=", "&", str4), s.b), k.a("call_back_url=\"", "\"", str4));
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        if (remove != null) {
            String a3 = equals ? remove.a() : remove.c();
            if (!TextUtils.isEmpty(a3)) {
                return a3;
            }
        }
        if (remove == null) {
            return "";
        }
        return com.alipay.sdk.data.a.p().e();
    }

    private String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(f.d));
    }

    private e.c a() {
        return new e.c() { // from class: com.alipay.sdk.app.PayTask.2
            @Override // com.alipay.sdk.util.e.c
            public void a() {
            }

            @Override // com.alipay.sdk.util.e.c
            public void b() {
                PayTask.this.dismissLoading();
            }
        };
    }

    private String a(String str, com.alipay.sdk.sys.a aVar) {
        String a2 = aVar.a(str);
        if (a2.contains("paymethod=\"expressGateway\"")) {
            return a(aVar, a2);
        }
        List<a.C0074a> o = com.alipay.sdk.data.a.p().o();
        if (!com.alipay.sdk.data.a.p().f2371a || o == null) {
            o = com.alipay.sdk.app.a.f2360a;
        }
        if (k.b(aVar, this.b, o)) {
            e eVar = new e(this.b, aVar, a());
            com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay inner started: " + a2);
            String a3 = eVar.a(a2);
            com.alipay.sdk.util.c.b(com.alipay.sdk.cons.a.x, "pay inner raw result: " + a3);
            eVar.a();
            if (!TextUtils.equals(a3, e.f2397a) && !TextUtils.equals(a3, e.b)) {
                if (TextUtils.isEmpty(a3)) {
                    return b.c();
                }
                if (!a3.contains(PayResultActivity.f2353a)) {
                    return a3;
                }
                com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ae);
                return a(aVar, a2, o, a3, this.b);
            }
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ac);
            return a(aVar, a2);
        }
        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ad);
        return a(aVar, a2);
    }

    private static String a(com.alipay.sdk.sys.a aVar, String str, List<a.C0074a> list, String str2, Activity activity) {
        k.a a2 = k.a(aVar, activity, list);
        if (a2 == null || a2.a(aVar) || a2.a() || !TextUtils.equals(a2.f2408a.packageName, PayResultActivity.c)) {
            return str2;
        }
        com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        Object obj = new Object();
        HashMap<String, Object> hashMap = PayResultActivity.b;
        hashMap.put(valueOf, obj);
        Intent intent = new Intent(activity, (Class<?>) PayResultActivity.class);
        intent.putExtra(PayResultActivity.e, str);
        intent.putExtra(PayResultActivity.f, activity.getPackageName());
        intent.putExtra(PayResultActivity.d, valueOf);
        a.C0076a.a(aVar, intent);
        activity.startActivity(intent);
        synchronized (hashMap.get(valueOf)) {
            try {
                com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "PayTask wait");
                hashMap.get(valueOf).wait();
            } catch (InterruptedException unused) {
                com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "PayTask interrupted");
                return b.c();
            }
        }
        String str3 = PayResultActivity.a.b;
        com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "PayTask ret: " + str3);
        return str3;
    }

    private String a(com.alipay.sdk.sys.a aVar, String str) {
        String a2;
        showLoading();
        c cVar = null;
        try {
            try {
                try {
                    JSONObject c = new com.alipay.sdk.packet.impl.f().a(aVar, this.b.getApplicationContext(), str).c();
                    String optString = c.optString("end_code", null);
                    List<com.alipay.sdk.protocol.b> a3 = com.alipay.sdk.protocol.b.a(c.optJSONObject(com.alipay.sdk.cons.c.c).optJSONObject(com.alipay.sdk.cons.c.d));
                    for (int i2 = 0; i2 < a3.size(); i2++) {
                        if (a3.get(i2).b() == com.alipay.sdk.protocol.a.Update) {
                            com.alipay.sdk.protocol.b.a(a3.get(i2));
                        }
                    }
                    a(aVar, c);
                    dismissLoading();
                    com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.q);
                    for (int i3 = 0; i3 < a3.size(); i3++) {
                        com.alipay.sdk.protocol.b bVar = a3.get(i3);
                        if (bVar.b() == com.alipay.sdk.protocol.a.WapPay) {
                            a2 = a(aVar, bVar);
                        } else if (bVar.b() == com.alipay.sdk.protocol.a.OpenWeb) {
                            a2 = a(aVar, bVar, optString);
                        }
                        dismissLoading();
                        com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.q);
                        return a2;
                    }
                } catch (IOException e) {
                    c b = c.b(c.NETWORK_ERROR.a());
                    com.alipay.sdk.app.statistic.a.a(aVar, "net", e);
                    dismissLoading();
                    com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.q);
                    cVar = b;
                }
            } catch (Throwable th) {
                com.alipay.sdk.util.c.a(th);
                com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.v, th);
            }
            dismissLoading();
            com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.q);
            if (cVar == null) {
                cVar = c.b(c.FAILED.a());
            }
            return b.a(cVar.a(), cVar.b(), "");
        } catch (Throwable th2) {
            dismissLoading();
            com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.q);
            throw th2;
        }
    }

    private void a(com.alipay.sdk.sys.a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString(com.alipay.sdk.tid.a.d);
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
                return;
            }
            com.alipay.sdk.tid.a.a(com.alipay.sdk.sys.b.a().b()).a(optString, optString2);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.J, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        r0 = r6.c();
        r11 = com.alipay.sdk.app.b.a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.k.b(r10, r0[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(com.alipay.sdk.sys.a r10, com.alipay.sdk.protocol.b r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.a(com.alipay.sdk.sys.a, com.alipay.sdk.protocol.b, java.lang.String):java.lang.String");
    }

    private String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.protocol.b bVar) {
        String[] c = bVar.c();
        Intent intent = new Intent(this.b, (Class<?>) H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        if (c.length == 2) {
            bundle.putString("cookie", c[1]);
        }
        intent.putExtras(bundle);
        a.C0076a.a(aVar, intent);
        this.b.startActivity(intent);
        Object obj = f2356a;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException e) {
                com.alipay.sdk.util.c.a(e);
                return b.c();
            }
        }
        String a2 = b.a();
        return TextUtils.isEmpty(a2) ? b.c() : a2;
    }
}
