package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.CPUNovelAd;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class dc implements w {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ cz f3599a;

    public dc(cz czVar) {
        this.f3599a = czVar;
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(JSONObject jSONObject) {
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void b(JSONObject jSONObject) {
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.f3599a.f());
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("entry", Integer.valueOf(this.f3599a.G));
        hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
        hashMap.put("novel_id", this.f3599a.I);
        this.f3599a.a(cz.u, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void b(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.f3599a.f());
        hashMap.put("banner_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.f3599a.g()));
        hashMap.put("entry", Integer.valueOf(this.f3599a.G));
        hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
        hashMap.put("novel_id", this.f3599a.I);
        hashMap.put("novel_info", jSONObject);
        this.f3599a.a(cz.w, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup, JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.f3599a.f());
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.f3599a.g()));
        hashMap.put("entry", Integer.valueOf(this.f3599a.G));
        hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
        hashMap.put("novel_id", this.f3599a.I);
        hashMap.put("novel_info", jSONObject);
        this.f3599a.a(cz.v, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void b(ViewGroup viewGroup) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", viewGroup.getContext());
        hashMap.put("banner_container", viewGroup);
        hashMap.put("entry", Integer.valueOf(this.f3599a.G));
        hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
        hashMap.put("novel_id", this.f3599a.I);
        hashMap.put("isnight", Boolean.valueOf(this.f3599a.x()));
        this.f3599a.a(cz.y, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup, ViewGroup viewGroup2, int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.f3599a.f());
        hashMap.put("banner_container", viewGroup2);
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.f3599a.g()));
        hashMap.put("entry", Integer.valueOf(this.f3599a.G));
        hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
        hashMap.put("novel_id", this.f3599a.I);
        hashMap.put(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, Integer.valueOf(i));
        this.f3599a.a(cz.z, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String i = this.f3599a.i("get_cuid");
        String i2 = this.f3599a.i("get_oaid");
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
        CPUNovelAd.CpuNovelListener cpuNovelListener;
        CPUNovelAd.CpuNovelListener cpuNovelListener2;
        cpuNovelListener = this.f3599a.K;
        if (cpuNovelListener != null) {
            cpuNovelListener2 = this.f3599a.K;
            cpuNovelListener2.onReadTime(j);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(ViewGroup viewGroup, int i) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("novel_activity", this.f3599a.f());
        hashMap.put("interstitial_container", viewGroup);
        hashMap.put("isnight", Boolean.valueOf(this.f3599a.g()));
        hashMap.put("entry", Integer.valueOf(this.f3599a.G));
        hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
        hashMap.put("novel_id", this.f3599a.I);
        hashMap.put("count_down", Integer.valueOf(i));
        this.f3599a.a(cz.A, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.w
    public void a(boolean z) {
        SoftReference softReference;
        SoftReference softReference2;
        softReference = this.f3599a.L;
        if (softReference != null) {
            softReference2 = this.f3599a.L;
            RelativeLayout relativeLayout = (RelativeLayout) softReference2.get();
            if (relativeLayout != null) {
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put("novel_activity", (Activity) this.f3599a.i);
                hashMap.put("interstitial_container", null);
                hashMap.put("banner_container", relativeLayout);
                hashMap.put("entry", Integer.valueOf(this.f3599a.G));
                hashMap.put("channelId", Integer.valueOf(this.f3599a.H));
                hashMap.put("novel_id", this.f3599a.I);
                hashMap.put("isnight", Boolean.valueOf(this.f3599a.x()));
                this.f3599a.a(cz.z, hashMap);
            }
        }
    }
}
