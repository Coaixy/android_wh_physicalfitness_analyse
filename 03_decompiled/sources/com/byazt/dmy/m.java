package com.byazt.dmy;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m implements lg {
    private boolean ix(int i) {
        return com.byazt.ytr.st.st(i).st("pause_optimise_mistake_click_interval_switch", 0) == 1;
    }

    @Override // com.byazt.dmy.lg
    public boolean st(com.byazt.js.ix ixVar, int i, dm dmVar) {
        if (ixVar == null || !ix(ixVar.q())) {
            return false;
        }
        if (System.currentTimeMillis() - ixVar.b() > st(ixVar.q())) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "mistake_click");
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().st("pause_optimise", jSONObject, ixVar);
        return true;
    }

    private long st(int i) {
        return com.byazt.ytr.st.st(i).st("pause_optimise_mistake_click_interval", 300);
    }
}
