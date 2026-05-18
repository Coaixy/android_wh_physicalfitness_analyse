package com.byazt.kd;

import com.byazt.hv.mp;
import com.byazt.se.iy;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends com.byazt.se.eb<JSONObject, JSONObject> {
    public WeakReference<mp> st;

    public re(mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    public static void st(iy iyVar, mp mpVar) {
        iyVar.st("startVideoTransform", (com.byazt.se.eb<?, ?>) new re(mpVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        mp mpVar;
        JSONObject optJSONObject;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<mp> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null || jSONObject == null || (mpVar = this.st.get()) == null || (optJSONObject = jSONObject.optJSONObject("videoInfo")) == null) {
            return jSONObject2;
        }
        mpVar.st((float) optJSONObject.optDouble("toX"), (float) optJSONObject.optDouble("toY"), (float) optJSONObject.optDouble("pivotX"), (float) optJSONObject.optDouble("pivotY"), jSONObject.optInt("duration"));
        return jSONObject2;
    }
}
