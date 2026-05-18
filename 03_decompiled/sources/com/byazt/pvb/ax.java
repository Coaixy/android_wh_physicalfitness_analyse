package com.byazt.pvb;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public JSONObject ix;
    public Map<String, Object> k;
    public JSONObject l;
    public Context st;

    public Context getContext() {
        return this.st;
    }

    public void ix(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public void st(Context context) {
        this.st = context;
    }

    public Map<String, Object> ix() {
        return this.k;
    }

    public void st(JSONObject jSONObject) {
        this.ix = jSONObject;
    }

    public JSONObject st() {
        return this.l;
    }

    public void st(Map<String, Object> map) {
        this.k = map;
    }
}
