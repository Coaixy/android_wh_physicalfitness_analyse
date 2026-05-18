package com.byazt.se;

import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 512, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public sl st;

    private dm(sl slVar) {
        this.st = slVar;
    }

    public static dm st(sl slVar) {
        return new dm(slVar);
    }

    public <T> T st(String str, Type type) throws JSONException {
        st(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) new JSONObject(str) : (T) this.st.st(str, type);
    }

    public <T> String st(T t) {
        String obj;
        if (t == null) {
            return "{}";
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            obj = this.st.st(t);
        } else {
            obj = t.toString();
        }
        st(obj);
        return obj;
    }

    private static void st(String str) {
        if (str.startsWith("{") && str.endsWith(com.alipay.sdk.util.f.d)) {
            return;
        }
        lg.st(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
