package com.byazt.zv;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.es.re;
import com.byazt.hd.i;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.mr.e;
import com.byazt.mr.x;
import com.byazt.nf.mi;
import com.byazt.od.st;
import com.byazt.qc.SSWebView;
import com.byazt.rj.RewardJointBottomView;
import com.byazt.tmb.ez;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.va.ix;

@st(st = {0, 1, 1261, 1851})
@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardJointEndCardFrameLayout extends AbstractEndCardFrameLayout implements re {
    public RewardJointBottomView eb;
    public View k;
    public FrameLayout l;
    public FrameLayout re;

    public RewardJointEndCardFrameLayout(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
    }

    private boolean k() {
        if (this.ix.lx() == 15) {
            return true;
        }
        if (this.ix.lx() == 5) {
            return false;
        }
        if (this.ix.r() == null || this.ix.r().isEmpty()) {
            return true;
        }
        mp mpVar = this.ix.r().get(0);
        return mpVar.l() > mpVar.ix();
    }

    private void l() {
        if (zw.ix(this.ix)) {
            ix.st(ez.ix(this.ix)).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.zv.RewardJointEndCardFrameLayout.3
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    Bitmap st = com.byazt.qh.ix.st(RewardJointEndCardFrameLayout.this.getContext(), eVar.getResult(), 25);
                    if (st == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(RewardJointEndCardFrameLayout.this.getContext().getResources(), st);
                    mi.st(new Runnable() { // from class: com.byazt.zv.RewardJointEndCardFrameLayout.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RewardJointEndCardFrameLayout.this.re != null) {
                                RewardJointEndCardFrameLayout.this.re.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        } else {
            ix.st(this.ix.r().get(0)).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.zv.RewardJointEndCardFrameLayout.2
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    Bitmap st = com.byazt.qh.ix.st(RewardJointEndCardFrameLayout.this.getContext(), eVar.getResult(), 25);
                    if (st == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(RewardJointEndCardFrameLayout.this.getContext().getResources(), st);
                    mi.st(new Runnable() { // from class: com.byazt.zv.RewardJointEndCardFrameLayout.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RewardJointEndCardFrameLayout.this.l != null) {
                                RewardJointEndCardFrameLayout.this.l.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public SSWebView getEndCardWebView() {
        return null;
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public SSWebView getPlayableWebView() {
        return this.eb.getWebView();
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public FrameLayout getVideoArea() {
        return this.re;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, com.byazt.es.eb
    public boolean onNestedPreFling(View view, float f, float f2) {
        return super.onNestedPreFling(view, f, f2);
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public void setClickListener(com.byazt.rv.ix ixVar) {
        tp.st(this.k, (View.OnClickListener) ixVar, "bar_view");
        this.eb.setClickListener(ixVar);
    }

    private void ix(ViewGroup viewGroup) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundColor(-1);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(tp.l(getContext(), 15.0f), 0, 0, 0);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(getContext());
        tTRoundRectImageView.setBackgroundColor(0);
        linearLayout.addView(tTRoundRectImageView, new RelativeLayout.LayoutParams(tp.l(getContext(), 40.0f), tp.l(getContext(), 40.0f)));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(getContext());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(16);
        textView.setMaxWidth(tp.l(getContext(), 153.0f));
        textView.setSingleLine(true);
        textView.setTextColor(-16777216);
        textView.setTextSize(2, 17.0f);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, tp.l(getContext(), 27.0f)));
        TextView textView2 = new TextView(getContext());
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextColor(Color.parseColor("#4A4A4A"));
        textView2.setTextSize(2, 11.0f);
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.setMarginStart(tp.l(getContext(), 14.0f));
        linearLayout.addView(linearLayout2, layoutParams);
        TextView textView3 = new TextView(getContext());
        textView3.setBackgroundColor(Color.parseColor("#1A73E8"));
        textView3.setGravity(17);
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 13.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(tp.l(getContext(), 70.0f), tp.l(getContext(), 24.0f));
        layoutParams2.setMarginEnd(tp.l(getContext(), 15.0f));
        linearLayout.addView(textView3, layoutParams2);
        viewGroup.addView(linearLayout, new LinearLayout.LayoutParams(-1, tp.l(getContext(), 60.0f)));
        this.k = linearLayout;
        mp nx = this.ix.nx();
        if (nx == null || TextUtils.isEmpty(nx.st())) {
            i.st(getContext(), "tt_ad_logo_small", (ImageView) tTRoundRectImageView);
        } else {
            ix.st(nx).to(tTRoundRectImageView);
        }
        if (this.ix.iv() == null || TextUtils.isEmpty(this.ix.iv().l())) {
            textView.setText(this.ix.ce());
        } else {
            textView.setText(this.ix.iv().l());
        }
        textView2.setText(this.ix.af());
        textView3.setText(this.ix.vf());
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public void st() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        st(linearLayout);
        ix(linearLayout);
        l(linearLayout);
        addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    private void l(ViewGroup viewGroup) {
        RewardJointBottomView rewardJointBottomView = new RewardJointBottomView(getContext(), this.ix);
        this.eb = rewardJointBottomView;
        if (k()) {
            viewGroup.addView(rewardJointBottomView, new LinearLayout.LayoutParams(-1, tp.l(getContext(), 160.0f)));
        } else {
            viewGroup.addView(rewardJointBottomView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        rewardJointBottomView.st(com.byazt.iv.x.st(this.ix));
    }

    private void st(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.l = frameLayout;
        if (k()) {
            viewGroup.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        } else {
            viewGroup.addView(frameLayout, new LinearLayout.LayoutParams(-1, tp.l(getContext(), 200.0f)));
        }
        l();
        if (!zw.ix(this.ix)) {
            final ImageView imageView = new ImageView(getContext());
            frameLayout.addView(imageView, -1, -1);
            ix.st(this.ix.r().get(0)).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.zv.RewardJointEndCardFrameLayout.1
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    imageView.setImageBitmap(eVar.getResult());
                }
            });
        } else {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            this.re = frameLayout2;
        }
    }

    @Override // com.byazt.es.re
    public boolean st(View view, View view2, int i, int i2) {
        return k();
    }

    @Override // com.byazt.es.re
    public void st(View view, int i, int i2, int[] iArr, int i3) {
        int st = st(i2);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.eb.getLayoutParams();
        layoutParams.height -= st;
        this.eb.setLayoutParams(layoutParams);
        if (st != 0) {
            this.st.a().yq();
        }
        iArr[1] = iArr[1] + st;
    }

    private int st(int i) {
        if (i > 0) {
            int height = this.eb.getHeight() - tp.l(getContext(), 200.0f);
            if (height > 0) {
                if (height < Math.abs(i)) {
                    i = height;
                }
            }
            i = 0;
        } else {
            int height2 = this.l.getHeight() - tp.l(getContext(), 160.0f);
            if (height2 > 0) {
                if (height2 < Math.abs(i)) {
                    i = -height2;
                }
            }
            i = 0;
        }
        if (Math.abs(i) > 400) {
            return 0;
        }
        return i;
    }

    @Override // com.byazt.zv.AbstractEndCardFrameLayout
    public void ix() {
        super.ix();
        RewardJointBottomView rewardJointBottomView = this.eb;
        if (rewardJointBottomView != null) {
            rewardJointBottomView.ix();
        }
    }
}
