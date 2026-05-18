package com.kwad.components.core.page.splitLandingPage.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.kwad.components.core.t.d;
import com.kwad.sdk.core.webview.KsAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SplitScrollWebView extends KsAdWebView {
    private int aeM;
    private boolean afk;
    private a afl;
    private float afm;
    private boolean afn;

    public interface a {
        void g(float f);

        boolean uQ();
    }

    public SplitScrollWebView(Context context) {
        super(context);
        this.afk = false;
        uK();
    }

    private void uK() {
        this.aeM = 0;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.aeM != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(((getContext() instanceof Activity ? com.kwad.sdk.c.a.a.k((Activity) getContext()) : com.kwad.sdk.c.a.a.getScreenHeight(getContext())) - (d.wI() ? com.kwad.sdk.c.a.a.getStatusBarHeight(getContext()) : 0)) - this.aeM, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // com.kwad.sdk.core.webview.KsAdWebView, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (this.afk) {
            return super.onTouchEvent(obtain);
        }
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.afm = y;
            this.afn = false;
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float f = this.afm;
                float f2 = f - y;
                a aVar = this.afl;
                if (aVar != null && y <= f) {
                    this.afn = true;
                    aVar.g(f2);
                }
                return super.onTouchEvent(obtain);
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        a aVar2 = this.afl;
        if (aVar2 == null) {
            return false;
        }
        if ((this.afm - y < 0.0f && !this.afn) || !aVar2.uQ()) {
            return false;
        }
        this.afk = true;
        return false;
    }

    public void setDisableAnimation(boolean z) {
        this.afk = z;
    }

    public void setSplitScrollWebViewListener(a aVar) {
        this.afl = aVar;
    }

    public SplitScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.afk = false;
        uK();
    }

    public SplitScrollWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.afk = false;
        uK();
    }
}
