package com.byazt.ce;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.ce.EffectView;
import com.byazt.hv.g;
import com.byazt.tmb.qj;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;

@com.byazt.od.st(st = {0, 1, 408, 2128})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class CreativeContainer extends FrameLayout {
    public UpieImageView eb;
    public final zw ix;
    public EffectView k;
    public final g l;
    public Context st;

    public CreativeContainer(@NonNull Context context, zw zwVar, g gVar) {
        super(context);
        this.st = context;
        this.ix = zwVar;
        this.l = gVar;
        st();
    }

    private void st() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        UpieImageView upieImageView = new UpieImageView(this.st, com.byazt.agh.st.lg(this.ix), com.byazt.swv.st.st(this.ix), null);
        this.eb = upieImageView;
        addView(upieImageView, layoutParams);
        this.eb.setVisibility(4);
        if (qj.k(this.ix)) {
            EffectView effectView = new EffectView(this.st, this.ix, this.l);
            this.k = effectView;
            addView(effectView, layoutParams);
            this.k.st(new EffectView.st() { // from class: com.byazt.ce.CreativeContainer.1
                @Override // com.byazt.ce.EffectView.st
                public void st() {
                    if (CreativeContainer.this.eb != null) {
                        CreativeContainer.this.eb.setVisibility(8);
                    }
                }

                @Override // com.byazt.ce.EffectView.st
                public void st(String str) {
                    if (CreativeContainer.this.k != null) {
                        CreativeContainer creativeContainer = CreativeContainer.this;
                        creativeContainer.removeView(creativeContainer.k);
                        CreativeContainer.this.k = null;
                    }
                    if (CreativeContainer.this.eb != null) {
                        CreativeContainer.this.eb.setVisibility(0);
                    }
                }
            });
            return;
        }
        UpieImageView upieImageView2 = this.eb;
        if (upieImageView2 != null) {
            upieImageView2.setVisibility(0);
        }
    }

    public static boolean st(zw zwVar) {
        if (zw.st(zwVar)) {
            return false;
        }
        return qj.k(zwVar) || com.byazt.agh.st.dm(zwVar);
    }
}
