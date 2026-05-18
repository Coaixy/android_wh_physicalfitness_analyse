package com.byazt.tmb;

import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.ai;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, ai.x})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ez {
    public com.byazt.o.k ix;
    public com.byazt.o.st l;
    public com.byazt.o.k st;

    public ez() {
    }

    public static com.byazt.o.k ax(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return null;
        }
        com.byazt.o.k kVar = new com.byazt.o.k();
        com.byazt.o.k kVar2 = q.st;
        if (kVar2 != null) {
            kVar.setCover_height(kVar2.getCover_height());
            kVar.setCover_width(q.st.getCover_width());
            kVar.setResolution(q.st.getResolution());
            kVar.setSize(q.st.getSize());
            kVar.setVideo_duration(q.st.getVideo_duration());
            kVar.setCover_url(q.st.getCover_url());
            kVar.setVideo_url(q.st.getVideo_url());
            kVar.setEndcard(q.st.getEndcard());
            kVar.setFileHash(q.st.getFileHash());
            kVar.setFallbackEndCardJudge(q.st.getFallbackEndCardJudge());
            kVar.setVideoPreloadSize(q.st.getVideoPreloadSize());
            kVar.setRewardVideoCachedType(q.st.getRewardVideoCachedType());
            kVar.setExecuteCachedType(q.st.getExecuteCachedType());
            kVar.setPlay_speed_ratio(q.st.getPlay_speed_ratio());
            kVar.setStart(q.st.getStart());
        }
        if (com.byazt.sqp.st.st(zwVar)) {
            kVar.setCover_url(yq.dm(zwVar));
            kVar.setVideo_url(yq.mi(zwVar));
            kVar.setFileHash(com.byazt.k.ix.st(yq.mi(zwVar)));
            kVar.setSize(-1L);
            kVar.setVideo_duration(yq.ix(zwVar));
            kVar.setVideoPreloadSize(0);
            kVar.setRewardVideoCachedType(1);
        }
        if (com.byazt.nf.v.st(zwVar)) {
            kVar.setVideo_url(q.l.eb());
            kVar.setRewardVideoCachedType(0);
            kVar.setVideoPreloadSize(0);
            kVar.setFileHash(q.l.ix());
            kVar.setSize(q.l.l());
            kVar.setStart(q.l.k());
            kVar.setVideo_duration(q.l.re() * (q.l.mi() + 1));
        }
        return kVar;
    }

    public static String dm(zw zwVar) {
        ez q = q(zwVar);
        return q == null ? "" : com.byazt.sqp.st.st(zwVar) ? com.byazt.k.ix.st(yq.mi(zwVar)) : com.byazt.nf.v.st(zwVar) ? iy(zwVar).ix() : q.st.getFileHash();
    }

    public static com.byazt.o.k e(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return null;
        }
        return q.ix;
    }

    public static int[] eb(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        if (zwVar.lx() == 166 && yq.st(zwVar)) {
            return new int[]{yq.sl(zwVar), yq.t(zwVar)};
        }
        com.byazt.o.k e = e(zwVar);
        if (re(zwVar) && e != null) {
            return e.getWidthAndHeight();
        }
        com.byazt.o.k ek = ek(zwVar);
        if (ek != null) {
            return ek.getWidthAndHeight();
        }
        return null;
    }

    public static com.byazt.o.k ek(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return null;
        }
        com.byazt.o.k kVar = q.st;
        if (kVar != null) {
            return kVar;
        }
        if (com.byazt.nf.v.st(zwVar) && a.ix(zwVar) == 3) {
            return kVar;
        }
        if (!com.byazt.nf.v.st(zwVar)) {
            return q.st;
        }
        com.byazt.o.k kVar2 = new com.byazt.o.k();
        if (com.byazt.nf.v.st(zwVar)) {
            kVar2.setVideo_url(q.l.eb());
            kVar2.setRewardVideoCachedType(0);
            kVar2.setVideoPreloadSize(0);
            kVar2.setFileHash(q.l.ix());
            kVar2.setSize(q.l.l());
            kVar2.setVideo_duration(q.l.re() * (q.l.mi() + 1));
        }
        q.st = kVar2;
        return kVar2;
    }

    public static com.byazt.o.re f(zw zwVar) {
        ez xb;
        com.byazt.o.re st = st(4, zwVar);
        st.setAudio(true);
        if (zwVar != null && (xb = zwVar.xb()) != null) {
            com.byazt.us.mi currentVideoInfo = st.getCurrentVideoInfo();
            com.byazt.o.st stVar = xb.l;
            if (stVar != null && currentVideoInfo != null) {
                currentVideoInfo.setVideo_url(stVar.eb());
                currentVideoInfo.setRewardVideoCachedType(0);
                currentVideoInfo.setVideoPreloadSize(0);
                currentVideoInfo.setFileHash(xb.l.ix());
                currentVideoInfo.setSize(xb.l.l());
                currentVideoInfo.setStart(xb.l.k());
                currentVideoInfo.setVideo_duration(xb.l.re() * (xb.l.mi() + 1));
            }
        }
        return st;
    }

    public static String ix(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return "";
        }
        if (com.byazt.sqp.st.st(zwVar)) {
            return yq.dm(zwVar);
        }
        com.byazt.o.k kVar = q.st;
        return kVar == null ? "" : kVar.getCover_url();
    }

    public static com.byazt.o.st iy(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return null;
        }
        return q.l;
    }

    public static int k(zw zwVar) {
        com.byazt.o.k kVar;
        ez q = q(zwVar);
        if (q == null || (kVar = q.st) == null) {
            return 0;
        }
        return kVar.getCover_width();
    }

    public static int l(zw zwVar) {
        com.byazt.o.k kVar;
        ez q = q(zwVar);
        if (q == null || (kVar = q.st) == null) {
            return 0;
        }
        return kVar.getCover_height();
    }

    public static String lg(zw zwVar) {
        com.byazt.o.k kVar;
        ez q = q(zwVar);
        return (q == null || (kVar = q.st) == null) ? "" : kVar.getEndcard();
    }

    public static int m(zw zwVar) {
        if (q(zwVar) == null) {
            return 413;
        }
        if (TextUtils.isEmpty(st(zwVar))) {
            return 414;
        }
        return TextUtils.isEmpty(ix(zwVar)) ? 415 : 200;
    }

    public static double mi(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return 0.0d;
        }
        if (com.byazt.sqp.st.st(zwVar)) {
            int ix = yq.ix(zwVar);
            com.byazt.cy.ix tf = zwVar.tf();
            if (tf != null && tf.g() == 9) {
                ix *= 2;
            }
            return ix;
        }
        if (com.byazt.nf.v.st(zwVar)) {
            return ((int) iy(zwVar).re()) * (iy(zwVar).mi() + 1);
        }
        com.byazt.o.k kVar = q.st;
        if (kVar == null) {
            return 0.0d;
        }
        return kVar.getVideo_duration();
    }

    private static ez q(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.xb();
    }

    public static boolean re(zw zwVar) {
        return zwVar != null && zwVar.xe() == 1 && com.byazt.hv.z.eb() && zwVar.gv() == 1 && e(zwVar) != null;
    }

    public static boolean sl(zw zwVar) {
        ez q = q(zwVar);
        return (q == null || q.l == null) ? false : true;
    }

    public static boolean t(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return false;
        }
        return q.st.isExecCallbackWhenFail();
    }

    public static boolean v(zw zwVar) {
        com.byazt.o.k kVar;
        ez q = q(zwVar);
        return (q == null || (kVar = q.st) == null || kVar.getFallbackEndCardJudge() != 1) ? false : true;
    }

    public void st(JSONObject jSONObject) {
        try {
            com.byazt.o.k kVar = this.st;
            if (kVar != null) {
                jSONObject.put("video", kVar.toJsonObj());
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            com.byazt.o.k kVar2 = this.ix;
            if (kVar2 != null) {
                jSONObject.put("h265_video", kVar2.toJsonObj());
            }
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        try {
            com.byazt.o.st stVar = this.l;
            if (stVar != null) {
                jSONObject.put("audio", stVar.st());
            }
        } catch (JSONException e3) {
            com.byazt.hd.ax.st(e3);
        }
    }

    public ez(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        ez ezVar;
        JSONObject optJSONObject = jSONObject.optJSONObject("video");
        if (optJSONObject != null) {
            com.byazt.o.k kVar = new com.byazt.o.k();
            kVar.setCover_height(optJSONObject.optInt("cover_height"));
            kVar.setCover_width(optJSONObject.optInt("cover_width"));
            kVar.setResolution(optJSONObject.optString("resolution"));
            str2 = "resolution";
            str3 = "cover_width";
            kVar.setSize(optJSONObject.optLong(OapsKey.KEY_SIZE));
            kVar.setVideo_duration(optJSONObject.optDouble("video_duration"));
            kVar.setCover_url(optJSONObject.optString("cover_url"));
            kVar.setVideo_url(optJSONObject.optString("video_url"));
            kVar.setEndcard(optJSONObject.optString("endcard"));
            kVar.setFileHash(optJSONObject.optString("file_hash"));
            str = "file_hash";
            kVar.setPlay_speed_ratio((float) optJSONObject.optDouble("play_speed_ratio", -1.0d));
            kVar.setFallbackEndCardJudge(optJSONObject.optInt("fallback_endcard_judge", 0));
            kVar.setVideoPreloadSize(optJSONObject.optInt("video_preload_size", 307200));
            kVar.setRewardVideoCachedType(optJSONObject.optInt("reward_video_cached_type", 0));
            kVar.setExecuteCachedType(optJSONObject.optInt("execute_cached_type", 0));
            kVar.setStart(optJSONObject.optDouble("start", -1.0d));
            ezVar = this;
            str4 = OapsKey.KEY_SIZE;
            ezVar.st = kVar;
        } else {
            str = "file_hash";
            str2 = "resolution";
            str3 = "cover_width";
            str4 = OapsKey.KEY_SIZE;
            ezVar = this;
        }
        String str5 = str;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("h265_video");
        if (optJSONObject2 != null) {
            com.byazt.o.k kVar2 = new com.byazt.o.k();
            kVar2.setCover_height(optJSONObject2.optInt("cover_height"));
            kVar2.setCover_width(optJSONObject2.optInt(str3));
            kVar2.setResolution(optJSONObject2.optString(str2));
            kVar2.setSize(optJSONObject2.optLong(str4));
            kVar2.setVideo_duration(optJSONObject2.optDouble("video_duration"));
            kVar2.setCover_url(optJSONObject2.optString("cover_url"));
            kVar2.setVideo_url(optJSONObject2.optString("video_url"));
            kVar2.setEndcard(optJSONObject2.optString("endcard"));
            kVar2.setFileHash(optJSONObject2.optString(str5));
            kVar2.setPlay_speed_ratio((float) optJSONObject2.optDouble("play_speed_ratio", -1.0d));
            kVar2.setFallbackEndCardJudge(optJSONObject2.optInt("fallback_endcard_judge", 0));
            kVar2.setVideoPreloadSize(optJSONObject2.optInt("video_preload_size", 307200));
            kVar2.setRewardVideoCachedType(optJSONObject2.optInt("reward_video_cached_type", 0));
            kVar2.setExecuteCachedType(optJSONObject2.optInt("execute_cached_type", 0));
            kVar2.setStart(optJSONObject2.optDouble("start", -1.0d));
            ezVar.ix = kVar2;
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("audio");
        if (optJSONObject3 != null) {
            com.byazt.o.st stVar = new com.byazt.o.st();
            stVar.ix(optJSONObject3.optString("audio_url"));
            stVar.st(optJSONObject3.optInt("reward_audio_cached_type", Integer.MIN_VALUE));
            stVar.ix(optJSONObject3.optLong("audio_preload_size", -2147483648L));
            stVar.st(optJSONObject3.optLong(str4, -2147483648L));
            stVar.st(optJSONObject3.optString(str5));
            stVar.ix(optJSONObject3.optDouble("audio_duration", -2.147483648E9d));
            stVar.st(optJSONObject3.optDouble("start", -1.0d));
            stVar.ix(optJSONObject3.optInt("repeat_count", 0));
            ezVar.l = stVar;
        }
    }

    public void st(com.byazt.o.k kVar) {
        this.st = kVar;
    }

    public static String st(zw zwVar) {
        ez q = q(zwVar);
        if (q == null) {
            return "";
        }
        if (com.byazt.sqp.st.st(zwVar)) {
            return yq.mi(zwVar);
        }
        if (com.byazt.nf.v.st(zwVar)) {
            return iy(zwVar).eb();
        }
        com.byazt.o.k kVar = q.st;
        if (kVar == null) {
            return "";
        }
        return kVar.getVideo_url();
    }

    public static com.byazt.o.re st(int i, zw zwVar) {
        String rewardFullCacheDir;
        if (zwVar.xe() == 1 && !com.byazt.hv.z.eb()) {
            zwVar.nh(0);
        }
        if (com.byazt.nf.v.st(zwVar)) {
            zwVar.nh(0);
        }
        if (i == 1) {
            rewardFullCacheDir = com.byazt.nf.m.st(zwVar.xe()).getRewardFullCacheDir();
        } else if (i == 2) {
            rewardFullCacheDir = com.byazt.nf.m.st(zwVar.xe()).getBrandCacheDir();
        } else if (i == 3) {
            rewardFullCacheDir = com.byazt.nf.m.st(zwVar.xe()).getSplashCacheDir();
        } else if (i != 4) {
            rewardFullCacheDir = "";
        } else {
            rewardFullCacheDir = com.byazt.nf.m.st(zwVar.xe()).getOtherCacheDir();
        }
        com.byazt.o.re reVar = new com.byazt.o.re(rewardFullCacheDir, ax(zwVar), e(zwVar), zwVar.xe(), zwVar.gv());
        reVar.setVideoSkipResult(zwVar.dp());
        return reVar;
    }
}
