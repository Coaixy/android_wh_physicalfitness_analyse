package com.byazt.aji;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix extends com.byazt.uj.ax {
    public st dm;
    public Dialog lg;
    public Integer[] st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 29})
    public static class st implements com.byazt.sv.st {
        public String ix;
        public WeakReference<com.byazt.sv.st> st;

        public st(com.byazt.sv.st stVar, String str) {
            this.ix = "";
            this.st = new WeakReference<>(stVar);
            this.ix = str;
        }

        @Override // com.byazt.sv.st
        public void ix(long j, long j2, String str, String str2) {
            WeakReference<com.byazt.sv.st> weakReference = this.st;
            if (weakReference != null && weakReference.get() != null) {
                this.st.get().ix(j, j2, str, str2);
            }
            com.byazt.ii.st.ix(this.ix, j, j2);
        }

        @Override // com.byazt.sv.st
        public void l(long j, long j2, String str, String str2) {
            WeakReference<com.byazt.sv.st> weakReference = this.st;
            if (weakReference != null && weakReference.get() != null) {
                this.st.get().l(j, j2, str, str2);
            }
            com.byazt.ii.st.l(this.ix, j, j2);
        }

        public void st(com.byazt.sv.st stVar) {
            this.st = new WeakReference<>(stVar);
        }

        @Override // com.byazt.sv.st
        public void st() {
            WeakReference<com.byazt.sv.st> weakReference = this.st;
            if (weakReference != null && weakReference.get() != null) {
                this.st.get().st();
            }
            com.byazt.ii.st.st(this.ix);
        }

        @Override // com.byazt.sv.st
        public void st(long j, long j2, String str, String str2) {
            WeakReference<com.byazt.sv.st> weakReference = this.st;
            if (weakReference != null && weakReference.get() != null) {
                this.st.get().st(j, j2, str, str2);
            }
            com.byazt.ii.st.st(this.ix, j, j2);
        }

        @Override // com.byazt.sv.st
        public void st(long j, String str, String str2) {
            WeakReference<com.byazt.sv.st> weakReference = this.st;
            if (weakReference != null && weakReference.get() != null) {
                this.st.get().st(j, str, str2);
            }
            com.byazt.ii.st.ix(this.ix);
        }

        @Override // com.byazt.sv.st
        public void st(String str, String str2) {
            WeakReference<com.byazt.sv.st> weakReference = this.st;
            if (weakReference != null && weakReference.get() != null) {
                this.st.get().st(str, str2);
            }
            com.byazt.ii.st.l(this.ix);
        }
    }

    @Override // com.byazt.uj.ax
    public Map<String, Object> dm() {
        return null;
    }

    @Override // com.byazt.uj.ax
    public void eb() {
        if (v() != null) {
            com.byazt.hv.i.st(v().db());
        }
    }

    @Override // com.byazt.uj.ax
    public int ix() {
        return 0;
    }

    @Override // com.byazt.uj.ax
    public void k() {
    }

    @Override // com.byazt.uj.ax
    public int l() {
        return 0;
    }

    @Override // com.byazt.uj.ax
    public com.byazt.uj.k re() {
        return null;
    }

    public com.byazt.wy.st sl() {
        return null;
    }

    @Override // com.byazt.uj.ax
    public View st() {
        return null;
    }

    public abstract zw v();

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.ax
    public com.byazt.uj.mi st(Activity activity) {
        return null;
    }

    @Override // com.byazt.uj.ax
    public void st(int i) {
    }

    @Override // com.byazt.uj.ax
    public void st(Activity activity, com.byazt.pz.st stVar) {
    }

    public void st(Dialog dialog) {
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.ix ixVar) {
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.l lVar) {
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.st stVar) {
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.pll.l lVar) {
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    @Override // com.byazt.uj.ax
    public void st(boolean z) {
    }

    @Override // com.byazt.uj.ax
    public void st(Dialog dialog, Integer[] numArr) {
        this.lg = dialog;
        this.st = numArr;
        try {
            dialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.aji.ix.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (ix.this.v() != null) {
                        ix ixVar = ix.this;
                        ixVar.st(ixVar.v().vc());
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        } catch (Throwable unused) {
        }
        st(this.lg);
    }

    public void st(com.byazt.su.ix ixVar) {
        Dialog dialog;
        if (ixVar == null || (dialog = this.lg) == null) {
            return;
        }
        com.byazt.pep.ix.st(ixVar, dialog, this.st);
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        if (v() != null) {
            com.byazt.hv.i.st(v().db(), ixVar, com.byazt.pll.ix.class);
        }
    }
}
