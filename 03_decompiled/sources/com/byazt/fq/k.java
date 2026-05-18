package com.byazt.fq;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.fq.lg;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hd.x;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.mr.e;
import com.byazt.tmb.d;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 268, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends l implements View.OnClickListener {
    public TextView ax;
    public View dm;
    public View e;
    public com.byazt.uj.mi eb;
    public TextView ek;
    public TextView f;
    public RelativeLayout g;
    public x i;
    public RelativeLayout iy;
    public TextView jf;
    public FrameLayout lg;
    public RelativeLayout m;
    public ImageView mi;
    public View.OnClickListener p;
    public TextView q;
    public RelativeLayout re;
    public TextView sl;
    public TextView t;
    public ImageView v;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = view.getId() == 2114387553 ? 0 : view.getId() == 2114387561 ? 1 : view.getId() == 2114387556 ? 2 : view.getId() == 2114387555 ? 3 : view.getId() == 2114387554 ? 4 : 5;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("splash_card_click_type", i);
            com.byazt.zc.k.ix(this.l, "splash_ad", "splash_card_click", jSONObject);
        } catch (JSONException e) {
            ax.st(e);
        }
        View.OnClickListener onClickListener = this.p;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable re() {
        return new Runnable() { // from class: com.byazt.fq.k.8
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.mi.getWidth() == 0 || k.this.mi.getHeight() == 0) {
                    return;
                }
                k.this.mi.animate().scaleX(k.this.re.getWidth() / k.this.mi.getWidth()).scaleY(k.this.re.getHeight() / k.this.mi.getHeight()).setInterpolator(new OvershootInterpolator(0.0f)).setDuration(500L).setListener(new Animator.AnimatorListener() { // from class: com.byazt.fq.k.8.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        k.this.mi.setVisibility(8);
                        k.this.re.setVisibility(0);
                        k.this.lg.setScaleX(0.0f);
                        k.this.lg.setScaleY(0.0f);
                        k.this.lg.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        k.this.sl.setScaleX(0.0f);
                        k.this.sl.setScaleY(0.0f);
                        k.this.sl.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        k.this.t.setScaleX(0.0f);
                        k.this.t.setScaleY(0.0f);
                        k.this.t.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        k.this.iy.setScaleX(0.0f);
                        k.this.iy.setScaleY(0.0f);
                        k.this.iy.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).start();
                        lg.st stVar = k.this.k;
                        if (stVar != null) {
                            stVar.st(d.re(r5.l));
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        };
    }

    private View st(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout.setBackgroundColor(Color.parseColor("#B3000000"));
        relativeLayout.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.re = relativeLayout2;
        relativeLayout2.setId(2114387562);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics()), -2);
        layoutParams2.addRule(13);
        this.re.setClipChildren(false);
        this.re.setVisibility(4);
        this.re.setLayoutParams(layoutParams2);
        relativeLayout.addView(this.re);
        ImageView imageView = new ImageView(context);
        this.dm = imageView;
        imageView.setId(2114387561);
        this.dm.setLayoutParams(new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 280.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 370.0f, resources.getDisplayMetrics())));
        this.re.addView(this.dm);
        RelativeLayout relativeLayout3 = new RelativeLayout(context);
        relativeLayout3.setId(2114387560);
        relativeLayout3.setLayoutParams(new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 130.0f, resources.getDisplayMetrics())));
        this.re.addView(relativeLayout3);
        TextView textView = new TextView(context);
        this.ax = textView;
        textView.setId(2114387559);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics()));
        layoutParams3.addRule(10);
        layoutParams3.addRule(21);
        layoutParams3.topMargin = tp.l(context, 8.0f);
        layoutParams3.bottomMargin = tp.l(context, 10.0f);
        layoutParams3.rightMargin = tp.l(context, 4.0f);
        this.ax.setLayoutParams(layoutParams3);
        i.st(this.st, "tt_splash_card_feedback_bg", this.ax);
        this.ax.setGravity(17);
        this.ax.setText(i.st(this.st, "tt_feedback"));
        this.ax.setTextColor(Color.parseColor("#99FFFFFF"));
        this.ax.setTextSize(2, 12.0f);
        relativeLayout3.addView(this.ax);
        RelativeLayout relativeLayout4 = new RelativeLayout(context);
        this.m = relativeLayout4;
        relativeLayout4.setId(2114387558);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 240.0f, resources.getDisplayMetrics()));
        layoutParams4.addRule(3, 2114387560);
        this.m.setLayoutParams(layoutParams4);
        this.m.setBackgroundColor(Color.parseColor("#D9FFFFFF"));
        this.re.addView(this.m);
        FrameLayout frameLayout = new FrameLayout(context);
        this.lg = frameLayout;
        frameLayout.setId(2114387557);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 84.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 84.0f, resources.getDisplayMetrics()));
        layoutParams5.addRule(14);
        layoutParams5.topMargin = tp.l(context, -42.0f);
        this.lg.setElevation(tp.l(context, 3.0f));
        this.lg.setLayoutParams(layoutParams5);
        this.m.addView(this.lg);
        ImageView imageView2 = new ImageView(context);
        this.v = imageView2;
        imageView2.setId(2114387556);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.setMargins(tp.l(context, 2.0f), tp.l(context, 2.0f), tp.l(context, 2.0f), tp.l(context, 2.0f));
        this.v.setLayoutParams(layoutParams6);
        this.lg.addView(this.v);
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        int l = tp.l(context, 6.0f);
        gradientDrawable.setCornerRadius(l);
        gradientDrawable.setStroke(l / 3, -1);
        view.setBackground(gradientDrawable);
        this.lg.addView(view);
        TextView textView2 = new TextView(context);
        this.sl = textView2;
        textView2.setId(2114387555);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(3, 2114387557);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = tp.l(context, 16.0f);
        this.sl.setLayoutParams(layoutParams7);
        TextView textView3 = this.sl;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.sl.setMaxLines(1);
        this.sl.setTextColor(Color.parseColor("#161823"));
        this.sl.setTextSize(2, 20.0f);
        this.m.addView(this.sl);
        TextView textView4 = new TextView(context);
        this.t = textView4;
        textView4.setId(2114387554);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(3, 2114387555);
        layoutParams8.addRule(14);
        layoutParams8.setMarginStart(tp.l(context, 42.0f));
        layoutParams8.setMarginEnd(tp.l(context, 42.0f));
        layoutParams8.topMargin = tp.l(context, 8.0f);
        this.t.setLayoutParams(layoutParams8);
        this.t.setEllipsize(truncateAt);
        this.t.setGravity(1);
        this.t.setMaxLines(2);
        this.t.setTextColor(Color.parseColor("#90161823"));
        this.t.setTextSize(2, 14.0f);
        this.m.addView(this.t);
        RelativeLayout relativeLayout5 = new RelativeLayout(context);
        this.iy = relativeLayout5;
        relativeLayout5.setId(2114387553);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 192.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 36.0f, resources.getDisplayMetrics()));
        layoutParams9.addRule(3, 2114387554);
        layoutParams9.addRule(14);
        layoutParams9.topMargin = tp.l(context, 36.0f);
        this.iy.setLayoutParams(layoutParams9);
        i.st(this.st, "tt_splash_card_btn_bg", this.iy);
        this.iy.setGravity(17);
        this.m.addView(this.iy);
        TextView textView5 = new TextView(context);
        this.f = textView5;
        textView5.setId(2114387552);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(14);
        this.f.setLayoutParams(layoutParams10);
        this.f.setEllipsize(truncateAt);
        this.f.setMaxLines(1);
        this.f.setTextColor(Color.parseColor("#FFFFFF"));
        this.f.setTextSize(2, 14.0f);
        this.f.setTypeface(Typeface.defaultFromStyle(1));
        this.iy.addView(this.f);
        TextView textView6 = new TextView(context);
        this.q = textView6;
        textView6.setId(2114387551);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(3, 2114387552);
        layoutParams11.addRule(14);
        this.q.setLayoutParams(layoutParams11);
        this.q.setEllipsize(truncateAt);
        this.q.setMaxLines(1);
        this.q.setTextColor(Color.parseColor("#AAFFFFFF"));
        this.q.setTextSize(2, 11.0f);
        this.iy.addView(this.q);
        RelativeLayout relativeLayout6 = new RelativeLayout(context);
        this.g = relativeLayout6;
        relativeLayout6.setId(2114387550);
        RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 192.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 36.0f, resources.getDisplayMetrics()));
        layoutParams12.addRule(3, 2114387554);
        layoutParams12.addRule(14);
        layoutParams12.topMargin = tp.l(context, 36.0f);
        this.g.setLayoutParams(layoutParams12);
        i.st(this.st, "tt_splash_card_btn_bg", this.g);
        this.g.setVisibility(8);
        this.m.addView(this.g);
        RelativeLayout relativeLayout7 = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams13.addRule(13);
        relativeLayout7.setLayoutParams(layoutParams13);
        this.g.addView(relativeLayout7);
        View imageView3 = new ImageView(context);
        imageView3.setId(2114387549);
        RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 23.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics()));
        layoutParams14.addRule(9);
        layoutParams14.addRule(15);
        imageView3.setLayoutParams(layoutParams14);
        i.st(this.st, "tt_splash_card_shake", imageView3);
        relativeLayout7.addView(imageView3);
        TextView textView7 = new TextView(context);
        this.jf = textView7;
        textView7.setId(2114387548);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams15.leftMargin = tp.l(context, 8.0f);
        layoutParams15.addRule(1, 2114387549);
        layoutParams15.addRule(15);
        this.jf.setLayoutParams(layoutParams15);
        this.jf.setEllipsize(truncateAt);
        this.jf.setTypeface(Typeface.defaultFromStyle(1));
        this.jf.setMaxLines(1);
        this.jf.setTextColor(Color.parseColor("#FFFFFF"));
        this.jf.setTextSize(2, 13.0f);
        relativeLayout7.addView(this.jf);
        TextView textView8 = new TextView(context);
        this.ek = textView8;
        textView8.setId(2114387546);
        RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams16.addRule(20);
        layoutParams16.addRule(12);
        layoutParams16.setMarginStart(tp.l(context, 8.0f));
        layoutParams16.bottomMargin = tp.l(context, 8.0f);
        this.ek.setLayoutParams(layoutParams16);
        i.st(this.st, "tt_ad_logo_new", this.ek);
        this.m.addView(this.ek);
        ImageView imageView4 = new ImageView(context);
        this.e = imageView4;
        imageView4.setId(2114387547);
        RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        layoutParams17.addRule(3, 2114387562);
        layoutParams17.addRule(14);
        layoutParams17.topMargin = tp.l(context, 48.0f);
        this.e.setLayoutParams(layoutParams17);
        i.st(this.st, "tt_splash_card_close", this.e);
        relativeLayout.addView(this.e);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        this.mi = tTRoundRectImageView;
        tTRoundRectImageView.setId(2114387545);
        this.mi.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.mi.setScaleType(ImageView.ScaleType.CENTER_CROP);
        relativeLayout.addView(this.mi);
        return relativeLayout;
    }

    public void eb() {
        lg.st stVar = this.k;
        if (stVar == null) {
            return;
        }
        if (this.eb == null) {
            this.eb = new com.byazt.ld.ix(stVar.getActivity(), this.l.vc(), "splash_ad", true, com.byazt.va.ix.st());
            com.byazt.on.l.st(this.k.getActivity(), this.l, (com.byazt.ld.ix) this.eb);
        }
        this.eb.st("splash_card");
        this.eb.st();
    }

    @Override // com.byazt.fq.l
    public void ix() {
        if (d.dm(this.l)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("splash_card_close_type", 2);
                com.byazt.zc.k.ix(this.l, "splash_ad", "splash_card_close", jSONObject);
                lg.st stVar = this.k;
                if (stVar != null) {
                    stVar.ix();
                }
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }

    public String k() {
        zw zwVar = this.l;
        return (zwVar == null || TextUtils.isEmpty(zwVar.af())) ? "" : this.l.af();
    }

    public String l() {
        zw zwVar = this.l;
        return zwVar == null ? "" : !TextUtils.isEmpty(zwVar.ce()) ? this.l.ce() : (this.l.iv() == null || TextUtils.isEmpty(this.l.iv().l())) ? "" : this.l.iv().l();
    }

    @Override // com.byazt.fq.l
    public void st(Context context, ViewGroup viewGroup, zw zwVar) {
        super.st(context, viewGroup, zwVar);
        View st = st(this.st);
        if (st == null) {
            return;
        }
        this.ix.addView(st);
        this.re.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.fq.k.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), tp.l(jf.getContext(), 18.0f));
            }
        });
        this.re.setClipToOutline(true);
        this.mi.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.fq.k.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), tp.l(jf.getContext(), 28.0f));
            }
        });
        this.mi.setClipToOutline(true);
        tp.st(this.ek, this.l);
        List<mp> r = this.l.r();
        if (r != null && r.size() > 0) {
            com.byazt.va.ix.st(r.get(0)).type(2).config(Bitmap.Config.ARGB_8888).to(new com.byazt.mr.x<Bitmap>() { // from class: com.byazt.fq.k.3
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    Bitmap result = eVar.getResult();
                    if (result == null) {
                        return;
                    }
                    try {
                        if (result.getConfig() == Bitmap.Config.RGB_565) {
                            result = result.copy(Bitmap.Config.ARGB_8888, true);
                        }
                    } catch (Throwable unused) {
                    }
                    Bitmap st2 = com.byazt.qh.ix.st(k.this.st, result, 10);
                    if (st2 == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(k.this.st.getResources(), st2);
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.fq.k.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (k.this.dm != null) {
                                k.this.dm.setBackground(bitmapDrawable);
                            }
                            if (k.this.mi != null) {
                                k.this.mi.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
        com.byazt.va.ix.st(this.l.nx()).to(this.v);
        this.sl.setText(l());
        this.t.setText(k());
        this.ax.setVisibility(this.l.ye() ? 0 : 8);
        this.ax.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fq.k.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                k.this.eb();
            }
        });
        this.f.setText(d.k(this.l));
        this.q.setText(d.l(this.l));
        st(this.l);
    }

    private void st(zw zwVar) {
        if (zwVar == null || this.re == null || d.eb(zwVar) != 1) {
            return;
        }
        tp.st((View) this.g, 0);
        tp.st((View) this.iy, 8);
        TextView textView = this.jf;
        if (textView != null) {
            textView.setText(d.k(zwVar));
        }
        if (this.i == null) {
            this.i = new x(jf.getContext(), 1, com.byazt.hv.dm.iy().eb());
        }
        this.i.ix(this.l.ph());
        this.i.st(this.l.vg());
        this.i.ix(this.l.bh());
        this.i.re(this.l.wd());
        this.i.st(zwVar.cz());
        this.i.l(zwVar.pj());
        this.i.eb(zwVar.eu());
        this.i.st(new x.st() { // from class: com.byazt.fq.k.5
            @Override // com.byazt.hd.x.st
            public void st(int i) {
                if (k.this.p == null || !k.this.re.isShown() || i != 1 || k.this.p == null) {
                    return;
                }
                if (k.this.p instanceof com.byazt.rv.st) {
                    ((com.byazt.cbt.st) ((com.byazt.rv.st) k.this.p).st(com.byazt.cbt.st.class)).st();
                }
                k.this.p.onClick(k.this.re);
            }
        });
        x xVar = this.i;
        zw zwVar2 = this.l;
        xVar.st(zwVar2 != null ? zwVar2.dm() : 0);
    }

    @Override // com.byazt.fq.l
    public void st(com.byazt.rv.st stVar) {
        if (stVar == null) {
            return;
        }
        this.p = stVar;
        if (d.mi(this.l)) {
            this.re.setOnClickListener(this);
            this.dm.setOnClickListener(this);
            this.v.setOnClickListener(this);
            this.sl.setOnClickListener(this);
            this.t.setOnClickListener(this);
            this.m.setOnClickListener(this);
        }
        this.iy.setOnClickListener(this);
    }

    @Override // com.byazt.fq.l
    public void st(com.byazt.sq.k kVar, lg.st stVar) {
        super.st(kVar, stVar);
        this.ix.post(new Runnable() { // from class: com.byazt.fq.k.6
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.re.isAttachedToWindow()) {
                    k.this.re().run();
                } else {
                    k kVar2 = k.this;
                    kVar2.ix.postDelayed(kVar2.re(), 20L);
                }
            }
        });
        if (this.k != null) {
            this.e.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fq.k.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("splash_card_close_type", 1);
                        com.byazt.zc.k.ix(k.this.l, "splash_ad", "splash_card_close", jSONObject);
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                    k.this.k.ix();
                }
            });
        }
        d.st();
    }

    @Override // com.byazt.fq.l
    public String st() {
        return "splash_card_show";
    }

    @Override // com.byazt.fq.l
    public void st(boolean z) {
        super.st(z);
        lg.st stVar = this.k;
        if (stVar == null) {
            return;
        }
        if (z) {
            stVar.st(-1L);
        } else {
            stVar.st();
        }
        x xVar = this.i;
        if (xVar != null) {
            if (z) {
                zw zwVar = this.l;
                xVar.st(zwVar != null ? zwVar.dm() : 0);
            } else {
                zw zwVar2 = this.l;
                xVar.ix(zwVar2 != null ? zwVar2.dm() : 0);
            }
        }
    }
}
