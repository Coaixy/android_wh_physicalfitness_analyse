package com.byazt.ax;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.ka.TTProgressBar;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends Dialog {
    public String ax;
    public Button dm;
    public String e;
    public TextView eb;
    public String ek;
    public Drawable f;
    public View g;
    public st ix;
    public int iy;
    public ImageView k;
    public View.OnClickListener l;
    public Button lg;
    public View m;
    public Button mi;
    public boolean q;
    public TextView re;
    public Context sl;
    public TTProgressBar st;
    public String t;
    public ViewGroup v;

    public interface st {
        void ix();

        void st();
    }

    public re(Context context) {
        super(context);
        this.iy = -1;
        this.q = false;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.sl = context;
    }

    private void eb() {
        this.mi = (Button) findViewById(2114387829);
        this.dm = (Button) findViewById(2114387914);
        this.eb = (TextView) findViewById(2114387802);
        this.re = (TextView) findViewById(2114387857);
        this.k = (ImageView) findViewById(2114387832);
        this.m = findViewById(2114387775);
        this.v = (ViewGroup) findViewById(2114387849);
        this.lg = (Button) findViewById(2114387749);
    }

    private void k() {
        Button button;
        if (this.eb != null) {
            if (TextUtils.isEmpty(this.ax)) {
                this.eb.setVisibility(8);
            } else {
                this.eb.setText(this.ax);
                this.eb.setVisibility(0);
            }
        }
        if (this.re != null && !TextUtils.isEmpty(this.t)) {
            this.re.setText(this.t);
        }
        if (this.dm != null) {
            if (TextUtils.isEmpty(this.ek)) {
                this.dm.setText("确定");
            } else {
                this.dm.setText(this.ek);
            }
            int i = this.iy;
            if (i != -1) {
                this.dm.setBackgroundColor(i);
            }
        }
        if (this.mi != null) {
            if (TextUtils.isEmpty(this.e)) {
                this.mi.setText("取消");
            } else {
                this.mi.setText(this.e);
            }
        }
        ImageView imageView = this.k;
        if (imageView != null) {
            Drawable drawable = this.f;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                this.k.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        View view = this.m;
        if (view == null || (button = this.mi) == null) {
            return;
        }
        if (this.q) {
            view.setVisibility(8);
            this.mi.setVisibility(8);
            return;
        }
        button.setVisibility(0);
        View view2 = this.m;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    private void l() {
        tp.st(this.dm, new View.OnClickListener() { // from class: com.byazt.ax.re.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st stVar = re.this.ix;
                if (stVar != null) {
                    stVar.st();
                }
            }
        }, "positiveBn");
        tp.st(this.mi, new View.OnClickListener() { // from class: com.byazt.ax.re.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st stVar = re.this.ix;
                if (stVar != null) {
                    stVar.ix();
                }
            }
        }, "negtiveBn");
        tp.st(this.lg, new View.OnClickListener() { // from class: com.byazt.ax.re.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                View.OnClickListener onClickListener = re.this.l;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }, "dialog_change_btn");
    }

    public re ix(String str) {
        this.ax = str;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        View view = this.g;
        if (view == null) {
            view = com.byazt.jm.eb.px(this.sl);
        }
        setContentView(view);
        eb();
        k();
        l();
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            k();
        } catch (Exception unused) {
        }
    }

    public re st(st stVar) {
        this.ix = stVar;
        return this;
    }

    public void ix() {
        ViewGroup viewGroup = this.v;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public re st(View.OnClickListener onClickListener) {
        this.l = onClickListener;
        return this;
    }

    public re st(String str) {
        this.t = str;
        return this;
    }

    public re l(String str) {
        this.ek = str;
        return this;
    }

    public re st(int i) {
        this.iy = i;
        return this;
    }

    public re st(Drawable drawable) {
        this.f = drawable;
        return this;
    }

    public re st(View view) {
        this.g = view;
        return this;
    }

    public void st() {
        if (this.v == null) {
            return;
        }
        if (this.st == null) {
            try {
                this.st = new TTProgressBar(this.sl);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(240, 240);
                layoutParams.gravity = 17;
                this.st.setLayoutParams(layoutParams);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#77000000"));
                gradientDrawable.setCornerRadius(tp.l(this.sl, 2.0f));
                this.st.setBackground(gradientDrawable);
                int l = tp.l(this.sl, 10.0f);
                this.st.setPadding(l, l, l, l);
                this.st.setIndeterminateDrawable(i.l(this.sl, "tt_video_loading_progress_bar"));
                this.v.addView(this.st);
            } catch (Exception unused) {
            }
        }
        this.v.setVisibility(0);
    }

    public re k(String str) {
        this.e = str;
        return this;
    }
}
