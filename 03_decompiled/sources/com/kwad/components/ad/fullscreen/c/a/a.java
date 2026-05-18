package com.kwad.components.ad.fullscreen.c.a;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.cc;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.b implements cc.a {
    private cc bV;
    private m jL = new m() { // from class: com.kwad.components.ad.fullscreen.c.a.a.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            if (a.this.kd) {
                return;
            }
            a.this.bV.sendEmptyMessageDelayed(1, 500L);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            if (!a.this.tM.sc.ln()) {
                a.this.a(j, j2);
                a.this.ke = j2;
            } else if (j2 > 800) {
                a.this.ke = j2;
                if (a.this.ke > j) {
                    a.this.kb.setVisibility(8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) a.this.kc.getLayoutParams();
                    marginLayoutParams.leftMargin = com.kwad.sdk.c.a.a.a(a.this.getContext(), 0.0f);
                    a.this.kc.setLayoutParams(marginLayoutParams);
                }
                a.this.a(j, j2);
                a.a(a.this, true);
            }
        }
    };
    private TextView kb;
    private View kc;
    private boolean kd;
    private long ke;
    private AdInfo mAdInfo;

    private void G(int i) {
        this.kb.setText(String.valueOf(i));
    }

    /* renamed from: do, reason: not valid java name */
    private void m88do() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        this.mAdInfo = eM;
        this.kb.setText(String.valueOf(com.kwad.sdk.core.response.b.a.N(eM)));
        this.kb.setVisibility(0);
        this.tM.sc.a(this.jL);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.bV = new cc(this);
        m88do();
        if (this.tM.sc.ln()) {
            G(30);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.kb = (TextView) findViewById(R.id.ksad_video_count_down);
        this.kc = findViewById(R.id.ksad_video_sound_switch);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.jL);
        this.kd = false;
        this.bV.removeCallbacksAndMessages(null);
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.kd = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, long j2) {
        int i = (int) (((j - j2) / 1000.0f) + 0.5f);
        if (i <= 0) {
            i = 1;
        }
        G(i);
    }

    @Override // com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        if (message.what == 1) {
            if (!this.tM.hc() && !this.tM.hb()) {
                long j = this.ke + 500;
                this.ke = j;
                if (j > 30000) {
                    this.kb.setVisibility(8);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.kc.getLayoutParams();
                    marginLayoutParams.leftMargin = com.kwad.sdk.c.a.a.a(getContext(), 0.0f);
                    this.kc.setLayoutParams(marginLayoutParams);
                    return;
                }
                a(30000L, j);
                this.bV.sendEmptyMessageDelayed(1, 500L);
                return;
            }
            this.bV.sendEmptyMessageDelayed(1, 500L);
        }
    }
}
