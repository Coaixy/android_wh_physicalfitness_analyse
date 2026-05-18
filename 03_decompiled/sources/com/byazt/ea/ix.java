package com.byazt.ea;

import android.webkit.JavascriptInterface;
import com.byazt.pn.l;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 321, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ix extends st {
    public final WebViewImpl ix;
    public final com.byazt.pn.st st;

    public ix(Object obj, String str, com.byazt.pn.st stVar, WebViewImpl webViewImpl) {
        super(obj, str);
        this.st = stVar;
        this.ix = webViewImpl;
    }

    private boolean eb(JSONObject jSONObject) {
        if (!st(jSONObject, "popWebview")) {
            return false;
        }
        l st = this.st.st();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("error_code", Integer.valueOf(st == null ? 1 : 0));
            jSONObject2.putOpt("result", Boolean.valueOf(st != null));
        } catch (Exception unused) {
        }
        this.ix.st(ix(), jSONObject.optString("__callback_id"), jSONObject2);
        return true;
    }

    private boolean ix(JSONObject jSONObject) {
        JSONObject ix = ix(jSONObject, "removeWebviewListener");
        if (ix == null) {
            return false;
        }
        String optString = ix.optString("event");
        if (optString == null || optString.length() <= 0) {
            return true;
        }
        this.st.ix(this.ix, optString);
        return true;
    }

    private boolean k(JSONObject jSONObject) {
        JSONObject ix = ix(jSONObject, "pushWebview");
        if (ix == null) {
            return false;
        }
        int st = this.st.st(ix.optString("url"));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("error_code", Integer.valueOf(st));
            jSONObject2.putOpt("result", Boolean.valueOf(st == 0));
        } catch (Exception unused) {
        }
        this.ix.st(ix(), jSONObject.optString("__callback_id"), jSONObject2);
        return true;
    }

    private boolean l(JSONObject jSONObject) {
        JSONObject ix = ix(jSONObject, "sendWebviewEvent");
        if (ix == null) {
            return false;
        }
        String optString = ix.optString("event");
        if (optString == null) {
            return true;
        }
        this.st.st(this.ix, ix(), optString, ix.opt(RemoteMessageConst.MessageBody.PARAM));
        return true;
    }

    private boolean st(JSONObject jSONObject) {
        JSONObject ix = ix(jSONObject, "addWebviewListener");
        if (ix == null) {
            return false;
        }
        String optString = ix.optString("event");
        if (optString == null || optString.length() <= 0) {
            return true;
        }
        this.st.st(this.ix, optString);
        return true;
    }

    @Override // com.byazt.ea.st
    @JavascriptInterface
    public Object invokeMethod(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.contains("popWebview")) {
            if (eb(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("pushWebview")) {
            if (k(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("addWebviewListener")) {
            if (st(new JSONObject(str))) {
                return null;
            }
        } else {
            if (!str.contains("removeWebviewListener")) {
                if (str.contains("sendWebviewEvent")) {
                    if (l(new JSONObject(str))) {
                        return null;
                    }
                }
                return super.invokeMethod(str);
            }
            if (ix(new JSONObject(str))) {
                return null;
            }
        }
        return super.invokeMethod(str);
    }

    private JSONObject ix(JSONObject jSONObject, String str) {
        if (st(jSONObject, str)) {
            return jSONObject.optJSONObject("params");
        }
        return null;
    }

    private boolean st(JSONObject jSONObject, String str) {
        return jSONObject.optString("func").equals(str);
    }
}
