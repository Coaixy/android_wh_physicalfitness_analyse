package com.byazt.cr;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class z extends com.byazt.se.eb<JSONObject, JSONObject> {
    public WeakReference<com.byazt.sfz.ix> ix;
    public com.byazt.hv.mp st;

    public z(com.byazt.hv.mp mpVar, WeakReference<com.byazt.sfz.ix> weakReference) {
        this.st = mpVar;
        this.ix = weakReference;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar, WeakReference<com.byazt.sfz.ix> weakReference) {
        iyVar.st("pauseRewardCountDown", (com.byazt.se.eb<?, ?>) new z(mpVar, weakReference));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<com.byazt.sfz.ix> weakReference = this.ix;
        if (weakReference != null && weakReference.get() != null) {
            this.ix.get().st();
            jSONObject2.put("success", true);
        } else {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
