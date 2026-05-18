package com.byazt.sq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.byazt.ax.ax;
import com.byazt.ax.ek;
import com.byazt.hd.ab;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.r.ix;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 509, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends re {

    /* renamed from: a, reason: collision with root package name */
    public SeekBar f3806a;
    public int aa;
    public TextView an;
    public int au;
    public View b;
    public TextView by;
    public final Rect ca;
    public final Rect co;
    public int d;
    public int ds;
    public float el;
    public final Rect eu;
    public final View.OnTouchListener ez;
    public ax gh;
    public ImageView gu;
    public boolean hu;
    public float id;
    public ImageView j;
    public TextView ja;
    public boolean jn;
    public TextView jz;
    public final Rect n;
    public ImageView nh;
    public int o;
    public ImageView oj;
    public float oy;
    public boolean px;
    public final Rect qm;
    public float rh;
    public View rt;
    public final ab s;
    public boolean sp;
    public ColorStateList tf;
    public TextView tp;
    public TextView uh;
    public int uj;
    public int vu;
    public int vz;
    public ColorStateList w;
    public boolean wd;
    public boolean wg;
    public ColorStateList yi;
    public View yq;
    public float zh;
    public TextView zw;

    public eb(Context context, View view, boolean z, EnumSet<ix.st> enumSet, zw zwVar, com.byazt.r.l lVar, boolean z2) {
        super(context, view, z, enumSet, zwVar, lVar, z2, null);
        this.s = new ab(Looper.getMainLooper(), this);
        this.sp = false;
        this.px = false;
        this.au = 0;
        this.ds = 0;
        this.d = 0;
        this.o = 0;
        this.aa = 0;
        this.n = new Rect();
        this.qm = new Rect();
        this.vz = 0;
        this.vu = 0;
        this.uj = 0;
        this.gh = null;
        this.jn = false;
        this.ez = new View.OnTouchListener() { // from class: com.byazt.sq.eb.7
            public float ix;

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                float x = motionEvent.getX();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        eb.this.jn = Math.abs(this.ix - motionEvent.getX()) < 10.0f;
                    } else if (actionMasked == 2) {
                        view2.getParent().requestDisallowInterceptTouchEvent(true);
                    } else if (actionMasked == 3) {
                        view2.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    this.ix = x;
                }
                return false;
            }
        };
        this.ca = new Rect();
        this.co = new Rect();
        this.eu = new Rect();
        this.dw = jf.getContext().getApplicationContext();
        k(z2);
        this.st = view;
        this.jf = z;
        ax axVar = new ax(this);
        this.gh = axVar;
        axVar.st(this.jf);
        DisplayMetrics displayMetrics = this.dw.getResources().getDisplayMetrics();
        this.vu = displayMetrics.widthPixels;
        this.uj = displayMetrics.heightPixels;
        this.x = enumSet == null ? EnumSet.noneOf(ix.st.class) : enumSet;
        this.wy = lVar;
        this.c = zwVar;
        k(8);
        st(context, this.st, zwVar);
        k();
        e();
    }

    private void ab() {
        TextView textView = this.an;
        if (textView != null) {
            textView.setTextSize(0, this.id);
            ColorStateList colorStateList = this.w;
            if (colorStateList != null) {
                this.an.setTextColor(colorStateList);
            }
            this.an.setAlpha(this.el);
            this.an.setShadowLayer(tp.l(this.dw, 1.0f), 0.0f, 0.0f, i.lg(this.dw, "tt_video_shadow_color"));
            TextView textView2 = this.an;
            Rect rect = this.ca;
            tp.ix(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.ja;
        if (textView3 != null) {
            textView3.setTextSize(0, this.rh);
            ColorStateList colorStateList2 = this.yi;
            if (colorStateList2 != null) {
                this.ja.setTextColor(colorStateList2);
            }
            this.ja.setAlpha(this.zh);
            this.ja.setShadowLayer(tp.l(this.dw, 1.0f), 0.0f, 0.0f, i.lg(this.dw, "tt_video_shadow_color"));
            TextView textView4 = this.ja;
            Rect rect2 = this.co;
            tp.ix(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.nh;
        if (imageView != null) {
            Rect rect3 = this.eu;
            tp.ix(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.nh;
        if (imageView2 != null) {
            i.st(this.dw, "tt_enlarge_video", imageView2);
        }
        TextView textView5 = this.tp;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.tf;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.tp.setAlpha(this.oy);
            TextView textView6 = this.tp;
            Rect rect4 = this.co;
            tp.ix(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.yq;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.vz;
            this.yq.setLayoutParams(layoutParams);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{Color.parseColor("#FF1A1A1A"), Color.parseColor("#00000000")});
            this.yq.setBackground(gradientDrawable);
        }
        ix(this.wg, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ShapeDrawable ix(int i, String str) {
        Context context = jf.getContext();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(Color.parseColor("#FFFFFFFF"));
        int l = tp.l(context, i);
        shapeDrawable.setIntrinsicWidth(l);
        shapeDrawable.setIntrinsicHeight(l);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(tp.l(context, 1.0f));
        paint.setColor(Color.parseColor(str));
        return shapeDrawable;
    }

    private boolean wy() {
        zw zwVar = this.c;
        if (zwVar == null) {
            return false;
        }
        int d = zwVar.d();
        return d == 1 || d == 2;
    }

    private void z() {
        DisplayMetrics displayMetrics = this.dw.getResources().getDisplayMetrics();
        TextView textView = this.an;
        if (textView != null) {
            this.id = textView.getTextSize();
            this.an.setTextSize(2, 14.0f);
            ColorStateList textColors = this.an.getTextColors();
            this.w = textColors;
            if (textColors != null) {
                this.an.setTextColor(i.lg(this.dw, "tt_ssxinzi15"));
            }
            this.el = this.an.getAlpha();
            this.an.setAlpha(0.85f);
            this.an.setShadowLayer(0.0f, tp.l(this.dw, 0.5f), tp.l(this.dw, 0.5f), i.lg(this.dw, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams = this.an.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.ca.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                tp.ix(this.an, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.ca.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.ca.bottom);
            }
        }
        TextView textView2 = this.ja;
        if (textView2 != null) {
            this.rh = textView2.getTextSize();
            this.ja.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.ja.getTextColors();
            this.yi = textColors2;
            if (textColors2 != null) {
                this.ja.setTextColor(i.lg(this.dw, "tt_ssxinzi15"));
            }
            this.zh = this.ja.getAlpha();
            this.ja.setAlpha(0.85f);
            this.ja.setShadowLayer(0.0f, tp.l(this.dw, 0.5f), tp.l(this.dw, 0.5f), i.lg(this.dw, "tt_video_shaoow_color_fullscreen"));
            ViewGroup.LayoutParams layoutParams2 = this.ja.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.co.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.ja;
                int applyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.co;
                tp.ix(textView3, applyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.nh;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.eu.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.nh;
                Rect rect2 = this.eu;
                tp.ix(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.eu.bottom);
            }
        }
        ImageView imageView3 = this.nh;
        if (imageView3 != null) {
            i.st(this.dw, "tt_shrink_fullscreen", imageView3);
        }
        TextView textView4 = this.tp;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.tf = textColors3;
            if (textColors3 != null) {
                this.tp.setTextColor(i.lg(this.dw, "tt_ssxinzi15"));
            }
            this.oy = this.tp.getAlpha();
            this.tp.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.tp.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.qm.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.tp;
                int applyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.co;
                tp.ix(textView5, applyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.yq;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.vz = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.yq.setLayoutParams(layoutParams5);
            i.st(this.dw, "tt_shadow_fullscreen_top", this.yq);
        }
        ix(this.wg, true);
    }

    @Override // com.byazt.sq.re, com.byazt.ax.ax.st
    public void ax() {
        sl();
        l(false);
    }

    @Override // com.byazt.sq.re
    public void dm() {
        tp.eb(this.k);
        tp.eb(this.rt);
    }

    @Override // com.byazt.sq.re
    public void eb() {
        this.s.removeMessages(1);
        this.s.sendMessageDelayed(this.s.obtainMessage(1), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.byazt.sq.re, com.byazt.ax.ax.st
    public boolean ek() {
        ek ekVar = this.gi;
        return ekVar != null && ekVar.st();
    }

    @Override // com.byazt.sq.re
    public void k() {
        super.k();
        this.gh.st(this.st);
        tp.st((View) this.j, (this.jf || this.x.contains(ix.st.hideCloseBtn)) ? 8 : 0);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.eb.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (eb.this.jf()) {
                    eb ebVar = eb.this;
                    ebVar.qj.l(ebVar, view);
                }
            }
        });
        tp.st((View) this.by, (!this.jf || this.x.contains(ix.st.alwayShowBackBtn)) ? 0 : 8);
        this.by.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.eb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (eb.this.jf()) {
                    eb ebVar = eb.this;
                    ebVar.qj.k(ebVar, view);
                }
            }
        });
        this.gu.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.eb.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (eb.this.jf()) {
                    eb ebVar = eb.this;
                    ebVar.qj.eb(ebVar, view);
                }
            }
        });
        this.oj.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.eb.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                eb.this.ix(false, true);
                eb.this.dm();
                eb.this.mi();
                eb.this.jf();
            }
        });
        this.nh.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.sq.eb.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (eb.this.jf()) {
                    eb ebVar = eb.this;
                    ebVar.qj.ix(ebVar, view);
                }
            }
        });
        this.f3806a.setThumbOffset(0);
        this.f3806a.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.byazt.sq.eb.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (eb.this.jf()) {
                    eb ebVar = eb.this;
                    ebVar.qj.st(ebVar, i, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!eb.this.sp && eb.this.dw != null) {
                    seekBar.setThumb(eb.ix(22, "#1E000000"));
                }
                if (eb.this.jf()) {
                    seekBar.setThumbOffset(0);
                    eb ebVar = eb.this;
                    ebVar.qj.ix(ebVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!eb.this.sp && eb.this.dw != null) {
                    seekBar.setThumb(eb.ix(15, "#1E000000"));
                }
                if (eb.this.jf()) {
                    seekBar.setThumbOffset(0);
                    eb ebVar = eb.this;
                    ebVar.qj.st(ebVar, seekBar.getProgress());
                }
            }
        });
        this.f3806a.setOnTouchListener(this.ez);
    }

    @Override // com.byazt.sq.re
    public boolean l(int i) {
        SeekBar seekBar = this.f3806a;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.byazt.sq.re
    public void lg() {
        this.f3806a.setProgress(0);
        this.f3806a.setSecondaryProgress(0);
        this.ek.setProgress(0);
        this.ek.setSecondaryProgress(0);
        this.ja.setText(i.st(this.dw, "tt_00_00"));
        this.an.setText(i.st(this.dw, "tt_00_00"));
        k(8);
        if (qj()) {
            this.ix.setVisibility(8);
        }
        ImageView imageView = this.re;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.re.setBackground(null);
        }
        k(8);
        tp.st(this.b, 8);
        tp.st(this.dm, 8);
        tp.st((View) this.lg, 8);
        tp.st(this.m, 8);
        tp.st((View) this.v, 8);
        tp.st((View) this.sl, 8);
        tp.st((View) this.t, 8);
        ek ekVar = this.gi;
        if (ekVar != null) {
            ekVar.st(true);
        }
    }

    @Override // com.byazt.sq.re, com.byazt.ax.ek.ix
    public boolean m() {
        return this.sp;
    }

    @Override // com.byazt.sq.re
    public void mi() {
        zw zwVar;
        if (com.byazt.sqp.st.st(this.c)) {
            i();
            return;
        }
        tp.re(this.k);
        tp.re(this.eb);
        tp.eb(this.rt);
        if (this.re != null && (zwVar = this.c) != null && !TextUtils.isEmpty(ez.ix(zwVar))) {
            tp.re(this.re);
            com.byazt.va.ix.st(ez.ix(this.c)).to(this.re);
            st(this.re, ez.ix(this.c));
        }
        if (this.l.getVisibility() == 0) {
            tp.st((View) this.l, 8);
        }
    }

    @Override // com.byazt.sq.re
    public void re() {
        this.s.removeMessages(1);
    }

    @Override // com.byazt.sq.re, com.byazt.ax.ek.ix
    public void sl() {
        st(true, false);
    }

    @Override // com.byazt.sq.re
    public boolean t() {
        return this.i;
    }

    @Override // com.byazt.sq.re
    public boolean v() {
        return this.jf;
    }

    private void re(boolean z) {
        if (z) {
            z();
        } else {
            ab();
        }
    }

    @Override // com.byazt.sq.re
    public void l(boolean z) {
        TextView textView = this.uh;
        if (textView != null) {
            tp.st((View) textView, (!this.jf && z) ? 0 : 8);
        }
    }

    @Override // com.byazt.sq.re, com.byazt.r.ix
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void st(zw zwVar, WeakReference weakReference, boolean z) {
        st(zwVar, (WeakReference<Context>) weakReference, z);
    }

    @Override // com.byazt.sq.re
    public void st(Context context, View view, zw zwVar) {
        super.st(context, view, zwVar);
        this.by = (TextView) view.findViewById(2114387759);
        this.j = (ImageView) view.findViewById(2114387678);
        this.yq = view.findViewById(2114387605);
        this.gu = (ImageView) view.findViewById(2114387897);
        this.uh = (TextView) view.findViewById(2114387730);
        this.tp = (TextView) view.findViewById(2114387706);
        this.zw = (TextView) view.findViewById(2114387846);
        this.rt = view.findViewById(2114387823);
        this.oj = (ImageView) view.findViewById(2114387618);
        this.jz = (TextView) view.findViewById(2114387860);
        this.f3806a = (SeekBar) view.findViewById(2114387872);
        this.ja = (TextView) view.findViewById(2114387668);
        this.an = (TextView) view.findViewById(2114387811);
        this.b = view.findViewById(2114387628);
        this.nh = (ImageView) view.findViewById(2114387661);
        this.mi = (TTViewStub) view.findViewById(2114387744);
    }

    @Override // com.byazt.sq.re
    public void ix(boolean z) {
        int i = m() ? this.uj : this.iy;
        int i2 = m() ? this.vu : this.f;
        if (this.g <= 0 || this.q <= 0 || i <= 0) {
            return;
        }
        if (!v() && !m() && !this.x.contains(ix.st.fixedSize)) {
            i2 = this.dw.getResources().getDimensionPixelSize(i.dm(this.dw, "tt_video_container_maxheight"));
        }
        int i3 = this.q;
        int i4 = this.g;
        int i5 = (int) (i4 * ((i * 1.0f) / i3));
        if (i5 > i2) {
            i = (int) (i3 * ((i2 * 1.0f) / i4));
        } else {
            i2 = i5;
        }
        if (!z && !m()) {
            i = this.iy;
            i2 = this.f;
        }
        this.ix.st(i, i2);
    }

    @Override // com.byazt.sq.re
    public void k(int i) {
        this.p = i;
        tp.st(this.st, i);
        if (i != 0) {
            this.hu = false;
        } else if (this.wd) {
            this.hu = true;
        }
    }

    @Override // com.byazt.sq.re
    public void ix(int i) {
        View view = this.b;
        if (view != null && view.getVisibility() == 0) {
            tp.st((View) this.ek, 8);
            return;
        }
        tp.st((View) this.ek, 0);
        this.f3806a.setProgress(i);
        this.ek.setProgress(i);
    }

    @Override // com.byazt.sq.re
    public void st(String str) {
        TextView textView = this.uh;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.tp;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.byazt.sq.re
    public void st(long j, long j2) {
        this.ja.setText(com.byazt.b.st.st(j2));
        this.an.setText(com.byazt.b.st.st(j));
        this.f3806a.setProgress(com.byazt.b.st.st(j, j2));
    }

    @Override // com.byazt.sq.re
    public void ix(ViewGroup viewGroup) {
        View view;
        com.byazt.hd.ax.k("FullScreen", "Detail exitFullScreen.....");
        if (viewGroup == null || (view = this.st) == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.sp = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.st.getLayoutParams();
        marginLayoutParams.width = this.d;
        marginLayoutParams.height = this.o;
        marginLayoutParams.leftMargin = this.ds;
        marginLayoutParams.topMargin = this.au;
        this.st.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.aa);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.n;
            tp.ix(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        ix(true);
        i.st(this.dw, "tt_enlarge_video", this.nh);
        this.f3806a.setThumb(ix(15, "#1E000000"));
        this.f3806a.setThumbOffset(0);
        com.byazt.b.st.st(this.st, true);
        re(this.sp);
        tp.st(this.yq, 8);
        if (this.x.contains(ix.st.alwayShowBackBtn)) {
            tp.st((View) this.by, 0);
        }
    }

    @Override // com.byazt.sq.re, com.byazt.r.ix
    public void st() {
        st(false, this.jf);
        c();
    }

    @Override // com.byazt.sq.re
    public void st(long j) {
        this.an.setText(com.byazt.b.st.st(j));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.sq.re
    @SuppressLint({"ClickableViewAccessibility"})
    public void st(zw zwVar, WeakReference<Context> weakReference, boolean z) {
        zw zwVar2;
        if (zwVar == null) {
            return;
        }
        if (com.byazt.sqp.st.st(zwVar)) {
            st(jf.getContext(), this.st);
            f();
            return;
        }
        st(this.st, jf.getContext());
        st(false, this.jf);
        tp.st(this.dm, 0);
        tp.st((View) this.lg, 0);
        tp.st(this.m, 0);
        if (this.lg != null && (zwVar2 = this.c) != null && !TextUtils.isEmpty(ez.ix(zwVar2))) {
            com.byazt.va.ix.st(ez.ix(this.c)).to(this.lg);
            st(this.lg, ez.ix(this.c));
        }
        tp.st((View) this.ax, 0);
        tp.st((View) this.v, 8);
        tp.st((View) this.sl, 8);
        tp.st((View) this.t, 8);
        tp.st(this.ax, i.st(this.dw, "tt_video_dial_replay"));
        tp.st(this.ax, new View.OnClickListener() { // from class: com.byazt.sq.eb.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix ixVar = eb.this.qj;
                if (ixVar != null) {
                    ixVar.st();
                }
            }
        }, "video_ad_button");
        tp.st(this.ax, (View.OnTouchListener) null, "video_ad_button");
        if (wy()) {
            tp.st(this.m, 8);
        }
    }

    @Override // com.byazt.sq.re
    public void st(ViewGroup viewGroup) {
        if (viewGroup != null && (this.st.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.sp = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.st.getLayoutParams();
            this.ds = marginLayoutParams.leftMargin;
            this.au = marginLayoutParams.topMargin;
            this.d = marginLayoutParams.width;
            this.o = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.st.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.aa = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.n.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                tp.ix(viewGroup, 0, 0, 0, 0);
            }
            ix(true);
            i.st(this.dw, "tt_shrink_video", this.nh);
            this.f3806a.setThumb(ix(18, "#00000000"));
            this.f3806a.setThumbOffset(0);
            com.byazt.b.st.st(this.st, false);
            re(this.sp);
            tp.st(this.yq, 8);
            if (!this.jf) {
                tp.st((View) this.j, 8);
                tp.st((View) this.by, 8);
            } else if (this.x.contains(ix.st.hideCloseBtn)) {
                tp.st((View) this.j, 8);
            }
        }
    }

    @Override // com.byazt.sq.re, com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what != 1) {
            return;
        }
        sl();
    }

    @Override // com.byazt.sq.re
    public void st(boolean z, boolean z2, boolean z3) {
        tp.st(this.b, 0);
        tp.st((View) this.ek, 0);
        if (this.sp) {
            tp.st(this.yq, 0);
            tp.st((View) this.tp, 0);
        } else if (z3) {
            tp.st(this.yq, 8);
        }
        tp.st((View) this.l, (!z || this.k.getVisibility() == 0) ? 8 : 0);
        if (!this.jf && !this.sp) {
            if (!this.x.contains(ix.st.hideCloseBtn) && !z3) {
                tp.st((View) this.j, 0);
            }
            tp.st((View) this.by, z3 ? 8 : 0);
        }
        tp.st((View) this.ja, 0);
        tp.st((View) this.an, 0);
        if (wy()) {
            tp.st((View) this.f3806a, 8);
        } else {
            tp.st((View) this.f3806a, 0);
        }
    }

    @Override // com.byazt.sq.re
    public void st(boolean z, boolean z2) {
        tp.st(this.b, 8);
        tp.st(this.yq, 8);
        tp.st((View) this.ek, z ? 0 : 8);
        tp.st((View) this.l, 8);
        if (!this.jf && !this.sp) {
            tp.st((View) this.j, 8);
            if (!this.x.contains(ix.st.alwayShowBackBtn)) {
                tp.st((View) this.by, 8);
            }
        } else if (this.x.contains(ix.st.hideCloseBtn)) {
            tp.st((View) this.j, 8);
        }
        if (z2) {
            tp.st((View) this.j, 8);
            tp.st((View) this.by, 8);
        }
        l(false);
    }

    @Override // com.byazt.sq.re, com.byazt.ax.ax.st
    public void st(View view, boolean z) {
        if (m()) {
            String format = new SimpleDateFormat(DateUtil.FORMAT_TYPE_HM, Locale.getDefault()).format(new Date());
            zw zwVar = this.c;
            if (zwVar != null && !TextUtils.isEmpty(zwVar.af())) {
                st(this.c.af());
            }
            this.zw.setText(format);
        } else {
            st("");
            this.zw.setText("");
        }
        if (this.z) {
            return;
        }
        l(this.jf && !this.sp);
        if (jf()) {
            this.qj.st(this, view, true, this.k.getVisibility() != 0);
        }
    }
}
