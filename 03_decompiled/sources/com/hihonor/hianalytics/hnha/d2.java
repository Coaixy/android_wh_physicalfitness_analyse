package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import com.amap.api.col.p0003nsl.nt;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d2 implements b2 {

    /* renamed from: a, reason: collision with root package name */
    private LinkedList<h2> f5074a = new LinkedList<>();

    private void c(String str) {
        String[] split = str.split(",");
        String replace = split[0].replace("^", ",");
        String replace2 = split[1].replace("^", ",");
        Long a2 = f2.a(split[2]);
        if (TextUtils.isEmpty(replace) || a2.longValue() == -1) {
            return;
        }
        this.f5074a.add(new h2(replace, replace2, a2.longValue()));
    }

    @Override // com.hihonor.hianalytics.hnha.b2
    public void a(String str) {
        j2.c("V1EventsAdapter", "onReport: will report " + this.f5074a.size() + " events.");
        LinkedList linkedList = new LinkedList();
        Iterator<h2> it = this.f5074a.iterator();
        while (it.hasNext()) {
            n0 a2 = a2.a(it.next(), str);
            if (a2 != null) {
                linkedList.add(a2);
            }
        }
        p2.c().b(linkedList);
        a2.b(str);
        this.f5074a.clear();
    }

    @Override // com.hihonor.hianalytics.hnha.b2
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str3 : str.split(";")) {
            if (b(str3)) {
                c(str3);
            }
        }
    }

    private boolean b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(",").length == 3;
        }
        j2.c("HianalyticsSDK", "event data is empty");
        return false;
    }

    @Override // com.hihonor.hianalytics.hnha.b2
    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.isNull("termination") ? new JSONArray() : jSONObject.getJSONArray("termination");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.has(nt.h)) {
                    a(optJSONObject.optJSONArray(nt.h));
                }
            }
        } catch (JSONException unused) {
            j2.b("V1EventsAdapter", "Exception occurred in parsing file data.");
        }
    }

    private void a(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            if (string != null && b(string)) {
                c(string);
            }
        }
    }
}
