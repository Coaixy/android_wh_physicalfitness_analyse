package com.byazt.fg;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.DynamicUnlockView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f implements mi<DynamicUnlockView> {
    public final DynamicUnlockView st;

    public f(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        DynamicUnlockView dynamicUnlockView = new DynamicUnlockView(context);
        this.st = dynamicUnlockView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.byazt.qh.dm.st(context, miVar.oj() > 0 ? miVar.oj() : com.byazt.xf.k.st() ? 0 : 120);
        dynamicUnlockView.setLayoutParams(layoutParams);
        dynamicUnlockView.setClipChildren(false);
        dynamicUnlockView.setText(miVar.ja());
    }

    @Override // com.byazt.fg.mi
    public void ix() {
        DynamicUnlockView dynamicUnlockView = this.st;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.ix();
        }
    }

    @Override // com.byazt.fg.mi
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public DynamicUnlockView l() {
        return this.st;
    }

    @Override // com.byazt.fg.mi
    public void st() {
        DynamicUnlockView dynamicUnlockView = this.st;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.st();
        }
    }
}
