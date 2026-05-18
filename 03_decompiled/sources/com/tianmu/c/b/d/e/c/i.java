package com.tianmu.c.b.d.e.c;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.d0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i extends a {
    protected FrameLayout S;
    protected TextView T;
    protected ImageView U;

    public i(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
    }

    private void C() {
        a(this.B / 3, "", new InterstitialStyleBean(), 30, true, true);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void A() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        if (this.p.isVideo()) {
            h1.a(this.S, this.p.getMediaView(this.S));
            return;
        }
        ImageView imageView = new ImageView(this.S.getContext());
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        TianmuSDK.getInstance().getImageLoader().loadImage(this.s, this.p.getAdData().getImageUrl(), imageView, this.t);
        this.S.addView(imageView);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public ViewGroup h() {
        return this.f;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public ViewGroup i() {
        return this.e;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public View m() {
        return this.r;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void o() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.s.getSystemService("layout_inflater")).inflate(d0.f10577a, (ViewGroup) this.q, false);
        this.r = viewGroup;
        this.e = (RelativeLayout) viewGroup.findViewById(d0.c);
        this.f = (ViewGroup) this.r.findViewById(d0.d);
        this.g = (RelativeLayout) this.r.findViewById(d0.e);
        this.S = (FrameLayout) this.r.findViewById(d0.f);
        this.k = (TextView) this.r.findViewById(d0.g);
        this.l = (TextView) this.r.findViewById(d0.h);
        this.i = (AdTargetView) this.r.findViewById(d0.j);
        this.T = (TextView) this.r.findViewById(d0.k);
        this.U = (ImageView) this.r.findViewById(d0.i);
        a(this.T);
        this.A = (RelativeLayout) this.r.findViewById(d0.l);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void x() {
        if (this.g == null) {
            return;
        }
        int min = Math.min((z.c() - z.a(64)) - z.a(40), z.a(MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
        int i = (min * 16) / 9;
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = min;
        this.g.setLayoutParams(layoutParams);
        this.B = i;
        this.C = min;
        C();
        if (this.e != null && !p()) {
            this.e.setBackgroundColor(-1);
        }
        ViewGroup viewGroup = this.f;
        a(viewGroup, viewGroup, 5, 5, g());
        a(this.g, 40, 30);
        a((z.d() - this.B) / 2, l(), z.a(10), g());
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void y() {
        a(this.l, this.k);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void z() {
        super.z();
        TextView textView = this.T;
        if (textView != null) {
            textView.setText(this.P);
        }
        if (this.U != null) {
            if (TextUtils.isEmpty(this.Q)) {
                this.U.setVisibility(8);
            } else {
                TianmuSDK.getInstance().getImageLoader().loadRoundImage(this.s, 8, this.Q, this.U);
            }
        }
    }
}
