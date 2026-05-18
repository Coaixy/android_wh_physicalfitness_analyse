package com.byazt.ka;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 160, 2366})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTScrollView extends ScrollView {
    public boolean ix;
    public boolean k;
    public st l;
    public int st;

    public interface st {
        void st(boolean z);
    }

    public TTScrollView(Context context) {
        super(context);
        this.ix = false;
        this.k = false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.ix) {
            return;
        }
        try {
            this.ix = true;
            View childAt = ((ViewGroup) getChildAt(0)).getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.height = getHeight();
            childAt.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            ax.k("TTScrollView", "onLayout error" + th.toString());
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.st = getChildAt(0).getMeasuredHeight();
        post(new Runnable() { // from class: com.byazt.ka.TTScrollView.3
            @Override // java.lang.Runnable
            public void run() {
                TTScrollView tTScrollView = TTScrollView.this;
                tTScrollView.smoothScrollTo(0, tTScrollView.st);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (getScrollY() == 0) goto L15;
     */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getAction()
            r1 = 1
            if (r0 != r1) goto L46
            int r0 = r4.getScrollY()
            int r2 = r4.st
            if (r0 >= r2) goto L46
            int r0 = r4.getScrollY()
            int r2 = r4.st
            int r2 = r2 / 2
            r3 = 0
            if (r0 <= r2) goto L24
            com.byazt.ka.TTScrollView$1 r0 = new com.byazt.ka.TTScrollView$1
            r0.<init>()
            r4.post(r0)
        L22:
            r1 = r3
            goto L39
        L24:
            int r0 = r4.getScrollY()
            if (r0 <= 0) goto L33
            com.byazt.ka.TTScrollView$2 r0 = new com.byazt.ka.TTScrollView$2
            r0.<init>()
            r4.post(r0)
            goto L39
        L33:
            int r0 = r4.getScrollY()
            if (r0 != 0) goto L22
        L39:
            com.byazt.ka.TTScrollView$st r0 = r4.l
            if (r0 == 0) goto L44
            boolean r2 = r4.k
            if (r1 == r2) goto L44
            r0.st(r1)
        L44:
            r4.k = r1
        L46:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ka.TTScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setListener(st stVar) {
        this.l = stVar;
    }

    public boolean st() {
        return this.k;
    }
}
