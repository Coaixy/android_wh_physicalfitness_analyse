package com.byazt.bs;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.hd.ab;
import com.byazt.iv.tp;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 716, 717})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TTCountdownViewForBtn extends LinearLayout implements ab.st, k {
    public int dm;
    public st eb;
    public Context ix;
    public TextView k;
    public TextView l;
    public boolean lg;
    public int mi;
    public AtomicBoolean re;
    public final ab st;

    public TTCountdownViewForBtn(Context context) {
        super(context);
        this.re = new AtomicBoolean(true);
        this.st = new ab(Looper.getMainLooper(), this);
        this.mi = 5;
        this.dm = 1;
        this.lg = false;
        this.ix = context;
        k();
    }

    private void eb() {
        ab abVar = this.st;
        if (abVar != null) {
            abVar.removeMessages(1);
        }
        this.dm = 1;
    }

    private void k() {
        setOrientation(0);
        setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#99333333"));
        int l = tp.l(this.ix, 14.0f);
        gradientDrawable.setCornerRadius(l);
        int i = l * 2;
        gradientDrawable.setSize(i, i);
        setBackground(gradientDrawable);
        this.l = new TextView(this.ix);
        int l2 = tp.l(this.ix, 6.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.l.setTextColor(-1);
        this.l.setTextSize(2, 14.0f);
        addView(this.l, layoutParams);
        View view = new View(this.ix);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.width = tp.l(this.ix, 1.0f);
        layoutParams2.height = tp.l(this.ix, 12.0f);
        layoutParams2.leftMargin = l2;
        layoutParams2.rightMargin = l2;
        view.setBackgroundColor(-1);
        addView(view, layoutParams2);
        this.k = new TextView(this.ix);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        this.k.setTextColor(-1);
        this.k.setTextSize(2, 14.0f);
        this.k.setText("跳过");
        addView(this.k, layoutParams3);
    }

    private void mi() {
        if (this.l != null) {
            StringBuilder sb = new StringBuilder();
            int i = this.dm;
            int i2 = this.mi;
            sb.append(i <= i2 ? i2 - i : 0);
            sb.append("s");
            this.l.setText(sb.toString());
        }
    }

    private void re() {
        try {
            if (this.lg || this.l == null) {
                return;
            }
            mi();
            int i = this.dm;
            if (i < this.mi + 1) {
                this.dm = i + 1;
                this.st.sendEmptyMessageDelayed(1, 1000L);
            } else {
                st stVar = this.eb;
                if (stVar != null) {
                    stVar.st();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.bs.k
    public View getView() {
        return this;
    }

    public void ix() {
        try {
            ab abVar = this.st;
            if (abVar != null) {
                abVar.removeMessages(1);
            }
        } catch (Throwable unused) {
        }
    }

    public void l() {
        try {
            re();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        eb();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.re.set(z);
        if (this.lg) {
            return;
        }
        if (this.re.get()) {
            l();
        } else {
            ix();
        }
    }

    @Override // com.byazt.bs.k
    public void setCountDownTime(int i) {
        this.mi = i;
        mi();
        eb();
    }

    @Override // com.byazt.bs.k
    public void setCountdownListener(st stVar) {
        this.eb = stVar;
        this.re.get();
    }

    @Override // com.byazt.bs.k
    public void st() {
        if (this.lg) {
            return;
        }
        eb();
        re();
    }

    @Override // com.byazt.bs.k
    public void st(boolean z) {
        this.lg = z;
        if (z) {
            eb();
        }
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what == 1) {
            re();
        }
    }
}
