package com.byazt.kd;

import com.byazt.hv.mp;
import com.byazt.se.iy;
import com.byazt.se.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix extends com.byazt.se.k<JSONObject, JSONObject> {
    public static WeakReference<st> st;
    public WeakReference<mp> ix;

    public interface st {
        void st();

        void st(int i);
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    private ix(mp mpVar) {
        this.ix = new WeakReference<>(mpVar);
    }

    public static void st(iy iyVar, final mp mpVar) {
        iyVar.st("onClickBrowseCloseCallback", new k.ix() { // from class: com.byazt.kd.ix.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new ix(mp.this);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        WeakReference<st> weakReference = st;
        st stVar = weakReference != null ? weakReference.get() : null;
        if (this.ix == null || jSONObject == null) {
            if (stVar != null) {
                stVar.st();
                return;
            }
            return;
        }
        int optInt = jSONObject.optInt("remainTime", Integer.MIN_VALUE);
        if (optInt == Integer.MIN_VALUE) {
            if (stVar != null) {
                stVar.st();
            }
        } else if (stVar != null) {
            stVar.st(optInt);
        }
    }

    public static void st(st stVar) {
        st = new WeakReference<>(stVar);
    }
}
