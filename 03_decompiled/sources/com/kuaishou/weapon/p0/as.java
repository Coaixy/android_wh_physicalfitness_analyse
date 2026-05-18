package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class as extends de {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f6329a;

    public as(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                Engine engine = Engine.getInstance(context);
                int intValue = Integer.valueOf(ci.d).intValue();
                String a2 = a(context);
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                String eopq = engine.eopq(intValue, 0, i, a2);
                if (TextUtils.isEmpty(eopq)) {
                    return;
                }
                this.f6329a = new JSONObject(eopq);
            } catch (Throwable unused) {
            }
        }
    }

    public JSONObject a() {
        return this.f6329a;
    }

    public String b(String str) {
        JSONObject jSONObject = this.f6329a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            return !TextUtils.isEmpty(string) ? string.replace("\n", "").replace("\t", PPSLabelView.Code) : string;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONArray c(String str) {
        JSONObject jSONObject = this.f6329a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.length() <= 3) {
                return null;
            }
            String replaceAll = string.replaceAll("\\n", "");
            if (!TextUtils.isEmpty(replaceAll)) {
                string = replaceAll;
            }
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 1) {
                return jSONArray;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject d(String str) {
        JSONObject jSONObject = this.f6329a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.length() <= 2) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.length() > 1) {
                return jSONObject2;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public String e(String str) {
        JSONObject jSONObject = this.f6329a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            if (string.length() > 2) {
                return string;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public String a(String str) {
        JSONObject jSONObject = this.f6329a;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private String a(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            h a2 = h.a(context, "re_po_rt");
            sb.append(a2.b(dd.aa, 1));
            sb.append(a2.b(dd.X, 1));
            sb.append(a2.b(dd.V, 1));
            sb.append(a2.b(dd.Z, 1));
            sb.append(a2.b(dd.ab, 1));
            sb.append(a2.b(dd.aj, 1));
            sb.append(a2.b(dd.Y, 1));
            sb.append(a2.b(dd.U, 1));
            sb.append(a2.b(dd.am, 1));
            sb.append(a2.b(dd.ak, 1));
            sb.append(a2.b(dd.al, 1));
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
