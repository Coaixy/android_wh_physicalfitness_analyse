package com.byazt.mjm;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class v {
    public String ix;
    public String k;
    public String l;
    public int st;

    public String eb() {
        switch (this.st) {
            case 1:
                return MediationConstant.ADN_PANGLE;
            case 2:
                return MediationConstant.ADN_ADMOB;
            case 3:
                return MediationConstant.ADN_GDT;
            case 4:
                return MediationConstant.ADN_MINTEGRAL;
            case 5:
                return MediationConstant.ADN_UNITY;
            case 6:
                return "baidu";
            case 7:
                return MediationConstant.ADN_KS;
            case 8:
                return MediationConstant.ADN_SIGMOB;
            case 9:
                return MediationConstant.ADN_KLEVIN;
            case 10:
                return "xiaomi";
            default:
                return "";
        }
    }

    @Nullable
    public String ix() {
        return this.ix;
    }

    @Nullable
    public String k() {
        return this.k;
    }

    @Nullable
    public String l() {
        return this.l;
    }

    public int st() {
        return this.st;
    }
}
