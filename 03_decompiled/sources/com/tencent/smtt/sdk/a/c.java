package com.tencent.smtt.sdk.a;

import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private String f10182a;
    private String b;
    private Integer c;
    private String d;
    private String e;
    private Integer f;
    private Integer g;
    private List<Integer> h;

    public String a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f10182a)) {
                jSONObject2.put("PP", this.f10182a);
            }
            if (!TextUtils.isEmpty(this.b)) {
                jSONObject2.put("PPVN", this.b);
            }
            Integer num = this.c;
            if (num != null) {
                jSONObject2.put("ADRV", num);
            }
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject2.put("MODEL", this.d);
            }
            if (!TextUtils.isEmpty(this.e)) {
                jSONObject2.put("NAME", this.e);
            }
            Integer num2 = this.f;
            if (num2 != null) {
                jSONObject2.put("SDKVC", num2);
            }
            Integer num3 = this.g;
            if (num3 != null) {
                jSONObject2.put("COMPVC", num3);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.h.size(); i++) {
                    jSONArray.put(this.h.get(i));
                }
                jSONObject.put(OapsKey.KEY_IDS, jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public void b(Integer num) {
        this.f = num;
    }

    public void c(Integer num) {
        this.g = num;
    }

    public void d(String str) {
        this.e = str;
    }

    public void a(Integer num) {
        this.c = num;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.f10182a = str;
    }

    public void a(List<Integer> list) {
        this.h = list;
    }
}
