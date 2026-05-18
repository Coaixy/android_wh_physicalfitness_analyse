package com.byazt.esl;

import android.text.TextUtils;
import com.byazt.np.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.components.offline.api.explore.model.ExploreConstants;

@com.byazt.od.st(st = {0, 1, 291, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st {
    public static int ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.startsWith(MediationConstant.ADN_GDT)) {
            return 3;
        }
        if (str.startsWith(MediationConstant.ADN_ADMOB)) {
            return 2;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_PANGLE)) {
            return 1;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_MINTEGRAL)) {
            return 4;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_UNITY)) {
            return 5;
        }
        if (str.equalsIgnoreCase("baidu")) {
            return 6;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_KS)) {
            return 7;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_SIGMOB)) {
            return 8;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_KLEVIN)) {
            return 9;
        }
        return str.equalsIgnoreCase("xiaomi") ? 10 : -1;
    }

    public static String st(String str) {
        return TextUtils.isEmpty(str) ? str : str.equalsIgnoreCase(MediationConstant.ADN_GDT) ? MediationConstant.ADN_GDT : str.equalsIgnoreCase(MediationConstant.ADN_ADMOB) ? MediationConstant.ADN_ADMOB : str.equalsIgnoreCase(MediationConstant.ADN_PANGLE) ? MediationConstant.ADN_PANGLE : str.equalsIgnoreCase(MediationConstant.ADN_MINTEGRAL) ? MediationConstant.ADN_MINTEGRAL : str.equalsIgnoreCase(MediationConstant.ADN_UNITY) ? MediationConstant.ADN_UNITY : str.equalsIgnoreCase("baidu") ? "baidu" : str.equalsIgnoreCase(MediationConstant.ADN_KS) ? MediationConstant.ADN_KS : str.equalsIgnoreCase(MediationConstant.ADN_SIGMOB) ? MediationConstant.ADN_SIGMOB : str.equalsIgnoreCase(MediationConstant.ADN_KLEVIN) ? MediationConstant.ADN_KLEVIN : str.equalsIgnoreCase("xiaomi") ? "xiaomi" : str;
    }

    public static String ix(int i) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return ExploreConstants.SCENE_INTERSTITIAL;
            case 3:
            case 4:
                return ExploreConstants.SCENE_SPLASH;
            case 5:
                return "Native";
            case 6:
            default:
                return "UnKnow";
            case 7:
                return "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "Draw";
            case 10:
                return "InterstitialFull";
        }
    }

    public static String st(int i) {
        if (i == 3) {
            return MediationConstant.ADN_GDT;
        }
        if (i == 2) {
            return MediationConstant.ADN_ADMOB;
        }
        if (i == 1) {
            return MediationConstant.ADN_PANGLE;
        }
        if (i == 4) {
            return MediationConstant.ADN_MINTEGRAL;
        }
        if (i == 5) {
            return MediationConstant.ADN_UNITY;
        }
        if (i == 6) {
            return "baidu";
        }
        if (i == 7) {
            return MediationConstant.ADN_KS;
        }
        if (i == 8) {
            return MediationConstant.ADN_SIGMOB;
        }
        if (i == 9) {
            return MediationConstant.ADN_KLEVIN;
        }
        if (i == 10) {
            return "xiaomi";
        }
        if (i == -1) {
            return "custom";
        }
        return "";
    }

    public static String st(int i, int i2) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return ExploreConstants.SCENE_INTERSTITIAL;
            case 3:
            case 4:
                return ExploreConstants.SCENE_SPLASH;
            case 5:
                if (i2 == 4) {
                    return "Native";
                }
                if (i2 == 5) {
                    return "Draw";
                }
                if (i2 == 3) {
                    return "Banner";
                }
                return "Native";
            case 6:
            default:
                return null;
            case 7:
                if (i2 == 6) {
                    return "RewardVideo";
                }
                return i2 == 7 ? "FullVideo" : i2 == 8 ? ExploreConstants.SCENE_INTERSTITIAL : "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "Draw";
            case 10:
                if (i2 == 1) {
                    return ExploreConstants.SCENE_INTERSTITIAL;
                }
                if (i2 == 2) {
                    return "FullVideo";
                }
                return null;
        }
    }

    public static String st(int i, int i2, m mVar) {
        switch (i) {
            case 1:
                return "Banner";
            case 2:
                return ExploreConstants.SCENE_INTERSTITIAL;
            case 3:
            case 4:
                return ExploreConstants.SCENE_SPLASH;
            case 5:
                if (i2 != 4) {
                    if (i2 == 5) {
                        return "NativeDraw";
                    }
                    if (i2 == 3) {
                        return "Banner";
                    }
                    return "Native-自渲染";
                }
                if (mVar == null) {
                    return "Native-自渲染";
                }
                int m = mVar.m();
                if (TextUtils.equals(mVar.iy(), "baidu") && (m == 1 || m == 2)) {
                    return "Native-自渲染";
                }
                if (m != 1 && m != 3) {
                    return "Native-自渲染";
                }
                return "Native-模板渲染";
            case 6:
            default:
                return null;
            case 7:
                if (i2 == 6) {
                    return "Reward_RewardVideo";
                }
                if (i2 == 7) {
                    return "Reward_FullVideo";
                }
                if (i2 != 8) {
                    return "Reward_RewardVideo";
                }
                return "Reward_Interstitial";
            case 8:
                return "FullVideo";
            case 9:
                return "NativeDraw";
            case 10:
                if (i2 == 1) {
                    return "InterstitialFull—Interstitial";
                }
                if (i2 == 2) {
                    return "InterstitialFull—FullVideo";
                }
                return null;
        }
    }
}
