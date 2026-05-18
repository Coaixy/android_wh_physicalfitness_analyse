package com.kwad.sdk.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ca;
import com.kwad.sdk.utils.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {
    private final ca aZS;
    private boolean bsA;
    private boolean bsB;
    private ViewTreeObserver.OnScrollChangedListener bsD;
    private final k bsy;
    private final View mView;
    private final int oI;
    private float bsz = 0.1f;
    private boolean bsC = true;

    public i(View view, k kVar) {
        this.mView = view;
        this.bsy = kVar;
        this.aZS = new ca(view);
        this.oI = n.getScreenHeight(view.getContext());
    }

    private void Ph() {
        if (this.bsD == null) {
            this.bsD = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.kwad.sdk.widget.i.1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    if (i.this.XC()) {
                        i.this.aT();
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = this.mView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnScrollChangedListener(this.bsD);
            }
        }
    }

    private void Pi() {
        if (this.bsD == null) {
            return;
        }
        try {
            ViewTreeObserver viewTreeObserver = this.mView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnScrollChangedListener(this.bsD);
            }
            this.bsD = null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    private void XB() {
        if (XC()) {
            aT();
        } else {
            Pi();
            Ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean XC() {
        if (this.aZS.WY() && Math.abs(this.aZS.bqx.height() - this.mView.getHeight()) <= this.mView.getHeight() * (1.0f - this.bsz) && this.mView.getHeight() > 0 && this.mView.getWidth() > 0) {
            Rect rect = this.aZS.bqx;
            if (rect.bottom > 0 && rect.top < this.oI) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aT() {
        try {
            Pi();
            k kVar = this.bsy;
            if (kVar != null) {
                kVar.I(this.mView);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void qL() {
        if (this.bsC) {
            XB();
        }
    }

    public final void XA() {
        if (this.bsB) {
            qL();
        }
    }

    public final void cF(boolean z) {
        this.bsC = z;
    }

    public final void d(int i, int i2, int i3, int i4) {
        this.bsB = false;
        if (this.bsA || (i3 | i4) != 0 || (i | i2) == 0) {
            return;
        }
        this.bsB = true;
        this.bsA = true;
    }

    public final float getVisiblePercent() {
        return this.bsz;
    }

    public final void onAttachedToWindow() {
        Ph();
    }

    public final void onDetachedFromWindow() {
        Pi();
        this.bsA = false;
    }

    public final void setVisiblePercent(float f) {
        this.bsz = f;
    }
}
