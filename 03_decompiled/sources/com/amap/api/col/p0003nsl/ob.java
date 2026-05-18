package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mr;
import com.kuaishou.weapon.p0.t;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ob {

    /* renamed from: a, reason: collision with root package name */
    private mr f3045a;

    public ob(String str) {
        this.f3045a = null;
        try {
            this.f3045a = new mr.a(str, "1.0", "1.0.0").a(new String[]{"info"}).a();
        } catch (me unused) {
        }
    }

    public final void a(Context context, mr mrVar) {
        JSONArray jSONArray;
        if (mrVar == null) {
            return;
        }
        ArrayList<mr> arrayList = new ArrayList();
        arrayList.add(mrVar);
        if (arrayList.size() == 0) {
            jSONArray = new JSONArray();
        } else {
            jSONArray = new JSONArray();
            for (mr mrVar2 : arrayList) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("a", mrVar2.a());
                    jSONObject.put("b", mrVar2.b());
                    jSONObject.put("c", mrVar2.c());
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; mrVar2.f() != null && i < mrVar2.f().length; i++) {
                        jSONArray2.put(mrVar2.f()[i]);
                    }
                    jSONObject.put(t.t, jSONArray2);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        String jSONArray3 = jSONArray.toString();
        if (TextUtils.isEmpty(jSONArray3)) {
            return;
        }
        oa.a(context, this.f3045a, "rbck", jSONArray3);
    }

    public final List<mr> a(Context context) {
        mr mrVar;
        try {
            JSONArray jSONArray = new JSONArray(oa.a(context, this.f3045a, "rbck"));
            if (jSONArray.length() == 0) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    mrVar = a(jSONArray.getJSONObject(i));
                } catch (JSONException unused) {
                    mrVar = null;
                }
                if (mrVar != null) {
                    arrayList.add(mrVar);
                }
            }
            return arrayList;
        } catch (JSONException unused2) {
            return new ArrayList();
        }
    }

    private static mr a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String optString = jSONObject.optString("a");
            String optString2 = jSONObject.optString("b");
            String optString3 = jSONObject.optString("c");
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray(t.t);
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.getString(i));
            }
            return new mr.a(optString, optString2, optString).a(optString3).a((String[]) arrayList.toArray(new String[0])).a();
        } catch (Throwable unused) {
            return null;
        }
    }
}
