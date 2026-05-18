package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.baidu.mobads.sdk.internal.a.c;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Observable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class bj extends Observable {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3543a = "b_f";
    public static final String b = "XAbstractProdTemplate";
    public static final String c = "error_message";
    public static final String d = "error_code";
    public static final String e = "error_uniqueid";
    protected static final String f = "instanceInfo";
    protected static final String g = "showState";
    protected RelativeLayout h;
    protected Context i;
    protected String j;
    public HashMap<String, String> o;
    public String p;
    public String q;
    protected bv k = bv.a();
    public IAdInterListener m = null;
    public boolean n = true;
    public int r = -1;
    protected long s = 0;
    public IOAdEventListener l = new a();

    public class a implements IOAdEventListener {
        public a() {
        }

        private String a(IOAdEvent iOAdEvent) {
            Map<String, Object> data;
            Object obj;
            if (iOAdEvent == null) {
                return null;
            }
            String message = iOAdEvent.getMessage();
            return (!TextUtils.isEmpty(message) || (data = iOAdEvent.getData()) == null || (obj = data.get("msg")) == null || !(obj instanceof String)) ? message : (String) obj;
        }

        @Override // com.baidu.mobads.sdk.api.IOAdEventListener
        public void run(IOAdEvent iOAdEvent) {
            bj.a(new bm(this, iOAdEvent));
        }
    }

    public bj(Context context) {
        this.i = context;
        aa.a().a(this.i, new bk(this));
    }

    public abstract void a();

    public void a(IOAdEvent iOAdEvent) {
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public void e(IOAdEvent iOAdEvent) {
    }

    public void f(IOAdEvent iOAdEvent) {
    }

    public void g(String str) {
    }

    public void h(IOAdEvent iOAdEvent) {
    }

    public void i(IOAdEvent iOAdEvent) {
    }

    public void j(IOAdEvent iOAdEvent) {
    }

    public void k(IOAdEvent iOAdEvent) {
    }

    public void l(IOAdEvent iOAdEvent) {
    }

    public void m() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.addEventListener(com.baidu.mobads.sdk.internal.a.c.h, new c.a());
            this.m.addEventListener(z.H, this.l);
            this.m.addEventListener(z.J, this.l);
            this.m.addEventListener(z.L, this.l);
            this.m.addEventListener(z.M, this.l);
            this.m.addEventListener(z.W, this.l);
            this.m.addEventListener(z.r, this.l);
            this.m.addEventListener(z.X, this.l);
            this.m.addEventListener(z.s, this.l);
            this.m.addEventListener(z.N, this.l);
            this.m.addEventListener(z.O, this.l);
            this.m.addEventListener(z.K, this.l);
            this.m.addEventListener(z.D, this.l);
            this.m.addEventListener(z.ac, this.l);
            this.m.addEventListener(z.ad, this.l);
            this.m.addEventListener(z.ae, this.l);
            this.m.addEventListener(z.aa, this.l);
            this.m.addEventListener(z.V, this.l);
            this.m.addEventListener(z.af, this.l);
            this.m.addEventListener(z.ag, this.l);
            this.m.addEventListener(z.ah, this.l);
            this.m.addEventListener(z.ai, this.l);
            this.m.addEventListener(z.aj, this.l);
            this.m.addEventListener(z.ak, this.l);
            this.m.addEventListener(z.al, this.l);
            this.m.addEventListener(z.am, this.l);
            this.m.addEventListener(z.ab, this.l);
            this.m.addEventListener(z.an, this.l);
            this.m.addEventListener(z.Y, this.l);
            this.m.addEventListener(z.ao, this.l);
            this.m.addEventListener(z.ap, this.l);
            this.m.addEventListener(z.aq, this.l);
        }
    }

    public void n() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onAttachedToWindow();
        }
    }

    public void o() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onDetachedFromWindow();
        }
    }

    public void p() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.destroyAd();
        }
    }

    public void q() {
    }

    public void r() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.removeAllListeners();
        }
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public View w() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            return iAdInterListener.getAdContainerView();
        }
        return null;
    }

    public void a(String str, boolean z) {
    }

    public void b(IOAdEvent iOAdEvent) {
    }

    public void c(IOAdEvent iOAdEvent) {
    }

    public void d(IOAdEvent iOAdEvent) {
    }

    public void e(String str) {
    }

    public void f(String str) {
    }

    public void g(IOAdEvent iOAdEvent) {
        r();
    }

    public void h() {
        this.m = (IAdInterListener) av.a(z.l, bu.a(this.i), (Class<?>[]) new Class[]{Context.class}, this.i);
        if (this.n) {
            return;
        }
        a();
    }

    public void i() {
        a(OauthResult.ERROR_MSG_SDK_NOT_INIT, 1, "");
    }

    public JSONObject j() {
        return new JSONObject();
    }

    public JSONObject k() {
        return new JSONObject();
    }

    public String l() {
        JSONObject j = j();
        JSONObject k = k();
        HashMap hashMap = new HashMap();
        hashMap.put("param_info", j);
        hashMap.put("ad_buss_param", k);
        a("get_request_token", (Map<String, Object>) hashMap);
        Object obj = hashMap.get("request_token");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public void a(boolean z, Map<String, Object> map) {
    }

    public void b(String str, boolean z) {
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            a("bidding id is empty", 2, "");
        }
        if (this.m != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("bid_id", str);
            a("load_bidding_ad", (Map<String, Object>) hashMap);
            return;
        }
        a("Initialization doesn't finish yet.", 1, "");
    }

    public void d(String str) {
    }

    public String i(String str) {
        IXAdContainerFactory c2;
        aa a2 = aa.a();
        if (a2 != null && (c2 = a2.c()) != null) {
            Object remoteParam = c2.getRemoteParam(str, new Object[0]);
            if (remoteParam instanceof String) {
                return (String) remoteParam;
            }
        }
        return null;
    }

    public void a(View view, JSONObject jSONObject) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(view, a(IAdInterListener.AdCommandType.AD_IMPRESSION, jSONObject));
        }
    }

    public void b(View view, JSONObject jSONObject) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(view, a(IAdInterListener.AdCommandType.AD_CLICK, jSONObject));
        }
    }

    public void a(Activity activity) {
        if (this.m != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("setActivity", activity);
            this.m.onAdTaskProcess(a(IAdInterListener.AdCommandType.CHANGE_ACTIVITY, new JSONObject()), hashMap);
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            a("bidding data is empty", 2, "");
        }
        if (this.m != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("bidding_data", str);
            a("load_bidding_data", (Map<String, Object>) hashMap);
            return;
        }
        a("Initialization doesn't finish yet.", 1, "");
    }

    public void h(String str) {
        this.q = str;
    }

    public void a(JSONObject jSONObject) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(a(IAdInterListener.AdCommandType.HANDLE_EVENT, jSONObject));
        }
    }

    public void b(int i) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onWindowVisibilityChanged(i);
        }
    }

    public void a(JSONObject jSONObject, Map<String, Object> map) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onAdTaskProcess(a(IAdInterListener.AdCommandType.HANDLE_EVENT, jSONObject), map);
        }
    }

    public JSONObject b(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject(map);
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(String str, Map<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", "server_bidding");
            jSONObject.put("msg", str);
            IAdInterListener iAdInterListener = this.m;
            if (iAdInterListener != null) {
                iAdInterListener.onAdTaskProcess(a(IAdInterListener.AdCommandType.HANDLE_EVENT, jSONObject), map);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void b(JSONObject jSONObject) {
        int i = this.r;
        if (i >= 0 && jSONObject != null) {
            try {
                jSONObject.put(f3543a, i);
            } catch (Throwable th) {
                this.k.a(th);
            }
        }
        if (jSONObject != null) {
            try {
                jSONObject.put(d.b, this.s);
            } catch (Throwable th2) {
                this.k.a(th2);
            }
        }
    }

    public void a(String str, boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        try {
            if (k.a(z, linkedHashMap, biddingListener)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uniqueId", str);
                jSONObject.put("result", z);
                try {
                    for (Map.Entry<String, Object> entry : linkedHashMap.entrySet()) {
                        jSONObject.put(String.valueOf(entry.getKey()), entry.getValue());
                    }
                } catch (Throwable th) {
                    az.f(th.getMessage());
                }
                IAdInterListener iAdInterListener = this.m;
                if (iAdInterListener != null) {
                    iAdInterListener.onAdTaskProcess(a("onBiddingResult", jSONObject), (Map<String, Object>) null);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void a(String str, HashMap<String, Object> hashMap) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", str);
            IAdInterListener iAdInterListener = this.m;
            if (iAdInterListener != null) {
                iAdInterListener.onAdTaskProcess(a(IAdInterListener.AdCommandType.NOVEL_EVENT, jSONObject), hashMap);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(boolean z) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            iAdInterListener.onWindowFocusChanged(z);
        }
    }

    public boolean a(int i, KeyEvent keyEvent) {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener != null) {
            return iAdInterListener.onKeyDown(i, keyEvent);
        }
        return false;
    }

    public void a(int i, String str, String str2) {
        r();
    }

    public void a(String str, int i, String str2) {
        r();
    }

    public static void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(new bl(runnable));
            }
        } catch (Exception unused) {
        }
    }

    public void a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.o = (HashMap) map;
    }

    private String a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return "bdsdk://" + str + "?jsonObj=" + Uri.encode(jSONObject.toString());
    }
}
