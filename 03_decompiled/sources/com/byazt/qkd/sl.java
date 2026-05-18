package com.byazt.qkd;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends st {
    public long ix;
    public String st;

    public sl(String str, long j) {
        this.st = str;
        this.ix = j;
    }

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.st);
            jSONObject.put("preload_size", this.ix);
            com.byazt.o.re st = st();
            if (st != null) {
                jSONObject.put("run_task_mills", st.getPassThroughJson().optLong("run_task_mills"));
            }
            st(jSONObject);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
