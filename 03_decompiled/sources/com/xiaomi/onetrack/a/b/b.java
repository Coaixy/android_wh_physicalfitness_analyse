package com.xiaomi.onetrack.a.b;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.b.h;
import com.xiaomi.onetrack.f.b;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends com.xiaomi.onetrack.f.b {
    private static final String d = s.d(new byte[]{44, 99, 35, 92, 113, 71, 4, 11, 70}, "c7b841");
    private List<a> e = null;

    public b(String str, String str2, String str3, String str4) {
        try {
            a(str);
            c(str3);
            b(str2);
            b(System.currentTimeMillis());
            JSONObject jSONObject = new JSONObject(str4);
            JSONObject jSONObject2 = jSONObject.getJSONObject(s.d(new byte[]{122}, "2d53ef"));
            b(jSONObject);
            a(h.a().a(str, str3, s.d(new byte[]{15, 86, Ascii.DC2, 80, 92}, "c3d509"), 0));
            a(jSONObject2);
            c(jSONObject2);
        } catch (Exception e) {
            p.b(s.d(new byte[]{124, 100, 117, 86, 35, 16, 4, 11, 70}, "3042ff"), s.d(new byte[]{32, 17, 70, Ascii.ETB, 92, 94, 36, 19, 87, 94, 67, 70, 6, Ascii.SYN, 71, 12, 65, 9}, "cd5c33") + e.toString());
        }
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has(b.C1168b.H)) {
            jSONObject.remove(b.C1168b.H);
        }
    }

    public List<a> a() {
        return this.e;
    }

    public void a(JSONObject jSONObject) {
        StringBuilder sb;
        String uuid;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(b.C1168b.H);
            if (optJSONArray == null || optJSONArray.length() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                String optString = optJSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    if (optString.contains(s.d(new byte[]{82, 65, 94, 26, 7, 80, 79, Ascii.GS, 91, 81, 88, 11, 90, Ascii.US, 84, 91, 11}, "3174f4")) && !optString.contains(s.d(new byte[]{57, Ascii.ETB, 92, 62}, "fd2a90"))) {
                        if (optString.contains(s.d(new byte[]{10}, "5f6237"))) {
                            sb = new StringBuilder();
                            sb.append(optString);
                            sb.append(s.d(new byte[]{16, 58, 74, 95, 109, 5}, "6e9128"));
                            uuid = UUID.randomUUID().toString();
                        } else {
                            sb = new StringBuilder();
                            sb.append(optString);
                            sb.append(s.d(new byte[]{89, 62, 70, 86, 110, 13}, "fa5810"));
                            uuid = UUID.randomUUID().toString();
                        }
                        sb.append(uuid);
                        optString = sb.toString();
                    }
                    a aVar = new a();
                    aVar.c(c());
                    aVar.a(e());
                    aVar.a(h());
                    aVar.d(d());
                    aVar.b(optString);
                    arrayList.add(aVar);
                }
            }
            this.e = arrayList;
        } catch (Throwable th) {
            p.a(d, s.d(new byte[]{Ascii.SYN, 3, 69, 17, 92, 120, 5, 40, 93, 94, 94, Ascii.DC2, 9, 16, Ascii.ETB, 54, 81, 75, 14, Ascii.DC2, 83, 82, 91, 3, 92}, "fb7b99") + th.getMessage());
        }
    }
}
