package com.byazt.xhv;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amap.api.services.core.AMapException;
import com.byazt.hd.ax;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.jx.ix;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.nf.mi;
import com.byazt.qh.dm;
import com.byazt.tmb.ez;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

@com.byazt.od.st(st = {0, 1, AMapException.CODE_AMAP_CLIENT_IO_EXCEPTION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public ObjectAnimator dm;
    public View eb;
    public final zw ix;
    public ViewGroup k;
    public ImageView l;
    public ObjectAnimator lg;
    public final ix m;
    public TextView mi;
    public LinearLayout re;
    public final TTBaseVideoActivity st;

    public st(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, ix ixVar) {
        this.st = tTBaseVideoActivity;
        this.ix = zwVar;
        this.m = ixVar;
    }

    public int ix() {
        int identifier = this.st.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return this.st.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public void k() {
        ObjectAnimator objectAnimator = this.dm;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.dm.cancel();
            this.dm = null;
        }
        ObjectAnimator objectAnimator2 = this.lg;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.lg.cancel();
            this.lg = null;
        }
        LinearLayout linearLayout = this.re;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        View view = this.eb;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.m.dm();
    }

    public void l() {
        k();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.eb, "alpha", 1.0f, 0.3f);
        ofFloat.setDuration(1000L);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.xhv.st.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                st.this.eb.setAlpha(1.0f);
                st.this.m.lg();
            }
        });
        ofFloat.start();
    }

    public void st(ViewGroup viewGroup, View view) {
        this.k = viewGroup;
        this.eb = view;
        this.l = new ImageView(this.st);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, tp.l(this.st, 76.0f));
        layoutParams.gravity = 80;
        this.l.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.k.addView(this.l, layoutParams);
    }

    public void st() {
        int f;
        LinearLayout linearLayout = new LinearLayout(this.st);
        this.re = linearLayout;
        linearLayout.setGravity(1);
        this.re.setPadding(0, tp.l(this.st, 16.0f), 0, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, tp.l(this.st, 76.0f));
        TextView textView = new TextView(this.st);
        this.mi = textView;
        textView.setTextSize(12.0f);
        this.mi.setTextColor(-1);
        this.mi.setSingleLine();
        this.mi.setEllipsize(TextUtils.TruncateAt.START);
        this.mi.setGravity(5);
        this.mi.setMaxWidth(tp.l(this.st, 260.0f));
        this.re.addView(this.mi);
        TextView textView2 = new TextView(this.st);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setGravity(17);
        textView2.setSingleLine();
        textView2.setText("取消");
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.xhv.st.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st.this.k();
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = tp.l(this.st, 10.0f);
        this.re.addView(textView2, layoutParams2);
        st(25, ez.ix(this.ix));
        int l = tp.l(this.st, 76.0f);
        this.k.addView(this.re, layoutParams);
        try {
            int ix = dm.ix(this.st);
            if (tp.k((Activity) this.st)) {
                f = (dm.l(this.st) - ix) - ix();
            } else {
                f = tp.f(this.st);
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.re, "translationY", ix, (ix - l) + f);
            this.dm = ofFloat;
            ofFloat.setDuration(300L);
            this.dm.start();
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.eb, "translationY", 0.0f, -l);
            this.lg = ofFloat2;
            ofFloat2.setDuration(300L);
            this.lg.start();
        } catch (Throwable th) {
            ax.k(TtmlNode.TAG_LAYOUT, th.getMessage());
        }
    }

    public void st(final int i, String str) {
        com.byazt.va.ix.st(str).type(2).config(Bitmap.Config.ARGB_8888).to(new x<Bitmap>() { // from class: com.byazt.xhv.st.2
            @Override // com.byazt.mr.x
            public void onFailed(int i2, String str2, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e<Bitmap> eVar) {
                try {
                    Bitmap result = eVar.getResult();
                    if (result == null) {
                        return;
                    }
                    if (result.getConfig() == Bitmap.Config.RGB_565) {
                        result = result.copy(Bitmap.Config.ARGB_8888, true);
                    }
                    Bitmap st = com.byazt.qh.ix.st(st.this.st, result, i);
                    if (st == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(st.this.st.getResources(), st);
                    mi.st(new Runnable() { // from class: com.byazt.xhv.st.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (st.this.re != null) {
                                st.this.re.setBackgroundColor(Color.parseColor("#66000000"));
                            }
                            if (st.this.l != null) {
                                st.this.l.setImageDrawable(bitmapDrawable);
                            }
                        }
                    });
                } catch (Throwable th) {
                    ax.k(TtmlNode.TAG_LAYOUT, th.getMessage());
                }
            }
        }, 4);
    }

    public void st(com.byazt.rv.ix ixVar) {
        m mVar = new m();
        mVar.l(true);
        if (ixVar != null) {
            ixVar.st(mVar);
            ixVar.st(null, mVar);
        }
    }

    public void st(long j) {
        TextView textView = this.mi;
        if (textView != null) {
            textView.setText("已为您加载更多详情，" + j + "秒后拉起展示");
        }
    }
}
