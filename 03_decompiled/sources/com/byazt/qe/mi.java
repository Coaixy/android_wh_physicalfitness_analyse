package com.byazt.qe;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.iv.j;
import com.byazt.tmb.gi;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends ix {
    public final dm eb;
    public PlayableFeedWebView k;

    public mi(zw zwVar, st stVar) {
        super(zwVar, stVar);
        this.eb = new dm() { // from class: com.byazt.qe.mi.1
            @Override // com.byazt.qe.dm
            public void eb() {
            }

            @Override // com.byazt.qe.dm
            public void ix() {
                if (mi.this.k != null) {
                    mi.this.k.mi();
                }
            }

            @Override // com.byazt.qe.dm
            public void k() {
                mi miVar;
                com.byazt.pnh.st stVar2;
                if (gi.st() && (stVar2 = (miVar = mi.this).l) != null) {
                    stVar2.st(miVar.st);
                }
            }

            @Override // com.byazt.qe.dm
            public void l() {
                if (mi.this.k != null) {
                    mi.this.k.dm();
                }
            }

            @Override // com.byazt.qe.dm
            public void st(int i) {
            }

            @Override // com.byazt.qe.dm
            public void st() {
                if (mi.this.k != null) {
                    mi.this.k.re();
                }
            }

            @Override // com.byazt.qe.dm
            public void st(boolean z) {
                if (mi.this.k != null) {
                    mi.this.k.st(z);
                }
            }
        };
        this.l = new com.byazt.pnh.st(zwVar, ix());
    }

    public void ix(final ViewGroup viewGroup, final View view) {
        if (st(viewGroup, view)) {
            l.st(this.st, ix(), true);
            PlayableFeedWebView playableFeedWebView = new PlayableFeedWebView(this.l, viewGroup);
            this.k = playableFeedWebView;
            this.l.st(playableFeedWebView);
            this.k.setMaterialMeta(j.st(this.st));
            this.k.setEasyPlayableListener(this.ix);
            viewGroup.post(new Runnable() { // from class: com.byazt.qe.mi.2
                @Override // java.lang.Runnable
                public void run() {
                    mi miVar = mi.this;
                    l.ix(miVar.st, miVar.ix(), true);
                    mi miVar2 = mi.this;
                    miVar2.st(viewGroup, view, miVar2.k, null);
                }
            });
        }
    }

    public void l() {
        PlayableFeedWebView playableFeedWebView = this.k;
        if (playableFeedWebView != null) {
            playableFeedWebView.destroy();
        }
    }

    public boolean st(ViewGroup viewGroup, View view) {
        if (!gi.l(this.st)) {
            l.st(this.st, ix(), false, 6);
            return false;
        }
        if (!st(viewGroup)) {
            l.st(this.st, ix(), false, 1);
            return false;
        }
        if (st(false)) {
            return true;
        }
        l.st(this.st, ix(), false, 2);
        return false;
    }

    @Override // com.byazt.qe.ix
    public com.byazt.tmb.t ix() {
        return gi.mi(this.st);
    }

    @Override // com.byazt.qe.ix
    public dm st() {
        return this.eb;
    }
}
