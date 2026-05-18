package com.byazt.cr;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class gi extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.tmb.zw ix;
    public Context st;

    public gi(Context context, com.byazt.tmb.zw zwVar) {
        this.st = context;
        this.ix = zwVar;
    }

    public static void st(com.byazt.se.iy iyVar, Context context, com.byazt.tmb.zw zwVar) {
        iyVar.st("openNewCommonWebPage", (com.byazt.se.eb<?, ?>) new gi(context, zwVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        try {
            String optString = jSONObject.optString("web_url");
            String optString2 = jSONObject.optString("web_title");
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            if (TextUtils.isEmpty(optString2)) {
                optString2 = "";
            }
            TTDelegateActivity.k(this.st, optString, optString2);
            return null;
        } catch (Throwable th) {
            com.byazt.hd.ax.k("OpenNewWebPageMethod", "method:" + th.getMessage());
            return null;
        }
    }
}
