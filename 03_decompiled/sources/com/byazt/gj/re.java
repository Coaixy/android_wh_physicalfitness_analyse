package com.byazt.gj;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.LineBackgroundSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ya.g;
import com.byazt.ya.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 28, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends mi {
    public SpannableStringBuilder ax;
    public LinearLayout dm;
    public int e;
    public SpannableStringBuilder ek;
    public Camera f;
    public int iy;
    public final LinearLayout.LayoutParams lg;
    public final List<String> m;
    public lg.ix q;
    public String sl;
    public st t;
    public final List<TextView> v;

    @com.byazt.od.st(st = {0, 1, 28, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st implements LineBackgroundSpan {
        public float eb;
        public int ix;
        public int k;
        public float l;
        public final Paint st = new Paint();

        @Override // android.text.style.LineBackgroundSpan
        public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
            if (this.l > 0.0f) {
                this.st.setColor(this.ix);
                this.st.setStrokeWidth(this.l);
                float f = i4 + this.l;
                canvas.drawLine(i, f, i2, f, this.st);
            }
            if (this.eb > 0.0f) {
                this.st.setColor(this.k);
                this.st.setStrokeWidth(this.eb);
                float f2 = (i5 + i3) / 2.0f;
                canvas.drawLine(i, f2, i2, f2, this.st);
            }
        }
    }

    public re(com.byazt.ya.dm dmVar, dm dmVar2, Context context) {
        super(dmVar, dmVar2);
        List<lg.l> l;
        this.lg = new LinearLayout.LayoutParams(-2, -2);
        this.m = new ArrayList();
        this.v = new ArrayList();
        com.byazt.ya.lg lgVar = ((mi) this).mi;
        if (lgVar == null || (l = lgVar.l()) == null || l.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.dm = linearLayout;
        linearLayout.setOrientation(0);
        ix(l.get(0).m);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.dm.addView(linearLayout2);
        List<String> ax = ax();
        int i = 0;
        while (i < l.size()) {
            lg.l lVar = l.get(i);
            TextView textView = new TextView(context);
            st(textView, lVar, (ax == null || i >= ax.size()) ? "" : ax.get(i), i, l.size() - 1, l.get(0));
            int i2 = lVar.lg;
            if (i2 != 0) {
                this.lg.bottomMargin = (int) (i2 * com.byazt.fn.lg.st());
                linearLayout2.addView(textView, this.lg);
            } else {
                linearLayout2.addView(textView);
            }
            i++;
        }
        float st2 = com.byazt.fn.lg.st();
        this.e = (int) (((mi) this).mi.st() * st2);
        int ix = (int) (((mi) this).mi.ix() * st2);
        this.iy = ix;
        st(this.dm, this.e, ix);
        lg.ix v = ((mi) this).mi.v();
        this.q = v;
        if (v != null) {
            this.f = new Camera();
        }
    }

    private List<String> ax() {
        com.byazt.ya.dm dmVar;
        g c;
        List<lg.l> l;
        if (((mi) this).mi == null || (dmVar = this.ix) == null || (c = dmVar.c()) == null) {
            return null;
        }
        String k = ((mi) this).mi.k();
        if ((!TextUtils.isEmpty(k) || !TextUtils.isEmpty(this.sl)) && (l = ((mi) this).mi.l()) != null) {
            String str = this.sl;
            if (TextUtils.isEmpty(str)) {
                str = c.st(k);
            }
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                this.m.clear();
                for (int i = 0; i < l.size(); i++) {
                    lg.l lVar = l.get(i);
                    int i2 = lVar.st;
                    int i3 = lVar.ix;
                    if (i2 < 0) {
                        i2 = Math.max(i2 + length, 0);
                    }
                    if (i3 < 0) {
                        i3 = Math.max(i3 + length, 0);
                    }
                    if (i2 + i3 > length) {
                        this.m.add("");
                    } else {
                        if (l.size() == 1 && i2 == 0 && i3 == 0) {
                            i3 = length;
                        }
                        this.m.add(str.substring(i2, i3 + i2));
                    }
                }
                return this.m;
            }
        }
        return null;
    }

    private void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            this.dm.setGravity(17);
            return;
        }
        str.hashCode();
        if (str.equals(TtmlNode.LEFT)) {
            this.dm.setGravity(19);
        } else if (str.equals("right")) {
            this.dm.setGravity(21);
        } else {
            this.dm.setGravity(17);
        }
    }

    private void l(float f) {
        List<lg.l> l;
        com.byazt.ya.lg lgVar = ((mi) this).mi;
        if (lgVar == null || (l = lgVar.l()) == null || l.size() <= 0) {
            return;
        }
        this.dm.setOrientation(0);
        ix(l.get(0).m);
        if (this.dm.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.dm.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.dm.removeAllViews();
        if (linearLayout.getChildCount() != l.size()) {
            return;
        }
        List<String> ax = ax();
        this.v.clear();
        int i = 0;
        while (i < l.size()) {
            lg.l lVar = l.get(i);
            TextView textView = (TextView) linearLayout.getChildAt(i);
            this.v.add(textView);
            st(textView, lVar, (ax == null || i >= ax.size()) ? "" : ax.get(i), i, l.size() - 1, l.get(0));
            i++;
        }
        linearLayout.removeAllViews();
        for (int i2 = 0; i2 < l.size(); i2++) {
            lg.l lVar2 = l.get(i2);
            TextView textView2 = this.v.get(i2);
            textView2.setAlpha(f);
            linearLayout.setAlpha(f);
            int i3 = lVar2.lg;
            if (i3 != 0) {
                this.lg.bottomMargin = (int) (i3 * com.byazt.fn.lg.st());
                linearLayout.addView(textView2, this.lg);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.dm.setAlpha(f);
        this.dm.addView(linearLayout);
        st(this.dm, this.e, this.iy);
    }

    private void st(TextView textView, lg.l lVar, String str, int i, int i2, lg.l lVar2) {
        com.byazt.ya.dm dmVar;
        g c;
        if (TextUtils.isEmpty(str)) {
            str = "";
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(lVar.l)) {
            textView.setTextColor(Color.parseColor(lVar.l));
        } else if (!TextUtils.isEmpty(lVar.k)) {
            textView.setTextColor(Color.parseColor(lVar.k));
        }
        if (!TextUtils.isEmpty(lVar.eb)) {
            textView.setBackgroundColor(Color.parseColor(lVar.eb));
        }
        if (lVar.dm == 1) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
        textView.setGravity(17);
        textView.setTextSize(1, lVar.re);
        if (!TextUtils.isEmpty(lVar.mi) && (dmVar = this.ix) != null && (c = dmVar.c()) != null) {
            try {
                int parseInt = Integer.parseInt(c.st(lVar.mi));
                if (parseInt > 0) {
                    textView.setTextSize(1, parseInt);
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        lg.l.st stVar = lVar.v;
        if (stVar != null && stVar.st > 0 && !TextUtils.isEmpty(stVar.ix)) {
            if (this.ax == null) {
                this.ax = new SpannableStringBuilder(str);
            }
            if (this.t == null) {
                this.t = new st();
            }
            this.t.ix = Color.parseColor(lVar.v.ix);
            this.t.l = lVar.v.st * com.byazt.fn.lg.st();
            this.ax.clear();
            this.ax.clearSpans();
            this.ax.append((CharSequence) str);
            this.ax.setSpan(this.t, 0, str.length(), 33);
            textView.setText(this.ax);
        }
        lg.l.st stVar2 = lVar.sl;
        if (stVar2 != null && stVar2.st > 0 && !TextUtils.isEmpty(stVar2.ix)) {
            if (this.ek == null) {
                this.ek = new SpannableStringBuilder(str);
            }
            if (this.t == null) {
                this.t = new st();
            }
            this.t.k = Color.parseColor(lVar.sl.ix);
            this.t.eb = lVar.sl.st * com.byazt.fn.lg.st();
            this.ek.clear();
            this.ek.clearSpans();
            this.ek.append((CharSequence) str);
            this.ek.setSpan(this.t, 0, str.length(), 33);
            textView.setText(this.ek);
        }
        int i3 = lVar2.ax;
        if (i3 > 0) {
            textView.setMaxLines(i3);
            if (lVar2.t == 2 && i == 0) {
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
            if (lVar2.t == 1 && i == 0) {
                textView.setEllipsize(TextUtils.TruncateAt.START);
            }
            if (lVar2.t == 0 && i == i2) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
    }

    @Override // com.byazt.gj.mi, com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        View childAt;
        if (this.dm != null) {
            canvas.save();
            canvas.concat(matrix);
            st(i);
            l(dm());
            if (this.f != null) {
                lg.ix ixVar = this.q;
                if (ixVar.st != 0 || ixVar.ix != 0 || ixVar.l != 0) {
                    int i2 = this.e >> 1;
                    int i3 = this.iy >> 1;
                    if (this.dm.getChildCount() > 0 && (childAt = this.dm.getChildAt(0)) != null) {
                        int left = childAt.getLeft() - this.dm.getLeft();
                        int top2 = childAt.getTop() - this.dm.getTop();
                        i2 = left + (childAt.getWidth() >> 1);
                        i3 = top2 + (childAt.getHeight() >> 1);
                    }
                    canvas.translate(i2, i3);
                    lg.ix ixVar2 = this.q;
                    if (ixVar2.st != 0 || ixVar2.ix != 0) {
                        this.f.save();
                        int i4 = this.q.st;
                        if (i4 != 0) {
                            this.f.rotateX(i4);
                        }
                        int i5 = this.q.ix;
                        if (i5 != 0) {
                            this.f.rotateY(i5);
                        }
                        this.f.applyToCanvas(canvas);
                        this.f.restore();
                    }
                    int i6 = this.q.l;
                    if (i6 != 0) {
                        canvas.rotate(i6);
                    }
                    canvas.translate(-i2, -i3);
                }
            }
            this.dm.draw(canvas);
            canvas.restore();
            return;
        }
        super.ix(canvas, matrix, i);
    }

    private static void st(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void st(String str) {
        this.sl = str;
    }
}
