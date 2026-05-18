package com.byazt.aji;

import android.view.ViewGroup;
import com.byazt.hv.mp;
import com.byazt.hv.vr;
import com.byazt.iv.by;
import com.byazt.iv.uh;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class gi implements SSWebView.ix {
    public zw ix;
    public mp l;
    public SSWebView st;

    public gi(SSWebView sSWebView, mp mpVar, zw zwVar) {
        this.st = sSWebView;
        this.ix = zwVar;
        this.l = mpVar;
    }

    private boolean st() {
        SSWebView sSWebView = this.st;
        if (sSWebView == null) {
            return false;
        }
        return vr.ix(sSWebView, 50, uh.v(this.ix));
    }

    @Override // com.byazt.qc.SSWebView.ix
    public void st(final int i) {
        boolean st = st();
        com.byazt.hd.ax.ix("xeasy", "wv:".concat(String.valueOf(st)));
        if (st) {
            if (com.byazt.hv.jf.ix().ek()) {
                SSWebView sSWebView = this.st;
                if (sSWebView != null) {
                    by.st((WeakReference<ViewGroup>) new WeakReference((ViewGroup) sSWebView.getParent()), new com.byazt.rv.l() { // from class: com.byazt.aji.gi.1
                        @Override // com.byazt.rv.l
                        public void st() {
                            if (gi.this.l != null) {
                                gi.this.l.st(i);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            mp mpVar = this.l;
            if (mpVar != null) {
                mpVar.st(i);
            }
        }
    }
}
