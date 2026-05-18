package com.byazt.uzz;

import android.text.TextUtils;
import android.util.Log;
import com.byazt.cvx.t;
import com.byazt.ho.re;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 216, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.cv.st {

    @com.byazt.od.st(st = {0, 1, 216, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static l st = new l();
    }

    public static l st() {
        return st.st;
    }

    public void ix(String str) {
        ix(true, str);
    }

    public void ix(boolean z, String str) {
        if (ix()) {
            return;
        }
        if (z) {
            ix(new RuntimeException(str));
        }
        JSONObject jSONObject = new JSONObject();
        t.st(jSONObject, "msg", str);
        t.st(jSONObject, "stack", st(new Throwable()));
        sl.dm();
    }

    @Override // com.byazt.cv.st
    public void st(Throwable th, String str) {
        st(true, th, str);
    }

    public void st(boolean z, Throwable th, String str) {
        if (ix()) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        if (z) {
            ix(th);
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = th.getMessage();
        }
        t.st(jSONObject, "msg", str);
        t.st(jSONObject, "stack", Log.getStackTraceString(th));
        sl.dm();
    }

    private void ix(Throwable th) {
        if (re.ix(sl.getContext())) {
            throw new com.byazt.uzz.st(th);
        }
    }

    private boolean ix() {
        return sl.lg().optInt("enable_monitor", 1) != 1;
    }

    public void st(String str) {
        st(true, str);
    }

    public void st(boolean z, String str) {
        if (ix()) {
            return;
        }
        if (z) {
            ix(new RuntimeException(str));
        }
        JSONObject jSONObject = new JSONObject();
        t.st(jSONObject, "msg", str);
        t.st(jSONObject, "stack", st(new Throwable()));
        sl.dm();
    }

    public static String st(Throwable th) {
        try {
            return Log.getStackTraceString(th);
        } catch (Exception unused) {
            return null;
        }
    }
}
