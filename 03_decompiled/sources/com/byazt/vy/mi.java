package com.byazt.vy;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.ut;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadEventModel;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 778, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static final String TAG = "pl_LibEventLogger";

    @com.byazt.od.st(st = {0, 1, 778, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st extends com.byazt.id.lg {
        public Function<SparseArray<Object>, Object> mBridge;
        public boolean mCheckTag;
        public com.byazt.uo.ix mEventExtra;
        public TTDownloadEventModel mEventModel;
        public zw mMeta;

        private st(TTDownloadEventModel tTDownloadEventModel, boolean z) {
            super("LogTask");
            JSONObject extJson;
            JSONObject materialMeta;
            zw zwVar;
            this.mEventModel = tTDownloadEventModel;
            this.mCheckTag = z;
            this.mBridge = com.byazt.hv.dm.iy().j();
            TTDownloadEventModel tTDownloadEventModel2 = this.mEventModel;
            if (tTDownloadEventModel2 == null || tTDownloadEventModel2.getExtJson() == null || (extJson = this.mEventModel.getExtJson()) == null) {
                return;
            }
            String optString = extJson.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            try {
                JSONObject optJSONObject = new JSONObject(optString).optJSONObject(v.EXTRA_DOWN_INFO_KEY);
                com.byazt.uo.ix st = com.byazt.uo.ix.st(optJSONObject);
                this.mEventExtra = st;
                if (st == null) {
                    return;
                }
                st.st(tTDownloadEventModel.getTag());
                this.mEventExtra.ix(this.mEventModel.getLabel());
                this.mMeta = this.mEventExtra.st;
                if (z.k < 4400 || (materialMeta = tTDownloadEventModel.getMaterialMeta()) == null || (zwVar = this.mMeta) == null || equalExt(materialMeta, zwVar.iz())) {
                    return;
                }
                this.mMeta.p(materialMeta.toString());
                this.mMeta.i(String.valueOf(materialMeta.optLong("creative_id")));
                JSONObject cb = this.mMeta.cb();
                optJSONObject.put("material_meta", cb);
                com.byazt.uo.ix st2 = com.byazt.uo.ix.st(optJSONObject);
                if (st2 == null) {
                    return;
                }
                this.mEventExtra = st2;
                st2.ix(tTDownloadEventModel.getLabel());
                this.mEventModel = TTDownloadEventModel.builder().setTag(tTDownloadEventModel.getTag()).setLabel(tTDownloadEventModel.getLabel()).setMaterialMeta(cb).setExtJson(extJson);
                this.mMeta = this.mEventExtra.st;
            } catch (Exception unused) {
            }
        }

        public static st build(TTDownloadEventModel tTDownloadEventModel, boolean z) {
            return new st(tTDownloadEventModel, z);
        }

        private boolean checkTag(String str) {
            return this.mCheckTag || mi.checkTag(str);
        }

        private boolean equalExt(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject != null && jSONObject2 != null) {
                long optLong = jSONObject.optLong("ad_id");
                long optLong2 = jSONObject2.optLong("ad_id");
                String optString = jSONObject.optString("req_id");
                String optString2 = jSONObject2.optString("req_id");
                long optLong3 = jSONObject.optLong("creative_id");
                long optLong4 = jSONObject2.optLong("creative_id");
                String optString3 = jSONObject.optString("origin_req_id");
                String optString4 = jSONObject2.optString("origin_req_id");
                if (optLong != 0 && optLong == optLong2 && optLong3 != 0 && optLong3 == optLong4) {
                    return (TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4)) ? TextUtils.equals(optString, optString2) : TextUtils.equals(optString3, optString4);
                }
            }
            return false;
        }

        private Context getContext() {
            return jf.getContext();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TTDownloadEventModel tTDownloadEventModel = this.mEventModel;
                if (tTDownloadEventModel == null) {
                    return;
                }
                String tag = tTDownloadEventModel.getTag();
                ax.st(mi.TAG, "label: " + this.mEventModel.getLabel() + " tag: " + tag);
                com.byazt.uo.ix ixVar = this.mEventExtra;
                if (ixVar != null && !TextUtils.isEmpty(ixVar.ix)) {
                    tag = this.mEventExtra.ix;
                }
                if (this.mBridge != null) {
                    Object apply = this.mBridge.apply(com.byazt.kz.k.st().st(2).st(Boolean.class).st(0, new ut().st("tagIntercept", tag).st("label", this.mEventModel.getLabel()).st("meta", this.mMeta.cb().toString())).ix());
                    if (apply != null && ((Boolean) apply).booleanValue()) {
                        return;
                    }
                }
                if (this.mEventExtra != null && this.mMeta != null && !TextUtils.isEmpty(this.mEventModel.getTag()) && !TextUtils.isEmpty(this.mEventModel.getLabel())) {
                    JSONObject libAdExtraData = mi.getLibAdExtraData(this.mEventModel.getExtJson());
                    String str = this.mEventExtra.ix;
                    if (!checkTag(this.mEventModel.getTag()) || "click".equals(this.mEventModel.getLabel())) {
                        return;
                    }
                    libAdExtraData.remove(v.EXTRA_DOWN_INFO_KEY);
                    libAdExtraData.putOpt("obm_convert", g.k(this.mMeta));
                    com.byazt.zc.k.ix(this.mMeta, str, this.mEventModel.getLabel(), libAdExtraData);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkTag(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "embeded_ad".equals(str) || "draw_ad".equals(str) || "draw_ad_landingpage".equals(str) || "banner_ad".equals(str) || "banner_call".equals(str) || "banner_ad_landingpage".equals(str) || "feed_call".equals(str) || "embeded_ad_landingpage".equals(str) || "interaction".equals(str) || "interaction_call".equals(str) || "interaction_landingpage".equals(str) || "slide_banner_ad".equals(str) || "splash_ad".equals(str) || "fullscreen_interstitial_ad".equals(str) || "splash_ad_landingpage".equals(str) || "rewarded_video".equals(str) || "rewarded_video_landingpage".equals(str) || "openad_sdk_download_complete_tag".equals(str) || "fullscreen_interstitial_ad_landingpage".equals(str) || "stream".equals(str);
    }

    public static JSONObject getLibAdExtraData(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        try {
            return new JSONObject(optString);
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    public static boolean isOpenSdkEvent(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(v.EXTRA_DOWN_INFO_KEY);
    }
}
