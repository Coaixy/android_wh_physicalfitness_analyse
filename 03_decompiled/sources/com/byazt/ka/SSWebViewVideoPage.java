package com.byazt.ka;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ScrollView;
import com.byazt.od.st;
import com.byazt.qc.SSWebView;

@st(st = {0, 1, 160, 1592})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SSWebViewVideoPage extends SSWebView {
    public ViewParent dm;
    public boolean eb;
    public boolean mi;
    public float re;

    public SSWebViewVideoPage(Context context) {
        super(context);
        this.eb = true;
        this.re = -1.0f;
        this.mi = false;
    }

    public void mi() {
        if (this.mi) {
            return;
        }
        this.dm.requestDisallowInterceptTouchEvent(false);
        this.mi = true;
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
        if (i2 == 0 && z2) {
            this.eb = true;
        } else {
            this.eb = false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.dm == null) {
            this.dm = st((View) this);
        }
        if (motionEvent.getAction() == 0) {
            this.re = motionEvent.getY();
        } else if (motionEvent.getAction() == 2) {
            float y = motionEvent.getY() - this.re;
            if (y > 0.0f) {
                st(true);
            } else if (y != 0.0f && y < 0.0f) {
                st(false);
            }
            this.re = motionEvent.getY();
        } else if (motionEvent.getAction() == 1) {
            re();
            this.mi = false;
        } else if (motionEvent.getAction() == 3) {
            re();
            this.mi = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void re() {
        if (this.mi) {
            return;
        }
        this.dm.requestDisallowInterceptTouchEvent(true);
        this.mi = true;
    }

    public void st(boolean z) {
        if (((ScrollView) this.dm).getScrollY() == 0) {
            if (z) {
                re();
                return;
            } else {
                mi();
                return;
            }
        }
        if (!this.eb) {
            re();
        } else if (z) {
            mi();
        } else {
            re();
        }
    }
}
