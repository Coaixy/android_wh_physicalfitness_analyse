package com.byazt.kd;

import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.mp;
import com.byazt.se.iy;
import com.byazt.se.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.se.k<JSONObject, JSONObject> {
    public WeakReference<mp> st;

    public st(mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    public static void st(iy iyVar, final mp mpVar) {
        iyVar.st("interstitial_webview_close", new k.ix() { // from class: com.byazt.kd.st.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new st(mp.this);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        dm.iy().rt();
        ax.k("DoInterstitialWebViewCloseMethod", "DoInterstitialWebViewCloseMethod invoke ");
        mp mpVar = this.st.get();
        if (mpVar == null) {
            ax.k("DoInterstitialWebViewCloseMethod", "invoke error");
            l();
        } else {
            mpVar.iy();
        }
    }
}
