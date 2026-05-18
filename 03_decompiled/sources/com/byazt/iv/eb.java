package com.byazt.iv;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb {
    public static JSONObject ix = null;
    public static boolean l = false;
    public static long st;

    public static long ix() {
        if (!l) {
            st();
            l = true;
        }
        if (ix == null) {
            String str = vr.st(com.byazt.kl.v.k()).get("pglam", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    ix = jSONObject;
                    st(jSONObject);
                } catch (JSONException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        }
        return st;
    }

    public static void st() {
        if (!com.byazt.hv.dm.iy().sl()) {
            st |= 1;
        }
        if (!com.byazt.hv.dm.iy().eb()) {
            st |= 2;
        }
        if (com.byazt.hv.dm.iy().f().ix()) {
            return;
        }
        st |= 4;
    }

    public static void st(JSONObject jSONObject) {
        ix = jSONObject;
        if (jSONObject.optBoolean("pglam_getwvid_enable", true)) {
            return;
        }
        st |= 8;
    }
}
