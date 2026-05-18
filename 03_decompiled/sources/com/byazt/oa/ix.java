package com.byazt.oa;

import com.byazt.lx.t;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1271, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st {
    private String ix(com.byazt.lx.ix ixVar) throws NullPointerException {
        return ixVar.st().ix().toString();
    }

    @Override // com.byazt.oa.st
    public void st(com.byazt.lx.ix ixVar, InetSocketAddress inetSocketAddress, Proxy proxy, t tVar, IOException iOException) {
        try {
            ((com.byazt.ze.lg) com.byazt.zx.l.st("event")).onExceptionEvent("okhttp_connectFailed", st(ixVar), iOException);
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.oa.st
    public void st(com.byazt.lx.ix ixVar, IOException iOException) {
        try {
            ((com.byazt.ze.lg) com.byazt.zx.l.st("event")).onExceptionEvent("okhttp_callFailed", st(ixVar), iOException);
        } catch (Exception unused) {
        }
    }

    private JSONObject st(com.byazt.lx.ix ixVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", ix(ixVar));
        return jSONObject;
    }
}
