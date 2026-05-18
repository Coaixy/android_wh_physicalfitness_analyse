package com.kwad.sdk.core.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.ca;
import com.kwad.sdk.utils.n;
import com.kwad.sdk.widget.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AdBasePvFrameLayout extends AdBaseFrameLayout {
    private float aZO;
    private boolean aZP;
    private boolean aZQ;
    private ViewTreeObserver.OnScrollChangedListener aZR;
    private ca aZS;
    private long akX;
    private l eM;
    private int oI;
    private ViewTreeObserver qf;

    public AdBasePvFrameLayout(@NonNull Context context) {
        super(context);
        this.akX = 500L;
        this.aZO = 0.1f;
        this.aZQ = true;
        init();
    }

    private void Pe() {
        if (Pg()) {
            Pf();
        } else {
            Ph();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Pg() {
        if (!this.aZS.WY() || Math.abs(this.aZS.bqx.height() - getHeight()) > getHeight() * (1.0f - this.aZO) || getHeight() <= 0 || getWidth() <= 0) {
            return false;
        }
        Rect rect = this.aZS.bqx;
        return rect.bottom > 0 && rect.top < this.oI;
    }

    private void Ph() {
        if (this.aZR == null) {
            this.aZR = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.kwad.sdk.core.view.AdBasePvFrameLayout.1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    if (AdBasePvFrameLayout.this.Pg()) {
                        AdBasePvFrameLayout.this.Pf();
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            this.qf = viewTreeObserver;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnScrollChangedListener(this.aZR);
            }
        }
    }

    private void Pi() {
        ViewTreeObserver viewTreeObserver;
        try {
            if (this.aZR != null && (viewTreeObserver = this.qf) != null && viewTreeObserver.isAlive()) {
                this.qf.removeOnScrollChangedListener(this.aZR);
            }
            this.aZR = null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    private void init() {
        this.aZS = new ca(this);
        this.oI = n.getScreenHeight(getContext());
        this.aZQ = true;
    }

    private void qL() {
        if (this.aZQ) {
            Pe();
        }
    }

    public final void Pf() {
        Pi();
        l lVar = this.eM;
        if (lVar != null) {
            lVar.aT();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Ph();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Pi();
        this.aZP = false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        if (this.aZP || (i3 | i4) != 0 || (i | i2) == 0) {
            z = false;
        } else {
            z = true;
            this.aZP = true;
        }
        super.onSizeChanged(i, i2, i3, i4);
        if (z) {
            qL();
        }
    }

    public void setCheckDefaultImpressionLogThreshold(float f) {
        this.aZO = f;
    }

    public void setVisibleListener(l lVar) {
        this.eM = lVar;
    }

    public AdBasePvFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.akX = 500L;
        this.aZO = 0.1f;
        this.aZQ = true;
        init();
    }

    public AdBasePvFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.akX = 500L;
        this.aZO = 0.1f;
        this.aZQ = true;
        init();
    }
}
