package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d1 implements NativeAdData {

    /* renamed from: a, reason: collision with root package name */
    public MimoAdInfo f6673a;

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAdMark() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.h;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public int getAdStyle() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.s;
        }
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public int getAdType() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.t;
        }
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAppDeveloper() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.k;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAppIntroduction() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.n;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAppName() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.i;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAppPermission() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.l;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAppPrivacy() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.m;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAppVersion() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.e();
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public int getAssetHeight() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.H;
        }
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getAssetOrientation() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        return mimoAdInfo != null ? mimoAdInfo.I : ijiami_1011.s.s.s.d(new byte[]{78, 81, 19, Ascii.SYN, 81, 1, 0, 9}, "84ab8b");
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public int getAssetWidth() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.G;
        }
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getButtonText() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.g();
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getDesc() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.l();
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public long getDuration() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.m0;
        }
        return 0L;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getIconUrl() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.A;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public long getId() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.d;
        }
        return 0L;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public List<String> getImageList() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.h();
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public int getMaterialType() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.E;
        }
        return 0;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public Map<String, Object> getMediaExtraInfo() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        return mimoAdInfo != null ? mimoAdInfo.j0 : new HashMap();
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getPackageName() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.C;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getTitle() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.e;
        }
        return null;
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAdData
    public String getVideoUrl() {
        MimoAdInfo mimoAdInfo = this.f6673a;
        if (mimoAdInfo != null) {
            return mimoAdInfo.B;
        }
        return null;
    }
}
