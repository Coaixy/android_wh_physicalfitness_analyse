package com.byazt.ps;

import android.app.Activity;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends st {
    public sl(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 1;
    }

    @Override // com.byazt.ps.ix
    public String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "距离领取奖励还剩");
            jSONObject.put("number", this.st);
            jSONObject.put("number_unit", "秒");
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
