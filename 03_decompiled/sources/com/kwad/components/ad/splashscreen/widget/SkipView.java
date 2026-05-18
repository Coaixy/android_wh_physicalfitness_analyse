package com.kwad.components.ad.splashscreen.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.sdk.R;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SkipView extends LinearLayout implements com.kwad.components.ad.splashscreen.widget.b {
    private Runnable KK;
    private a Ky;
    private final b Mn;
    private View Mo;
    private TextView Mp;
    private TextView Mq;
    private int Mr;
    private boolean qS;
    private boolean ww;

    public interface a {
        void ao(int i);

        void mv();

        void mw();
    }

    public static class b {
        private int KF;
        private String Mt;
        private String Mu;
        private int Mv;
        private boolean Mw;
        private boolean Mx;

        private b() {
            this.Mt = "跳过";
            this.Mu = "";
            this.Mv = 5;
            this.KF = 5;
            this.Mw = true;
            this.Mx = true;
        }

        public static /* synthetic */ int d(b bVar) {
            int i = bVar.KF;
            bVar.KF = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean nU() {
            return this.Mw && this.Mx;
        }

        public final void ae(String str) {
            this.KF = -1;
            this.Mu = str;
        }

        public final void at(int i) {
            this.Mv = i;
            this.KF = i;
        }

        public final String nS() {
            int i = this.KF;
            if (i < 0) {
                return this.Mu;
            }
            if (i == 0) {
                return this.Mu + 1;
            }
            return this.Mu + this.KF;
        }

        public final boolean nT() {
            return this.KF <= 0;
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public SkipView(Context context) {
        this(context, null);
    }

    private void D(AdInfo adInfo) {
        setTimerBtnVisible(com.kwad.sdk.core.response.b.a.cJ(adInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void an(int i) {
        a aVar = this.Ky;
        if (aVar != null) {
            aVar.ao(i);
        }
    }

    private void au() {
        a(this.Mn);
        post(this.KK);
    }

    private void fW() {
        this.qS = true;
    }

    private void fX() {
        this.qS = false;
    }

    private void init() {
        setOrientation(0);
        m.inflate(getContext(), R.layout.ksad_skip_view, this);
        this.Mp = (TextView) findViewById(R.id.ksad_skip_view_skip);
        this.Mq = (TextView) findViewById(R.id.ksad_skip_view_timer);
        this.Mo = findViewById(R.id.ksad_skip_view_divider);
        setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.SkipView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (SkipView.this.Ky != null) {
                    SkipView.this.Ky.mv();
                }
            }
        });
        setSkipBtnVisible(true);
        setTimerBtnVisible(true);
    }

    private void nR() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(500L).start();
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void B(AdInfo adInfo) {
        if (com.kwad.sdk.core.response.b.a.bg(adInfo)) {
            return;
        }
        fW();
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void C(AdInfo adInfo) {
        if (this.ww) {
            nR();
        }
        if (com.kwad.sdk.core.response.b.a.bg(adInfo)) {
            return;
        }
        fX();
    }

    public final void ae(String str) {
        if (str == null) {
            return;
        }
        this.Mn.ae(str);
        a(this.Mn);
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final int aq(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = com.kwad.sdk.c.a.a.a(getContext(), 35.0f);
        int width = getWidth();
        setLayoutParams(layoutParams);
        return width;
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void cq() {
        if (getHandler() != null) {
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.Mr = layoutParams.width;
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public void setOnViewListener(a aVar) {
        this.Ky = aVar;
    }

    public void setSkipBtnVisible(boolean z) {
        this.Mn.Mw = z;
        a(this.Mn);
    }

    public void setSkipText(String str) {
        this.Mn.Mt = str;
        a(this.Mn);
    }

    public void setTimerBtnVisible(boolean z) {
        this.Mn.Mx = z;
        a(this.Mn);
    }

    public void setTimerPrefixText(String str) {
        this.Mn.Mu = str;
        a(this.Mn);
    }

    public void setTimerSecond(int i) {
        this.Mn.at(i);
        a(this.Mn);
    }

    public SkipView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkipView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(m.wrapContextIfNeed(context), attributeSet, i);
        this.Mn = new b((byte) 0);
        this.Mr = -1;
        this.qS = false;
        this.ww = true;
        this.KK = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.SkipView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (SkipView.this.qS) {
                    SkipView.this.postDelayed(this, 300L);
                    return;
                }
                SkipView skipView = SkipView.this;
                skipView.a(skipView.Mn);
                SkipView skipView2 = SkipView.this;
                skipView2.an(skipView2.Mn.Mv - SkipView.this.Mn.KF);
                if (!SkipView.this.Mn.nT()) {
                    SkipView.this.postDelayed(this, 1000L);
                    b.d(SkipView.this.Mn);
                } else if (SkipView.this.Ky != null) {
                    SkipView.this.Ky.mw();
                }
            }
        };
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.Mp != null) {
            if (bVar.Mt != null) {
                this.Mp.setText(bVar.Mt);
            }
            this.Mp.setVisibility(this.Mn.Mw ? 0 : 8);
        }
        String nS = bVar.nS();
        TextView textView = this.Mq;
        if (textView != null) {
            if (nS != null) {
                textView.setText(nS);
            }
            this.Mq.setVisibility(this.Mn.Mx ? 0 : 8);
        }
        if (this.Mo != null) {
            boolean nU = this.Mn.nU();
            this.Mo.setVisibility(nU ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                if (!nU) {
                    layoutParams.width = -2;
                    invalidate();
                    return;
                }
                int i = this.Mr;
                if (i > 0) {
                    layoutParams.width = i;
                    invalidate();
                }
            }
        }
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void a(SplashSkipViewModel splashSkipViewModel, AdInfo adInfo) {
        this.ww = com.kwad.sdk.core.response.b.a.cI(adInfo);
        setTimerPrefixText(e.a(com.kwad.components.ad.splashscreen.b.a.GK));
        setTimerSecond(splashSkipViewModel.skipSecond);
        if (!com.kwad.sdk.core.response.b.a.bg(adInfo)) {
            au();
        }
        setSkipText(com.kwad.sdk.core.response.b.a.cx(adInfo));
        setVisibility(8);
        D(adInfo);
    }
}
