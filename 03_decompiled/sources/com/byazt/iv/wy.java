package com.byazt.iv;

import android.util.SparseArray;
import com.byazt.cy.ix;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 168})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class wy {
    public static final ix.st ix(com.byazt.cy.ix ixVar) {
        return new ix.st(ixVar);
    }

    public static com.byazt.cy.ix st(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            ix.st stVar = new ix.st();
            stVar.st(jSONObject.optString("mAdId", ""));
            stVar.ix(jSONObject.optString("mCreativeId", ""));
            stVar.l(jSONObject.optString("mExt", ""));
            stVar.k(jSONObject.optString("mCodeId", ""));
            stVar.lg(jSONObject.optString("mUserData"));
            stVar.st(jSONObject.optBoolean("mIsAutoPlay", true));
            int optInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            stVar.ix(jSONObject.optInt("mImgAcceptedHeight", 320));
            stVar.st(optInt);
            double optDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double optDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            stVar.ix(Double.valueOf(optDouble).floatValue());
            stVar.st(Double.valueOf(optDouble2).floatValue());
            stVar.ix(jSONObject.optBoolean("mSupportDeepLink", true));
            stVar.l(jSONObject.optInt("mAdCount", 1));
            stVar.eb(jSONObject.optString("mMediaExtra", ""));
            stVar.re(jSONObject.optString("mUserID", ""));
            stVar.k(jSONObject.optInt("mOrientation", 2));
            stVar.mi(jSONObject.optInt("mAdType", 0));
            stVar.eb(jSONObject.optInt("mNativeAdType"));
            stVar.st(uh.t(jSONObject.optString("mExternalABVid", "")));
            stVar.re(jSONObject.optInt("mAdLoadSeq", 0));
            stVar.mi(jSONObject.optString("mPrimeRit", ""));
            stVar.dm(jSONObject.optString("mBidAdm"));
            stVar.dm(jSONObject.optInt("mRewardAmount", 0));
            stVar.m(jSONObject.optString("mRewardName", ""));
            return stVar.st();
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject st(com.byazt.cy.ix ixVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mAdId", ixVar.st());
            jSONObject.put("mCreativeId", ixVar.ix());
            jSONObject.put("mExt", ixVar.l());
            jSONObject.put("mCodeId", str);
            jSONObject.put("mUserData", ixVar.i());
            jSONObject.put("mIsAutoPlay", ixVar.eb());
            jSONObject.put("mImgAcceptedWidth", ixVar.re());
            jSONObject.put("mImgAcceptedHeight", ixVar.mi());
            jSONObject.put("mExpressViewAcceptedWidth", ixVar.dm());
            jSONObject.put("mExpressViewAcceptedHeight", ixVar.lg());
            jSONObject.put("mSupportDeepLink", ixVar.m());
            jSONObject.put("mSupportRenderControl", ixVar.v());
            if (com.byazt.hv.z.k >= 5900) {
                jSONObject.put("mSupportIconStyle", ixVar.dw());
            }
            jSONObject.put("mAdCount", ixVar.sl());
            jSONObject.put("mMediaExtra", ixVar.t());
            jSONObject.put("mUserID", ixVar.ax());
            jSONObject.put("mOrientation", ixVar.ek());
            jSONObject.put("mAdType", ixVar.g());
            jSONObject.put("mNativeAdType", ixVar.e());
            jSONObject.put("mExternalABVid", uh.st(ixVar.iy()));
            jSONObject.put("mAdLoadSeq", ixVar.f());
            jSONObject.put("mPrimeRit", ixVar.q());
            jSONObject.put("mBidAdm", ixVar.jf());
            jSONObject.put("mRewardAmount", ixVar.c());
            jSONObject.put("mRewardName", ixVar.x());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject st(com.byazt.cy.ix ixVar) {
        return st(ixVar, ixVar.k());
    }

    public static com.byazt.cy.ix st(int i, String str, float f, float f2) {
        return st().k(str).mi(i).ix(f2).st(f).st();
    }

    public static com.byazt.cy.ix st(int i) {
        return st().mi(i).st();
    }

    public static com.byazt.cy.ix st(int i, PluginValueSet pluginValueSet) {
        com.byazt.cy.ix ixVar = new com.byazt.cy.ix(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>());
        ix.st stVar = new ix.st(ixVar);
        float dm = ixVar.dm();
        float lg = ixVar.lg();
        if (dm <= 0.0f) {
            dm = tp.k(com.byazt.hv.jf.getContext(), ixVar.re());
            lg = tp.k(com.byazt.hv.jf.getContext(), ixVar.mi());
        }
        if (dm > 0.0f || lg > 0.0f) {
            int k = tp.k(com.byazt.hv.jf.getContext(), tp.eb(com.byazt.hv.jf.getContext()));
            int k2 = tp.k(com.byazt.hv.jf.getContext(), tp.k(com.byazt.hv.jf.getContext()));
            int max = Math.max(k, k2);
            int min = Math.min(k, k2);
            if (dm > lg) {
                if (k2 > 0 && dm > max * 1.3d) {
                    dm = max;
                    lg = min;
                }
            } else if (k > 0 && lg > max * 1.3d) {
                dm = min;
                lg = max;
            }
        }
        stVar.st(dm).ix(lg);
        return new com.byazt.tmb.l(ix(stVar.st()).mi(i).st());
    }

    private static final ix.st st() {
        return new ix.st().l(1).ix(320).st(640).ix(true).re("defaultUser").k(2).st(true);
    }

    public static boolean st(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z);
        }
        return ((Boolean) com.byazt.hv.jf.ix().st(str, (String) Boolean.valueOf(z))).booleanValue();
    }

    public static long st(JSONObject jSONObject, String str, long j) {
        if (jSONObject.has(str)) {
            return jSONObject.optLong(str, j);
        }
        return ((Long) com.byazt.hv.jf.ix().st(str, (String) Long.valueOf(j))).longValue();
    }

    public static int st(JSONObject jSONObject, String str, int i) {
        if (jSONObject.has(str)) {
            return jSONObject.optInt(str, i);
        }
        return ((Integer) com.byazt.hv.jf.ix().st(str, (String) Integer.valueOf(i))).intValue();
    }
}
