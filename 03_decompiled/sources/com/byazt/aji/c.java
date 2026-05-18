package com.byazt.aji;

import android.content.Context;
import com.byazt.r.l;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c extends p {
    public c(Context context, zw zwVar, com.byazt.cy.ix ixVar, int i) {
        super(context, zwVar, ixVar, i);
    }

    @Override // com.byazt.aji.ix
    public com.byazt.wy.st sl() {
        WeakReference<t> weakReference = this.eb;
        if (weakReference != null && weakReference.get() != null) {
            return this.eb.get().getVideoModel();
        }
        NativeExpressView nativeExpressView = ((p) this).st;
        if (!(nativeExpressView instanceof NativeExpressVideoView)) {
            return null;
        }
        ((NativeExpressVideoView) nativeExpressView).ax();
        return ((NativeExpressVideoView) ((p) this).st).getVideoModel();
    }

    @Override // com.byazt.aji.p
    public void st(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(context, zwVar, ixVar, "embeded_ad");
        ((p) this).st = nativeExpressVideoView;
        st(nativeExpressVideoView, this.l);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(final com.byazt.ob.l lVar) {
        NativeExpressView nativeExpressView = ((p) this).st;
        if (nativeExpressView != null) {
            nativeExpressView.setVideoAdListener(new l.k() { // from class: com.byazt.aji.c.1
                @Override // com.byazt.r.l.k
                public void p_() {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st();
                    }
                }

                @Override // com.byazt.r.l.k
                public void st(int i, int i2) {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(i, i2);
                    }
                }
            });
            ((p) this).st.setVideoAdInteractionListener(new l.InterfaceC0262l() { // from class: com.byazt.aji.c.2
                @Override // com.byazt.r.l.InterfaceC0262l
                public void q_() {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.ix();
                    }
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void r_() {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.l();
                    }
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void s_() {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.k();
                    }
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void st(long j, long j2) {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.st(j, j2);
                    }
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void t_() {
                    com.byazt.ob.l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.eb();
                    }
                }
            });
        }
    }
}
