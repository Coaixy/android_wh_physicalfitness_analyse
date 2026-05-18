package com.byazt.xb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.tmb.ez;
import com.byazt.tmb.mp;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;

@com.byazt.od.st(st = {0, 1, 223, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends ix {
    public ImageView ax;
    public TextView e;
    public TTRoundRectImageView ek;
    public TextView f;
    public TextView iy;
    public UpieImageView q;

    public mi(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
    }

    private float eb() {
        return tp.k(this.ix, tp.lg((Context) this.ix));
    }

    private void ix() {
        int i = (int) (this.eb * 1000.0f);
        if (i == 666 || i == 1500 || i == 1777 || i == 562 || i == 1000) {
            return;
        }
        st(this.k == 1 ? 0.562f : 1.777f);
    }

    private void l() {
        TextView textView;
        this.ax = (ImageView) this.ix.findViewById(2114387712);
        this.ek = (TTRoundRectImageView) this.ix.findViewById(2114387722);
        this.e = (TextView) this.ix.findViewById(2114387702);
        this.iy = (TextView) this.ix.findViewById(2114387962);
        this.f = (TextView) this.ix.findViewById(2114387719);
        if (com.byazt.agh.st.k(this.l)) {
            UpieImageView upieImageView = new UpieImageView(this.ax.getContext(), com.byazt.agh.st.lg(this.l), com.byazt.swv.st.st(this.l), com.byazt.agh.st.m(this.l));
            this.q = upieImageView;
            upieImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (!TextUtils.isEmpty(this.l.vf()) && (textView = this.iy) != null) {
            textView.setText(this.l.vf());
        }
        if (ez.ek(this.l) == null || !zw.ix(this.l)) {
            st(this.ax, this.q);
            tp.st((View) this.ax, 0);
            tp.st((View) this.lg, 8);
        } else {
            tp.st((View) this.ax, 8);
            tp.st((View) this.lg, 0);
        }
        mp nx = this.l.nx();
        if (nx != null) {
            com.byazt.va.ix.st(nx).to(this.ek);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText(ax());
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setText(ek());
        }
        tp.st((TextView) this.ix.findViewById(2114387658), this.l);
    }

    private float re() {
        return tp.k(this.ix, tp.m((Context) this.ix));
    }

    @Override // com.byazt.xb.ix
    public void k(int i) {
        tp.st((View) this.v, i);
    }

    @Override // com.byazt.xb.ix
    public void st() {
        super.st();
        this.lg = (FrameLayout) this.ix.findViewById(2114387915);
        st(this.mi);
        if (com.byazt.sqp.st.st(this.l)) {
            k();
        } else {
            l();
            ix();
        }
    }

    private void k() {
        this.v = (RelativeLayout) this.ix.findViewById(2114387844);
        this.sl = (TextView) this.ix.findViewById(2114387716);
        if (yq.st(this.l)) {
            String dm = yq.dm(this.l);
            if (TextUtils.isEmpty(dm)) {
                return;
            }
            com.byazt.va.ix.st(dm).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.xb.mi.2
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    Bitmap st = com.byazt.qh.ix.st(mi.this.ix, eVar.getResult(), 25);
                    if (st == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(mi.this.ix.getResources(), st);
                    com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.xb.mi.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup viewGroup = mi.this.mi;
                            if (viewGroup != null) {
                                viewGroup.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    private void st(View view) {
        zw zwVar = this.l;
        if (zwVar == null || view == null) {
            return;
        }
        final float qh = zwVar.qh();
        if (qh <= 0.0f) {
            return;
        }
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.xb.mi.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), tp.l(jf.getContext(), qh));
            }
        });
        view.setClipToOutline(true);
    }

    private void st(float f) {
        float min;
        float max;
        int max2;
        float eb = eb();
        float re = re();
        if (this.k == 2) {
            min = Math.max(eb, re);
            max = Math.min(eb, re);
        } else {
            min = Math.min(eb, re);
            max = Math.max(eb, re);
        }
        int min2 = (int) (Math.min(min, max) * this.l.qe());
        if (this.k != 2) {
            TTBaseVideoActivity tTBaseVideoActivity = this.ix;
            max -= tp.k(tTBaseVideoActivity, tp.v((Context) tTBaseVideoActivity));
        }
        if (this.k != 2) {
            float f2 = min2;
            min2 = (int) Math.max((max - (((min - f2) - f2) / f)) / 2.0f, 0.0f);
            max2 = min2;
        } else {
            float f3 = min2;
            max2 = (int) Math.max((min - (((max - f3) - f3) * f)) / 2.0f, 0.0f);
        }
        float f4 = min2;
        float f5 = max2;
        try {
            this.ix.getWindow().getDecorView().setPadding(tp.l(this.ix, f5), tp.l(this.ix, f4), tp.l(this.ix, f5), tp.l(this.ix, f4));
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.xb.ix
    public void st(com.byazt.rv.ix ixVar, com.byazt.rv.ix ixVar2) {
        st(this.iy, ixVar, ixVar);
        st(this.sl, ixVar, ixVar);
        st(this.lg, ixVar2, ixVar2);
        st(this.ax, ixVar2, ixVar2);
        st(this.ek, ixVar2, ixVar2);
        st(this.e, ixVar2, ixVar2);
        st(this.f, ixVar2, ixVar2);
        st(this.mi, ixVar2, ixVar2);
        st(this.q, ixVar2, ixVar2);
    }

    private void st(View view, com.byazt.rv.ix ixVar, View.OnTouchListener onTouchListener) {
        if (view == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
        view.setOnClickListener(ixVar);
    }
}
