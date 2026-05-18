package com.byazt.rk;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.oq.st;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1908, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.oq.st {
    public ix() {
    }

    public static ix eb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ix(new JSONObject(str));
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    public static ix ix(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ix ixVar = new ix();
        ixVar.st(jSONObject.optString("name"));
        ixVar.ix(jSONObject.optString("version"));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    st.C0243st c0243st = new st.C0243st();
                    c0243st.st(optJSONObject.optString("url"));
                    c0243st.ix(optJSONObject.optString("md5"));
                    c0243st.st(optJSONObject.optInt("level"));
                    arrayList.add(c0243st);
                }
            }
        }
        ixVar.st(arrayList);
        if (ixVar.re()) {
            return ixVar;
        }
        return null;
    }

    @Override // com.byazt.oq.st
    public String dm() {
        if (!re()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", ix());
            jSONObject.putOpt("version", l());
            JSONArray jSONArray = new JSONArray();
            if (getResources() != null) {
                for (st.C0243st c0243st : getResources()) {
                    if (c0243st != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("url", c0243st.st());
                        jSONObject2.putOpt("md5", c0243st.ix());
                        jSONObject2.putOpt("level", Integer.valueOf(c0243st.l()));
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.oq.st
    public boolean re() {
        return (TextUtils.isEmpty(l()) || TextUtils.isEmpty(ix())) ? false : true;
    }

    public ix(com.byazt.oq.st stVar) {
        if (stVar != null) {
            st(stVar.ix());
            ix(stVar.l());
            st(stVar.getResources());
        }
    }
}
