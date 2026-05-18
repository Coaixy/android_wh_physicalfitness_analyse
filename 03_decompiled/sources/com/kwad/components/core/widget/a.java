package com.kwad.components.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.cc;
import com.kwad.sdk.widget.KSFrameLayout;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends KSFrameLayout implements cc.a {
    private InterfaceC0751a auE;
    private boolean auF;
    private boolean auG;
    private int auH;
    private boolean auI;
    private long auJ;
    private boolean auK;
    private final float auL;
    private final int auM;
    private final View bU;
    private final cc bV;

    /* renamed from: com.kwad.components.core.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0751a {
        void ac();

        void ad();

        void ay();

        void c(View view);

        void onWindowFocusChanged(boolean z);
    }

    public a(Context context, View view) {
        super(context, view);
        this.bV = new cc(this);
        this.auH = 5;
        this.bU = view;
        setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        float JY = com.kwad.sdk.core.config.e.JY();
        this.auL = JY;
        setVisiblePercent(JY);
        float Ka = com.kwad.sdk.core.config.e.Ka();
        this.auM = (int) ((Ka < 0.0f ? 1.0f : Ka) * 1000.0f);
    }

    private void zI() {
        InterfaceC0751a interfaceC0751a;
        if (this.auM == 0 && (interfaceC0751a = this.auE) != null) {
            interfaceC0751a.c(this.bU);
            return;
        }
        Message obtainMessage = this.bV.obtainMessage();
        obtainMessage.what = 2;
        this.bV.sendMessageDelayed(obtainMessage, this.auM);
    }

    private void zJ() {
        this.bV.removeCallbacksAndMessages(null);
        this.auG = false;
    }

    private void zK() {
        if (this.auG) {
            return;
        }
        this.auG = true;
        this.bV.sendEmptyMessage(1);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, com.kwad.sdk.widget.k
    public final void I(View view) {
        InterfaceC0751a interfaceC0751a;
        InterfaceC0751a interfaceC0751a2;
        super.I(view);
        if (this.auM == 0 && (interfaceC0751a2 = this.auE) != null) {
            interfaceC0751a2.c(view);
            return;
        }
        if (!this.auI) {
            this.auI = true;
            this.auJ = System.currentTimeMillis();
            zJ();
            zI();
            return;
        }
        if (System.currentTimeMillis() - this.auJ <= this.auM || (interfaceC0751a = this.auE) == null) {
            return;
        }
        interfaceC0751a.c(view);
        zJ();
    }

    @Override // com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        if (this.auF) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (!cb.a(this.bU, (int) (this.auL * 100.0f), false)) {
                this.auH = 5;
                this.bV.sendEmptyMessage(1);
                return;
            } else {
                InterfaceC0751a interfaceC0751a = this.auE;
                if (interfaceC0751a != null) {
                    interfaceC0751a.c(this.bU);
                    return;
                }
                return;
            }
        }
        if (!cb.a(this.bU, (int) (this.auL * 100.0f), false)) {
            InterfaceC0751a interfaceC0751a2 = this.auE;
            if (interfaceC0751a2 != null && !this.auK) {
                interfaceC0751a2.ay();
            }
            this.auK = true;
            cc ccVar = this.bV;
            int i2 = this.auH;
            this.auH = i2 - 1;
            ccVar.sendEmptyMessageDelayed(1, i2 > 0 ? 100L : 500L);
            return;
        }
        zJ();
        if (this.auI) {
            InterfaceC0751a interfaceC0751a3 = this.auE;
            if (interfaceC0751a3 != null) {
                interfaceC0751a3.c(this.bU);
            }
        } else {
            this.auI = true;
            this.auJ = System.currentTimeMillis();
            zI();
        }
        this.auK = false;
        cc ccVar2 = this.bV;
        int i3 = this.auH;
        this.auH = i3 - 1;
        ccVar2.sendEmptyMessageDelayed(1, i3 > 0 ? 100L : 500L);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
        this.auH = 5;
        this.auF = false;
        this.auI = false;
        zK();
        com.kwad.sdk.core.d.c.d("ceshi", "onViewAttached");
        InterfaceC0751a interfaceC0751a = this.auE;
        if (interfaceC0751a != null) {
            interfaceC0751a.ac();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        zJ();
        this.auH = 0;
        this.auJ = 0L;
        this.auF = true;
        InterfaceC0751a interfaceC0751a = this.auE;
        if (interfaceC0751a != null) {
            interfaceC0751a.ad();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.kwad.sdk.core.d.c.d("AdExposureView", "onWindowFocusChanged hasWindowFocus:" + z);
        InterfaceC0751a interfaceC0751a = this.auE;
        if (interfaceC0751a != null) {
            interfaceC0751a.onWindowFocusChanged(z);
        }
    }

    public final void setViewCallback(InterfaceC0751a interfaceC0751a) {
        this.auE = interfaceC0751a;
    }

    public final void zL() {
        zK();
    }
}
