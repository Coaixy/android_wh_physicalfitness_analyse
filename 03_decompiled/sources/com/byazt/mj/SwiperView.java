package com.byazt.mj;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.vq.BaseSwiper;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, 1183})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SwiperView extends BaseSwiper<ViewGroup> {
    public SwiperView(Context context) {
        super(context);
    }

    @Override // com.byazt.vq.BaseSwiper, com.byazt.ew.ViewPager.k
    public void sl(int i) {
        super.sl(i);
    }

    @Override // com.byazt.vq.BaseSwiper
    public View st(int i, int i2) {
        if (this.st.isEmpty()) {
            return new View(getContext());
        }
        View v = v(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (v instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (v.getParent() instanceof ViewGroup) {
            ((ViewGroup) v.getParent()).removeView(v);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(v, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.byazt.vq.BaseSwiper, com.byazt.ew.ViewPager.k
    public void t(int i) {
        super.t(i);
    }

    @Override // com.byazt.vq.BaseSwiper
    public View v(int i) {
        return (ViewGroup) this.st.get(i);
    }
}
