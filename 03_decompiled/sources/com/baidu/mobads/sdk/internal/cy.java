package com.baidu.mobads.sdk.internal;

import android.view.ViewGroup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class cy implements w {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f3594a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ cu d;

    public cy(cu cuVar, int i, int i2, String str) {
        this.d = cuVar;
        this.f3594a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(JSONObject jSONObject) {
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void b(JSONObject jSONObject) {
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(boolean z) {
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void b(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.d.e());
        hashMap.put("banner_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.d.f()));
        hashMap.put("entry", Integer.valueOf(this.f3594a));
        hashMap.put("channelId", Integer.valueOf(this.b));
        hashMap.put("novel_id", this.c);
        hashMap.put("novel_info", jSONObject);
        this.d.a(cz.w, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.d.e());
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("entry", Integer.valueOf(this.f3594a));
        hashMap.put("channelId", Integer.valueOf(this.b));
        hashMap.put("novel_id", this.c);
        this.d.a(cz.u, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.d.e());
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.d.f()));
        hashMap.put("entry", Integer.valueOf(this.f3594a));
        hashMap.put("channelId", Integer.valueOf(this.b));
        hashMap.put("novel_id", this.c);
        hashMap.put("novel_info", jSONObject);
        this.d.a(cz.v, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void b(ViewGroup viewGroup) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", viewGroup.getContext());
        hashMap.put("banner_container", viewGroup);
        hashMap.put("entry", Integer.valueOf(this.f3594a));
        hashMap.put("channelId", Integer.valueOf(this.b));
        hashMap.put("novel_id", this.c);
        this.d.a(cz.y, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup, ViewGroup viewGroup2, int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.d.e());
        hashMap.put("banner_container", viewGroup2);
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.d.f()));
        hashMap.put("entry", Integer.valueOf(this.f3594a));
        hashMap.put("channelId", Integer.valueOf(this.b));
        hashMap.put("novel_id", this.c);
        hashMap.put(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, Integer.valueOf(i));
        this.d.a(cz.z, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String i = this.d.i("get_cuid");
        String i2 = this.d.i("get_oaid");
        try {
            jSONObject.put("cuid", i);
            jSONObject.put("imei", "");
            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(long j) {
        this.d.k.a("单次阅读器打开时长 = " + j);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup, int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.d.e());
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.d.f()));
        hashMap.put("entry", Integer.valueOf(this.f3594a));
        hashMap.put("channelId", Integer.valueOf(this.b));
        hashMap.put("novel_id", this.c);
        hashMap.put("count_down", Integer.valueOf(i));
        this.d.a(cz.A, hashMap);
    }
}
