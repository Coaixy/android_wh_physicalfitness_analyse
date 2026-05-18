package com.byazt.aw;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class i implements com.byazt.zle.st {
    public final String st;

    public i(String str) {
        this.st = str;
    }

    @Override // com.byazt.zle.st
    public String ix() {
        return this.st;
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st;
        if (map == null || map.size() <= 0 || (st = st(this.st, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return st;
    }

    public String toString() {
        return "VariableNode [literals=" + this.st + "]";
    }

    @Override // com.byazt.zle.st
    public com.byazt.pob.eb st() {
        return com.byazt.pob.re.VARIABLE;
    }

    public Object st(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st(str.split("\\."), 0, jSONObject);
    }

    private Object st(String[] strArr, int i, JSONObject jSONObject) {
        Object opt;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int indexOf = str.indexOf("[");
            int indexOf2 = str.indexOf("]");
            if (indexOf >= 0 && indexOf2 >= 0 && indexOf <= indexOf2) {
                String substring = str.substring(0, indexOf);
                try {
                    int parseInt = Integer.parseInt(str.substring(indexOf + 1, indexOf2));
                    Object opt2 = jSONObject.opt(substring);
                    opt = opt2 instanceof JSONArray ? ((JSONArray) opt2).opt(parseInt) : null;
                } catch (NumberFormatException e) {
                    com.byazt.hd.ax.st(e);
                    return null;
                }
            } else {
                opt = jSONObject.opt(str);
            }
            if (i == strArr.length - 1) {
                return opt;
            }
            if (opt instanceof String) {
                try {
                    return st(strArr, i + 1, new JSONObject((String) opt));
                } catch (JSONException e2) {
                    com.byazt.hd.ax.st(e2);
                    return opt;
                }
            }
            if (opt instanceof JSONObject) {
                return st(strArr, i + 1, (JSONObject) opt);
            }
        }
        return null;
    }
}
