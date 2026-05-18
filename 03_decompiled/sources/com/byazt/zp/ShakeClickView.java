package com.byazt.zp;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byazt.ft.m;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 2214})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ShakeClickView extends ShakeAnimationView {
    public TextView ix;

    public ShakeClickView(Context context, View view, m mVar, boolean z, int i) {
        super(context, view, mVar, z, i);
    }

    @Override // com.byazt.zp.ShakeAnimationView
    public void setShakeText(String str) {
        if (this.ix == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.ix.setText(str);
            return;
        }
        try {
            this.ix.setText(i.ix(this.ix.getContext(), "tt_splash_default_click_shake"));
        } catch (Exception e) {
            ax.k("shakeClickView", e.getMessage());
        }
    }

    @Override // com.byazt.zp.ShakeAnimationView
    public void st(Context context, View view) {
        addView(view);
        this.ix = (TextView) findViewById(2097610747);
    }
}
