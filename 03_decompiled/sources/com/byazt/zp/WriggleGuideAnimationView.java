package com.byazt.zp;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ft.m;
import com.byazt.hd.x;
import com.byazt.ya.LottieAnimationView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1718})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class WriggleGuideAnimationView extends LinearLayout {
    public m dm;
    public st eb;
    public TextView ix;
    public TextView k;
    public x l;
    public boolean lg;
    public LottieAnimationView mi;
    public LinearLayout re;
    public int st;

    public interface st {
        void st();
    }

    public WriggleGuideAnimationView(Context context, View view, m mVar, boolean z, int i) {
        super(context);
        this.dm = mVar;
        this.lg = z;
        this.st = i;
        st(context, view);
    }

    public TextView getTopTextView() {
        return this.ix;
    }

    public LinearLayout getWriggleLayout() {
        return this.re;
    }

    public View getWriggleProgressIv() {
        return this.mi;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.l == null) {
                this.l = new x(getContext().getApplicationContext(), 2, this.lg);
            }
            this.l.st(new x.st() { // from class: com.byazt.zp.WriggleGuideAnimationView.2
                @Override // com.byazt.hd.x.st
                public void st(int i) {
                    if (i == 2 && WriggleGuideAnimationView.this.isShown() && WriggleGuideAnimationView.this.eb != null) {
                        WriggleGuideAnimationView.this.eb.st();
                    }
                }
            });
            if (this.dm != null) {
                this.l.ix(r0.l());
                this.l.re(this.dm.eb());
                this.l.st(this.dm.re());
                this.l.ix(this.dm.dm());
            }
            this.l.st(this.st);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x xVar = this.l;
        if (xVar != null) {
            xVar.ix(this.st);
        }
        try {
            LottieAnimationView lottieAnimationView = this.mi;
            if (lottieAnimationView != null) {
                lottieAnimationView.re();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        x xVar = this.l;
        if (xVar != null) {
            if (z) {
                xVar.st(this.st);
            } else {
                xVar.ix(this.st);
            }
        }
    }

    public void setOnShakeViewListener(st stVar) {
        this.eb = stVar;
    }

    public void setShakeText(String str) {
        this.k.setText(str);
    }

    private void st(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.re = (LinearLayout) findViewById(2097610722);
        this.ix = (TextView) findViewById(2097610719);
        this.k = (TextView) findViewById(2097610718);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(2097610706);
        this.mi = lottieAnimationView;
        lottieAnimationView.setAnimation("lottie_json/twist_multi_angle.json");
        this.mi.setImageAssetsFolder("images/");
        this.mi.st(true);
    }

    public void st() {
        postDelayed(new Runnable() { // from class: com.byazt.zp.WriggleGuideAnimationView.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WriggleGuideAnimationView.this.mi.st();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }
}
