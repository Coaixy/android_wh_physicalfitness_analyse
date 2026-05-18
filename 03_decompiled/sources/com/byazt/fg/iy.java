package com.byazt.fg;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.SlideUpView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy<E extends SlideUpView> implements mi<E> {
    public int eb;
    public Context ix;
    public com.byazt.ft.mi k;
    public DynamicBaseWidget l;
    public SlideUpView st;

    public iy(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, int i) {
        this.eb = i;
        this.ix = context;
        this.l = dynamicBaseWidget;
        this.k = miVar;
        k();
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        this.st.ix();
    }

    public void k() {
        this.st = new SlideUpView(this.ix, this.k.tp());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.byazt.qh.dm.st(this.ix, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.byazt.qh.dm.st(this.ix, 100 - this.eb);
        this.st.setLayoutParams(layoutParams);
        try {
            this.st.setGuideText(this.k.ja());
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.fg.mi
    /* renamed from: re, reason: merged with bridge method [inline-methods] */
    public E l() {
        return (E) this.st;
    }

    @Override // com.byazt.fg.mi
    public void st() {
        this.st.st();
    }

    public iy(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        this(context, dynamicBaseWidget, miVar, 0);
    }
}
