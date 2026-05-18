package com.byazt.kd;

import com.byazt.hv.mp;
import com.byazt.iv.mi;
import com.byazt.se.iy;
import com.byazt.se.k;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends com.byazt.se.k<JSONObject, JSONObject> {
    public WeakReference<mp> st;

    public eb(mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    public static void st(iy iyVar, final mp mpVar) {
        iyVar.st("openPrivacy", new k.ix() { // from class: com.byazt.kd.eb.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new eb(mp.this);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        mp mpVar;
        zw dm;
        WeakReference<mp> weakReference = this.st;
        if (weakReference == null || (mpVar = weakReference.get()) == null || (dm = mpVar.dm()) == null) {
            return;
        }
        mi.st(reVar.getContext(), dm);
        mpVar.ut();
    }
}
