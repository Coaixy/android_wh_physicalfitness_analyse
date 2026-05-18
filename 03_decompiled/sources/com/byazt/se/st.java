package com.byazt.se;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.se.mi;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.MainThread;
import com.huawei.openalliance.ad.constant.br;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 512, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public t ix;
    public String k;
    public dm l;
    public Handler mi;
    public mi re;
    public Context st;
    public volatile boolean eb = false;
    public final Map<String, mi> dm = new HashMap();

    public abstract Context getContext(m mVar);

    public void invokeMethod(final String str) {
        if (this.eb) {
            return;
        }
        ix().post(new Runnable() { // from class: com.byazt.se.st.1
            @Override // java.lang.Runnable
            public void run() {
                e eVar;
                if (st.this.eb) {
                    return;
                }
                try {
                    eVar = st.this.st(new JSONObject(str));
                } catch (Exception e) {
                    lg.ix("Exception thrown while parsing function.", e);
                    eVar = null;
                }
                if (!e.st(eVar)) {
                    st.this.st(eVar);
                    return;
                }
                lg.st("By pass invalid call: ".concat(String.valueOf(eVar)));
                if (eVar != null) {
                    st.this.ix(x.st(new f(eVar.st, "Failed to parse invocation.")), eVar);
                }
            }
        });
    }

    public Handler ix() {
        if (this.mi == null) {
            this.mi = new Handler(Looper.getMainLooper());
        }
        return this.mi;
    }

    public void l() {
        this.re.st();
        Iterator<mi> it = this.dm.values().iterator();
        while (it.hasNext()) {
            it.next().st();
        }
        ix().removeCallbacksAndMessages(null);
        this.eb = true;
    }

    public abstract String st();

    public abstract void st(m mVar);

    @AnyThread
    public abstract void st(String str);

    public void st(Looper looper) {
        if (looper == null) {
            return;
        }
        this.mi = new Handler(looper);
    }

    public void st(String str, e eVar) {
        st(str);
    }

    public final void ix(String str, e eVar) {
        JSONObject jSONObject;
        if (this.eb) {
            return;
        }
        if (TextUtils.isEmpty(eVar.re)) {
            lg.st("By passing js callback due to empty callback: ".concat(String.valueOf(str)));
            return;
        }
        if (!str.startsWith("{") || !str.endsWith(com.alipay.sdk.util.f.d)) {
            lg.st(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        st(ek.st().st("__msg_type", br.f.L).st("__callback_id", eVar.re).st("__params", jSONObject).ix(), eVar);
    }

    @MainThread
    public final void st(e eVar) {
        if (this.eb) {
            return;
        }
        String st = st();
        if (st == null) {
            st = "";
        }
        mi ix = ix(eVar.mi);
        if (ix == null) {
            lg.ix("Received call with unknown namespace, ".concat(String.valueOf(eVar)));
            if (this.ix != null) {
                st();
            }
            ix(x.st(new f(-4, "Namespace " + eVar.mi + " unknown.")), eVar);
            return;
        }
        re reVar = new re();
        reVar.ix = st;
        reVar.st = this.st;
        reVar.l = ix;
        try {
            mi.st st2 = ix.st(eVar, reVar);
            if (st2 == null) {
                lg.ix("Received call but not registered, ".concat(String.valueOf(eVar)));
                ix(x.st(new f(-2, "Function " + eVar.k + " is not registered.")), eVar);
                return;
            }
            if (st2.st) {
                ix(st2.ix, eVar);
            }
        } catch (Exception e) {
            lg.st("call finished with error, ".concat(String.valueOf(eVar)), e);
            ix(x.st(e), eVar);
        }
    }

    private mi ix(String str) {
        if (!TextUtils.equals(str, this.k) && !TextUtils.isEmpty(str)) {
            return this.dm.get(str);
        }
        return this.re;
    }

    public final void st(m mVar, jf jfVar) {
        this.st = getContext(mVar);
        this.l = mVar.k;
        this.ix = mVar.lg;
        this.re = new mi(mVar, this, jfVar);
        this.k = mVar.v;
        st(mVar);
    }

    public final <T> void st(String str, T t) {
        if (this.eb) {
            return;
        }
        String st = this.l.st((dm) t);
        lg.st("Sending js event: ".concat(String.valueOf(str)));
        st("{\"__msg_type\":\"event\",\"__event_id\":\"" + str + "\",\"__params\":" + st + com.alipay.sdk.util.f.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e st(JSONObject jSONObject) {
        String optString;
        Object opt;
        if (this.eb) {
            return null;
        }
        String optString2 = jSONObject.optString("__callback_id");
        String optString3 = jSONObject.optString("func");
        try {
            String string = jSONObject.getString("__msg_type");
            String str = "";
            try {
                opt = jSONObject.opt("params");
            } catch (Throwable unused) {
                optString = jSONObject.optString("params");
            }
            if (opt != null) {
                if (opt instanceof JSONObject) {
                    optString = String.valueOf((JSONObject) opt);
                    String string2 = jSONObject.getString("JSSDK");
                    String optString4 = jSONObject.optString("namespace");
                    return e.st().st(string2).ix(string).l(optString3).k(optString).eb(optString2).re(optString4).mi(jSONObject.optString("__iframe_url")).st();
                }
                if (opt instanceof String) {
                    str = (String) opt;
                } else {
                    str = String.valueOf(opt);
                }
            }
            optString = str;
            String string22 = jSONObject.getString("JSSDK");
            String optString42 = jSONObject.optString("namespace");
            return e.st().st(string22).ix(string).l(optString3).k(optString).eb(optString2).re(optString42).mi(jSONObject.optString("__iframe_url")).st();
        } catch (JSONException e) {
            lg.ix("Failed to create call.", e);
            return e.st(optString2, -1);
        }
    }
}
