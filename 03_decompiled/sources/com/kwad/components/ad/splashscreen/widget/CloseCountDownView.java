package com.kwad.components.ad.splashscreen.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.am;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CloseCountDownView extends LinearLayout {
    private a Jl;
    private String KE;
    private int KF;
    private TextView KG;
    private TextView KH;
    private ImageView KI;
    private com.kwad.components.ad.splashscreen.widget.a KJ;
    private Runnable KK;
    private boolean qS;

    public interface a {
        void ej();

        void mw();
    }

    public CloseCountDownView(Context context) {
        super(context);
        this.KE = "%ss";
        this.KF = 5;
        this.qS = false;
        this.KK = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CloseCountDownView.this.qS) {
                    CloseCountDownView.this.postDelayed(this, 300L);
                    return;
                }
                if (CloseCountDownView.this.KF <= 0) {
                    if (CloseCountDownView.this.Jl != null) {
                        CloseCountDownView.this.Jl.mw();
                    }
                } else {
                    CloseCountDownView.this.postDelayed(this, 1000L);
                    CloseCountDownView closeCountDownView = CloseCountDownView.this;
                    closeCountDownView.ar(closeCountDownView.KF);
                    CloseCountDownView.d(CloseCountDownView.this);
                }
            }
        };
        ah(context);
    }

    private void ah(Context context) {
        setOrientation(0);
        m.inflate(context, R.layout.ksad_endcard_close_view, this);
        this.KG = (TextView) findViewById(R.id.ksad_ad_endcard_second);
        this.KH = (TextView) findViewById(R.id.ksad_ad_endcard_line);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_splash_endcard_close_img);
        this.KI = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (CloseCountDownView.this.Jl != null) {
                    CloseCountDownView.this.Jl.ej();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ar(int i) {
        this.KG.setText(String.format(this.KE, Integer.valueOf(i)));
    }

    private void au() {
        post(this.KK);
    }

    public static /* synthetic */ int d(CloseCountDownView closeCountDownView) {
        int i = closeCountDownView.KF;
        closeCountDownView.KF = i - 1;
        return i;
    }

    private void fW() {
        this.qS = true;
    }

    private void fX() {
        this.qS = false;
    }

    private void nE() {
        am.a(this, this.KJ.ni());
        am.a(this.KH, this.KJ.nH());
        am.a(this.KI, this.KJ.nK());
        this.KG.setTextSize(0, this.KJ.nI());
        this.KH.setTextSize(0, this.KJ.nI());
        Drawable background = getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(this.KJ.nJ());
        }
    }

    public final void bt() {
        fX();
    }

    public final void bu() {
        fW();
    }

    public final void cq() {
        if (getHandler() != null) {
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    public void setOnViewClickListener(a aVar) {
        this.Jl = aVar;
    }

    public final void a(AdInfo adInfo, float f) {
        com.kwad.components.ad.splashscreen.widget.a ai;
        boolean dt = com.kwad.sdk.core.response.b.a.dt(adInfo);
        if (dt) {
            ai = com.kwad.components.ad.splashscreen.widget.a.aj(getContext());
        } else {
            ai = com.kwad.components.ad.splashscreen.widget.a.ai(getContext());
        }
        this.KJ = ai;
        ai.d(f);
        boolean cA = com.kwad.sdk.core.response.b.a.cA(adInfo);
        this.KF = com.kwad.sdk.core.response.b.a.cz(adInfo);
        if (dt) {
            nE();
        }
        if (cA) {
            this.KG.setVisibility(0);
            this.KH.setVisibility(0);
            ar(this.KF);
            float nG = this.KJ.nG();
            setPadding(com.kwad.sdk.c.a.a.a(getContext(), nG), 0, com.kwad.sdk.c.a.a.a(getContext(), nG), 0);
        } else {
            float nF = this.KJ.nF();
            setPadding(com.kwad.sdk.c.a.a.a(getContext(), nF), 0, com.kwad.sdk.c.a.a.a(getContext(), nF), 0);
        }
        au();
    }

    public CloseCountDownView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.KE = "%ss";
        this.KF = 5;
        this.qS = false;
        this.KK = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CloseCountDownView.this.qS) {
                    CloseCountDownView.this.postDelayed(this, 300L);
                    return;
                }
                if (CloseCountDownView.this.KF <= 0) {
                    if (CloseCountDownView.this.Jl != null) {
                        CloseCountDownView.this.Jl.mw();
                    }
                } else {
                    CloseCountDownView.this.postDelayed(this, 1000L);
                    CloseCountDownView closeCountDownView = CloseCountDownView.this;
                    closeCountDownView.ar(closeCountDownView.KF);
                    CloseCountDownView.d(CloseCountDownView.this);
                }
            }
        };
        ah(context);
    }

    public CloseCountDownView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.KE = "%ss";
        this.KF = 5;
        this.qS = false;
        this.KK = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CloseCountDownView.this.qS) {
                    CloseCountDownView.this.postDelayed(this, 300L);
                    return;
                }
                if (CloseCountDownView.this.KF <= 0) {
                    if (CloseCountDownView.this.Jl != null) {
                        CloseCountDownView.this.Jl.mw();
                    }
                } else {
                    CloseCountDownView.this.postDelayed(this, 1000L);
                    CloseCountDownView closeCountDownView = CloseCountDownView.this;
                    closeCountDownView.ar(closeCountDownView.KF);
                    CloseCountDownView.d(CloseCountDownView.this);
                }
            }
        };
        ah(context);
    }

    @RequiresApi(api = 21)
    public CloseCountDownView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.KE = "%ss";
        this.KF = 5;
        this.qS = false;
        this.KK = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (CloseCountDownView.this.qS) {
                    CloseCountDownView.this.postDelayed(this, 300L);
                    return;
                }
                if (CloseCountDownView.this.KF <= 0) {
                    if (CloseCountDownView.this.Jl != null) {
                        CloseCountDownView.this.Jl.mw();
                    }
                } else {
                    CloseCountDownView.this.postDelayed(this, 1000L);
                    CloseCountDownView closeCountDownView = CloseCountDownView.this;
                    closeCountDownView.ar(closeCountDownView.KF);
                    CloseCountDownView.d(CloseCountDownView.this);
                }
            }
        };
        ah(context);
    }
}
