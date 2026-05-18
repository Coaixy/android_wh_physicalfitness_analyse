package com.byazt.qng;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.byazt.od.st;
import com.byazt.vq.ix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@st(st = {0, 1, 895, 1032})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class BaseIndicator extends LinearLayout {
    public boolean dm;
    public int eb;
    public int ix;
    public List<View> k;
    public int l;
    public int lg;
    public float m;
    public int mi;
    public int re;
    public String sl;
    public Context st;
    public float v;

    public BaseIndicator(Context context) {
        super(context);
        this.eb = SupportMenu.CATEGORY_MASK;
        this.re = -16776961;
        this.mi = 5;
        this.ix = 40;
        this.l = 20;
        this.sl = "row";
        this.st = context;
        this.k = new ArrayList();
        setOrientation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        layoutParams.topMargin = (int) (((int) ((height * r5) / 100.0f)) - ((getHeight() * this.v) / 100.0f));
        layoutParams.leftMargin = (int) (((int) ((width * r0) / 100.0f)) - ((width2 * this.m) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public int getSize() {
        return this.k.size();
    }

    public abstract Drawable ix(int i);

    public void ix() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof DotIndicator) {
            this.l = this.ix;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.ix, this.l);
        if (getOrientation() == 1) {
            int i = this.mi;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.mi;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(ix(this.re));
        this.k.add(view);
    }

    public void setIndicatorDirection(String str) {
        this.sl = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i) {
        this.l = i;
    }

    public void setIndicatorWidth(int i) {
        this.ix = i;
    }

    public void setIndicatorX(float f) {
        this.m = f;
    }

    public void setIndicatorY(float f) {
        this.v = f;
    }

    public void setLoop(boolean z) {
        this.dm = z;
    }

    public void setSelectedColor(int i) {
        this.eb = i;
    }

    public void setUnSelectedColor(int i) {
        this.re = i;
    }

    public void st(int i, int i2) {
        Iterator<View> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().setBackground(ix(this.re));
        }
        if (i < 0 || i >= this.k.size()) {
            i = 0;
        }
        if (this.k.size() > 0) {
            this.k.get(i).setBackground(ix(this.eb));
            this.lg = i2;
        }
    }

    public void st() {
        post(new Runnable() { // from class: com.byazt.qng.BaseIndicator.1
            @Override // java.lang.Runnable
            public void run() {
                BaseIndicator.this.l();
            }
        });
    }

    public void st(int i) {
        if (this instanceof DotIndicator) {
            this.l = this.ix;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.ix, this.l);
        if (getOrientation() == 1) {
            int i2 = this.mi;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.mi;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.ix, this.l);
        if (getOrientation() == 1) {
            int i4 = this.mi;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.mi;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int st = ix.st(this.dm, this.lg, this.k.size());
        int st2 = ix.st(this.dm, i, this.k.size());
        if (this.k.size() == 0) {
            st2 = 0;
        }
        if (!this.k.isEmpty() && ix.st(st, this.k) && ix.st(st2, this.k)) {
            this.k.get(st).setBackground(ix(this.re));
            this.k.get(st).setLayoutParams(layoutParams2);
            this.k.get(st2).setBackground(ix(this.eb));
            this.k.get(st2).setLayoutParams(layoutParams);
            this.lg = i;
        }
    }
}
