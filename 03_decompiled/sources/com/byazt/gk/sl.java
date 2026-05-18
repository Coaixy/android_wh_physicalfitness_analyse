package com.byazt.gk;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.bm;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl extends l {
    public final Context eb;
    public final dm re;

    public sl(Context context, dm dmVar) {
        super(true, false);
        this.eb = context;
        this.re = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        String st = com.byazt.un.st.t() != null ? com.byazt.un.st.t().mp().st() : "";
        if (TextUtils.isEmpty(st)) {
            return true;
        }
        jSONObject.put(bm.A, st);
        return true;
    }
}
