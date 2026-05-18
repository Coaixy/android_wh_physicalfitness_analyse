package com.byazt.yyx;

import com.byazt.juy.f;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax implements f {
    @Override // com.byazt.juy.f
    public void st(DownloadInfo downloadInfo, int i, int i2) {
        com.byazt.js.ix st = com.byazt.bgu.re.st().st(downloadInfo);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("reserve_wifi_source", Integer.valueOf(i2));
            jSONObject.putOpt("reserve_wifi_status", Integer.valueOf(i));
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        com.byazt.lt.st.st().st("pause_reserve_wifi", jSONObject, st);
    }
}
