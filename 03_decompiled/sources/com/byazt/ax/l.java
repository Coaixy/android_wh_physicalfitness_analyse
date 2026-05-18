package com.byazt.ax;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.ka.TTRatingBar2;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.oi.UgenLottieView;
import com.cdo.oaps.ad.OapsKey;
import com.tencent.smtt.sdk.TbsListener;
import java.text.DecimalFormat;
import java.util.Stack;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends AlertDialog {
    public View ab;
    public TextView ax;
    public String c;
    public LinearLayout dm;
    public String dw;
    public TextView e;
    public TextView eb;
    public TextView ek;
    public com.byazt.oi.ix f;
    public String g;
    public JSONArray gi;
    public String i;
    public Stack<View> ix;
    public Button iy;
    public String jf;
    public TTRoundRectImageView k;
    public ImageView l;
    public LinearLayout lg;
    public TTRatingBar2 m;
    public TextView mi;
    public String mp;
    public String p;
    public String q;
    public float qj;
    public TextView re;
    public TextView sl;
    public Context st;
    public TextView t;
    public TextView v;
    public st wy;
    public String x;
    public RelativeLayout z;

    public interface st {
        void eb(Dialog dialog);

        void ix(Dialog dialog);

        void k(Dialog dialog);

        void l(Dialog dialog);

        void re(Dialog dialog);

        void st(Dialog dialog);
    }

    public l(Context context) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.ix = new Stack<>();
        this.st = context;
    }

    private void dm() {
        RelativeLayout.LayoutParams layoutParams;
        Button button = this.iy;
        if (button != null) {
            ViewGroup.LayoutParams layoutParams2 = button.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.bottomMargin = layoutParams3.topMargin;
                this.iy.setLayoutParams(layoutParams3);
            } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams4.bottomMargin = layoutParams4.topMargin;
                this.iy.setLayoutParams(layoutParams4);
            }
        }
        com.byazt.oi.ix ixVar = this.f;
        if (ixVar != null) {
            UgenLottieView lg = ixVar.lg();
            if (lg != null) {
                layoutParams = (RelativeLayout.LayoutParams) lg.getLayoutParams();
            } else {
                int l = tp.l(this.st, 60.0f);
                layoutParams = new RelativeLayout.LayoutParams(l, l);
            }
            layoutParams.topMargin = -tp.l(this.st, 53.0f);
            this.f.st(layoutParams);
        }
    }

    private ImageView eb() {
        ImageView imageView = new ImageView(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(tp.l(this.st, 0.5f), tp.l(this.st, 9.0f));
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundColor(Color.parseColor("#D8D8D8"));
        return imageView;
    }

    private LinearLayout ix(int i, LinearLayout linearLayout, LinearLayout linearLayout2, int i2) {
        this.dm = new LinearLayout(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = tp.l(this.st, 10.0f);
        this.dm.setLayoutParams(layoutParams);
        this.dm.setOrientation(0);
        linearLayout2.addView(this.dm);
        this.lg = new LinearLayout(this.st);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = tp.l(this.st, 10.0f);
        if (i == 0) {
            layoutParams2.topMargin = tp.l(this.st, 16.0f);
        } else {
            layoutParams2.topMargin = tp.l(this.st, 10.0f);
        }
        this.lg.setLayoutParams(layoutParams2);
        this.lg.setOrientation(0);
        this.m = new TTRatingBar2(this.st, null);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        this.m.setLayoutParams(layoutParams3);
        this.lg.addView(this.m);
        this.v = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.leftMargin = tp.l(this.st, 3.0f);
        this.v.setTextSize(16.0f);
        this.v.setTextColor(Color.parseColor("#161823"));
        this.v.setLayoutParams(layoutParams4);
        this.lg.addView(this.v);
        linearLayout2.addView(this.lg);
        return st(i, linearLayout, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i) {
        try {
            Rect rect = new Rect();
            if (this.st.getResources().getConfiguration().orientation == 1) {
                this.sl.getGlobalVisibleRect(rect);
            } else {
                this.iy.getGlobalVisibleRect(rect);
            }
            while (!this.ix.isEmpty()) {
                Rect rect2 = new Rect();
                View pop = this.ix.pop();
                if (pop != null && pop.getVisibility() != 8) {
                    pop.getGlobalVisibleRect(rect2);
                    if (rect2.top != 0 && rect.top >= rect2.bottom) {
                        break;
                    }
                    if (pop == this.eb) {
                        View pop2 = this.ix.pop();
                        if (pop2 != null) {
                            pop2.setVisibility(8);
                        }
                    } else {
                        pop.setVisibility(8);
                    }
                }
            }
            if (this.ix.isEmpty()) {
                dm();
            }
        } catch (Throwable unused) {
        }
        this.z.setVisibility(0);
        for (int i2 = 0; i2 < i; i2++) {
            this.z.getChildAt(i2).setVisibility(0);
        }
    }

    private void mi() {
        RelativeLayout relativeLayout;
        if (this.ab == null || (relativeLayout = this.z) == null) {
            return;
        }
        final int childCount = relativeLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.z.getChildAt(i).setVisibility(4);
        }
        this.ab.postDelayed(new Runnable() { // from class: com.byazt.ax.l.7
            @Override // java.lang.Runnable
            public void run() {
                l.this.l(childCount);
            }
        }, 10L);
    }

    private View re() {
        RelativeLayout relativeLayout = new RelativeLayout(this.st);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        relativeLayout.setId(View.generateViewId());
        ImageView imageView = new ImageView(this.st);
        this.l = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int l = tp.l(this.st, 46.0f);
        this.l.setMaxHeight(l);
        this.l.setMaxWidth(l);
        this.l.setMinimumHeight(l);
        this.l.setMinimumWidth(l);
        com.byazt.jm.l lVar = new com.byazt.jm.l(tp.l(this.st, 14.0f));
        lVar.st(-16777216);
        lVar.st(tp.l(this.st, 2.0f));
        this.l.setImageDrawable(lVar);
        relativeLayout.addView(this.l);
        TextView textView = new TextView(this.st);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("应用详情");
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        this.z.addView(relativeLayout);
        return st(relativeLayout);
    }

    public l k(String str) {
        this.jf = str;
        return this;
    }

    public l lg(String str) {
        this.mp = str;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        st stVar = this.wy;
        if (stVar != null) {
            stVar.l(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        st();
        setCanceledOnTouchOutside(false);
        ix();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        l();
    }

    public String k() {
        return this.mp;
    }

    public void st() {
        if (this.st == null) {
            this.st = jf.getContext();
        }
        if (this.st.getResources().getConfiguration().orientation == 1) {
            this.ab = st(1);
        } else {
            this.ab = st(0);
        }
        setContentView(this.ab);
    }

    public l eb(String str) {
        this.i = str;
        return this;
    }

    public l mi(String str) {
        this.x = str;
        return this;
    }

    private View st(int i) {
        int l;
        LinearLayout ix = ix(i);
        LinearLayout linearLayout = new LinearLayout(this.st);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (i == 0) {
            l = tp.l(this.st, 40.0f);
        } else {
            layoutParams.addRule(3, re().getId());
            l = tp.l(this.st, 16.0f);
        }
        layoutParams.leftMargin = l;
        layoutParams.rightMargin = l;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        this.z.addView(linearLayout);
        this.k = new TTRoundRectImageView(this.st);
        int l2 = tp.l(this.st, 64.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(l2, l2);
        layoutParams2.gravity = 1;
        if (i == 0) {
            layoutParams2.topMargin = tp.l(this.st, 40.0f);
        } else {
            layoutParams2.topMargin = tp.l(this.st, 36.0f);
        }
        this.k.setMaxHeight(l2);
        this.k.setMaxWidth(l2);
        this.k.setMinimumHeight(l2);
        this.k.setMinimumWidth(l2);
        this.k.setLayoutParams(layoutParams2);
        linearLayout.addView(this.k);
        return st(i, ix, linearLayout, l);
    }

    public l dm(String str) {
        this.c = str;
        return this;
    }

    public void l() {
        String str;
        String format;
        int i;
        if (this.st == null) {
            this.st = jf.getContext();
        }
        int i2 = this.st.getResources().getConfiguration().orientation;
        TextView textView = this.eb;
        if (textView != null) {
            textView.setText(this.q);
        } else {
            TTRoundRectImageView tTRoundRectImageView = this.k;
            if (tTRoundRectImageView != null) {
                tTRoundRectImageView.setVisibility(8);
            }
        }
        if (this.k != null && !TextUtils.isEmpty(this.g)) {
            com.byazt.va.ix.st(this.g).to(this.k);
        } else {
            TTRoundRectImageView tTRoundRectImageView2 = this.k;
            if (tTRoundRectImageView2 != null) {
                tTRoundRectImageView2.setVisibility(8);
            }
        }
        if (this.re != null) {
            if (TextUtils.isEmpty(this.jf)) {
                this.re.setVisibility(8);
            } else {
                this.re.setText(this.jf);
            }
        }
        if (this.dm != null) {
            JSONArray jSONArray = this.gi;
            if (jSONArray != null && jSONArray.length() > 0) {
                WindowManager windowManager = (WindowManager) this.st.getSystemService("window");
                Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                if (defaultDisplay != null) {
                    int width = defaultDisplay.getWidth();
                    if (width > defaultDisplay.getHeight()) {
                        double k = tp.k(this.st, width);
                        i = ((int) (k - (0.38d * k))) - 80;
                    } else {
                        i = tp.k(this.st, width) - 36;
                    }
                } else {
                    i = 0;
                }
                int length = this.gi.length() <= 3 ? this.gi.length() : 3;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    String optString = this.gi.optString(i3);
                    if (!TextUtils.isEmpty(optString)) {
                        TextView textView2 = new TextView(this.st);
                        textView2.setText(optString);
                        textView2.setTextSize(12.0f);
                        textView2.setTextColor(Color.parseColor("#161823"));
                        textView2.setAlpha(0.75f);
                        textView2.setBackgroundColor(Color.parseColor("#0F161823"));
                        int l = tp.l(this.st, 6.0f);
                        textView2.setPadding(l, 0, l, 0);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        int l2 = tp.l(this.st, 3.0f);
                        layoutParams.leftMargin = l2;
                        layoutParams.rightMargin = l2;
                        textView2.setLayoutParams(layoutParams);
                        textView2.getPaint().getTextBounds(optString, 0, optString.length(), new Rect());
                        i -= tp.k(this.st, r10.width()) + 20;
                        if (i >= 0) {
                            this.dm.addView(textView2);
                        } else if (this.dm.getChildCount() <= 0) {
                            this.dm.setVisibility(8);
                        }
                    }
                    i3++;
                }
            } else {
                this.dm.setVisibility(8);
            }
        }
        if (this.m != null && this.v != null) {
            float f = this.qj;
            if (f <= 0.0f) {
                LinearLayout linearLayout = this.lg;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                this.m.setVisibility(8);
                this.v.setVisibility(8);
            } else {
                if (f > 5.0f) {
                    f = 5.0f;
                }
                this.qj = f;
                this.v.setText(new DecimalFormat(".0").format(this.qj));
                this.m.setRating(this.qj);
                this.m.st(tp.l(this.st, 16.0f), tp.l(this.st, 15.0f));
                this.m.st(tp.l(this.st, 3.0f), 0, tp.l(this.st, 3.0f), 0);
                this.m.st();
            }
        }
        if (this.sl != null) {
            if (TextUtils.isEmpty(this.i)) {
                str = String.format("版本号：%1$s", "暂无");
            } else {
                str = String.format("版本号：%1$s", this.i);
            }
            if (i2 == 2) {
                TextPaint paint = this.sl.getPaint();
                Rect rect = new Rect();
                paint.getTextBounds(str, 0, str.length(), rect);
                double m = tp.m(this.st);
                int width2 = (((int) (m - (0.4d * m))) - rect.width()) - tp.l(this.st, 106.0f);
                TextView textView3 = this.ax;
                if (textView3 != null) {
                    TextPaint paint2 = textView3.getPaint();
                    String charSequence = this.ax.getText().toString();
                    paint2.getTextBounds(charSequence, 0, charSequence.length(), rect);
                    width2 -= rect.width();
                }
                TextView textView4 = this.mi;
                if (textView4 != null) {
                    TextPaint paint3 = textView4.getPaint();
                    String charSequence2 = this.mi.getText().toString();
                    paint3.getTextBounds(charSequence2, 0, charSequence2.length(), rect);
                    width2 -= rect.width();
                }
                TextView textView5 = this.e;
                if (textView5 != null) {
                    TextPaint paint4 = textView5.getPaint();
                    String charSequence3 = this.e.getText().toString();
                    paint4.getTextBounds(charSequence3, 0, charSequence3.length(), rect);
                    width2 -= rect.width();
                }
                if (this.ek != null && !TextUtils.isEmpty(this.x)) {
                    TextPaint paint5 = this.ek.getPaint();
                    String charSequence4 = this.ek.getText().toString();
                    paint5.getTextBounds(charSequence4, 0, TextUtils.isEmpty(charSequence4) ? 0 : charSequence4.length(), rect);
                    width2 -= rect.width();
                }
                if (width2 <= 0) {
                    ((LinearLayout.LayoutParams) this.sl.getLayoutParams()).weight = 1.0f;
                }
            }
            if (i2 == 1) {
                this.sl.setText(str);
            }
        } else {
            str = "";
        }
        TextView textView6 = this.t;
        if (textView6 != null) {
            textView6.setSelected(true);
            if (TextUtils.isEmpty(this.c)) {
                format = String.format("开发者：%1$s", "补充中，可于应用官网查看");
            } else {
                format = String.format("开发者：%1$s", this.c);
            }
            if (i2 == 2) {
                format = format + "  " + str;
            }
            this.t.setText(format);
        }
    }

    public l re(String str) {
        this.p = str;
        return this;
    }

    private LinearLayout ix(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view) {
        if (i == 0) {
            st(i, (ViewGroup) linearLayout2);
            if (!TextUtils.isEmpty(this.p)) {
                View imageView = new ImageView(this.st);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(tp.l(this.st, 0.5f), tp.l(this.st, 9.0f));
                layoutParams.leftMargin = tp.l(this.st, 8.0f);
                layoutParams.gravity = 17;
                imageView.setLayoutParams(layoutParams);
                imageView.setBackgroundColor(Color.parseColor("#D8D8D8"));
                linearLayout2.addView(imageView);
            }
        }
        int l = tp.l(this.st, 8.0f);
        st(linearLayout2, l);
        ix(linearLayout2, l);
        return st(i, linearLayout, i2, linearLayout2, view, l);
    }

    private LinearLayout st(int i, LinearLayout linearLayout, LinearLayout linearLayout2, int i2) {
        this.eb = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        if (i == 0) {
            layoutParams.topMargin = tp.l(this.st, 16.0f);
            int l = tp.l(this.st, 25.0f);
            layoutParams.leftMargin = l;
            layoutParams.rightMargin = l;
        } else {
            layoutParams.topMargin = tp.l(this.st, 14.0f);
        }
        this.eb.setLayoutParams(layoutParams);
        TextView textView = this.eb;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.eb.setTextColor(Color.parseColor("#161823"));
        this.eb.setTextSize(18.0f);
        this.eb.setGravity(17);
        this.eb.setTypeface(null, 1);
        linearLayout2.addView(this.eb);
        this.re = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = tp.l(this.st, 5.0f);
        this.re.setLayoutParams(layoutParams2);
        this.re.setEllipsize(truncateAt);
        this.re.setSingleLine(true);
        this.re.setAlpha(0.5f);
        this.re.setTextColor(Color.parseColor("#161823"));
        this.re.setTextSize(14.0f);
        this.re.setGravity(17);
        linearLayout2.addView(this.re);
        return ix(i, linearLayout, linearLayout2, i2);
    }

    private void ix(LinearLayout linearLayout, int i) {
        linearLayout.addView(eb());
        this.mi = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.mi.setLayoutParams(layoutParams);
        this.mi.setAlpha(0.75f);
        this.mi.setTextColor(Color.parseColor("#66161823"));
        if (this.st.getResources().getConfiguration().orientation == 2) {
            this.mi.setTextSize(10.0f);
        } else {
            this.mi.setTextSize(12.0f);
        }
        this.mi.setText("权限");
        linearLayout.addView(this.mi);
    }

    private LinearLayout ix(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.st);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(Color.parseColor("#99000000"));
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.st);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        this.z = new RelativeLayout(this.st);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(tp.l(this.st, 8.0f));
        this.z.setBackground(gradientDrawable);
        this.z.setLayoutParams(layoutParams2);
        linearLayout.addView(this.z);
        return st(i, linearLayout);
    }

    private LinearLayout st(int i, LinearLayout linearLayout, int i2) {
        int or = jf.ix().or();
        boolean lk = jf.ix().lk();
        if (lk && or == 1) {
            this.iy = new ShakeButton(this.st);
        } else if (lk && or == 2) {
            this.iy = new ShineButton(this.st);
        } else {
            this.iy = new Button(this.st);
        }
        this.iy.setId(View.generateViewId());
        LinearLayout linearLayout2 = new LinearLayout(this.st);
        linearLayout2.setId(View.generateViewId());
        View view = new View(this.st);
        view.setId(View.generateViewId());
        TextView textView = new TextView(this.st);
        this.t = textView;
        textView.setId(View.generateViewId());
        if (i == 1) {
            st(i, this.z);
        } else {
            st(tp.l(this.st, 89.0f), i);
        }
        return st(i, linearLayout, i2, linearLayout2, view);
    }

    private LinearLayout st(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(2, linearLayout2.getId());
        if (i == 1) {
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        } else {
            int l = tp.l(this.st, 16.0f);
            layoutParams.leftMargin = l;
            layoutParams.rightMargin = l;
        }
        layoutParams.topMargin = tp.l(this.st, 3.0f);
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setGravity(17);
        this.t.setTextColor(Color.parseColor("#4D161823"));
        if (i == 0) {
            this.t.setTextSize(10.0f);
        } else {
            this.t.setTextSize(12.0f);
        }
        this.t.setLayoutParams(layoutParams);
        this.z.addView(this.t);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = i2;
        layoutParams2.rightMargin = i2;
        if (i == 1) {
            layoutParams2.topMargin = tp.l(this.st, 9.0f);
        } else {
            layoutParams2.topMargin = tp.l(this.st, 2.0f);
            layoutParams2.bottomMargin = tp.l(this.st, 20.0f);
        }
        if (i == 1) {
            layoutParams2.addRule(2, view.getId());
        } else {
            layoutParams2.addRule(12);
            layoutParams2.addRule(14);
        }
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setGravity(1);
        return ix(i, linearLayout, i2, linearLayout2, view);
    }

    public void ix() {
        if (this.st == null) {
            this.st = jf.getContext();
        }
        this.ix.clear();
        this.ix.push(this.k);
        this.ix.push(this.eb);
        this.ix.push(this.re);
        this.ix.push(this.dm);
        this.ix.push(this.lg);
        mi();
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.l.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.this.wy == null) {
                    return;
                }
                l.this.wy.eb(l.this);
            }
        });
        if (this.ek != null && !TextUtils.isEmpty(this.x)) {
            this.ek.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.l.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (l.this.wy != null) {
                        l.this.wy.re(l.this);
                    }
                }
            });
        }
        this.mi.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.l.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.this.wy != null) {
                    l.this.wy.ix(l.this);
                }
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.l.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.this.wy != null) {
                    l.this.wy.l(l.this);
                }
            }
        });
        this.ax.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.l.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.this.wy != null) {
                    l.this.wy.k(l.this);
                }
            }
        });
        this.iy.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.l.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.this.wy != null) {
                    l.this.wy.st(l.this);
                }
            }
        });
    }

    public l ix(String str) {
        this.g = str;
        return this;
    }

    private void st(LinearLayout linearLayout, int i) {
        this.e = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.e.setLayoutParams(layoutParams);
        this.e.setAlpha(0.75f);
        this.e.setTextColor(Color.parseColor("#66161823"));
        if (this.st.getResources().getConfiguration().orientation == 2) {
            this.e.setTextSize(10.0f);
        } else {
            this.e.setTextSize(12.0f);
        }
        this.e.setText("功能");
        linearLayout.addView(this.e);
    }

    private LinearLayout st(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view, int i3) {
        linearLayout2.addView(eb());
        this.ax = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i3;
        this.ax.setLayoutParams(layoutParams);
        this.ax.setAlpha(0.75f);
        this.ax.setTextColor(Color.parseColor("#66161823"));
        if (this.st.getResources().getConfiguration().orientation == 2) {
            this.ax.setTextSize(10.0f);
        } else {
            this.ax.setTextSize(12.0f);
        }
        this.ax.setText("隐私");
        linearLayout2.addView(this.ax);
        if (!TextUtils.isEmpty(this.x)) {
            linearLayout2.addView(eb());
            this.ek = new TextView(this.st);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
            this.ek.setLayoutParams(layoutParams2);
            this.ek.setAlpha(0.75f);
            this.ek.setTextColor(Color.parseColor("#66161823"));
            if (this.st.getResources().getConfiguration().orientation == 2) {
                this.ek.setTextSize(10.0f);
            } else {
                this.ek.setTextSize(12.0f);
            }
            this.ek.setText("备案");
            linearLayout2.addView(this.ek);
        }
        this.z.addView(linearLayout2);
        if (i == 0) {
            return linearLayout;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, tp.l(this.st, 1.0f));
        layoutParams3.topMargin = tp.l(this.st, 12.0f);
        layoutParams3.addRule(2, this.iy.getId());
        view.setLayoutParams(layoutParams3);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        this.z.addView(view);
        st(i2, i);
        return linearLayout;
    }

    public l l(String str) {
        this.dw = str;
        return this;
    }

    private LinearLayout st(int i, LinearLayout linearLayout) {
        if (i == 0) {
            this.l = new ImageView(this.st);
            int l = tp.l(this.st, 28.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(l, l);
            int l2 = tp.l(this.st, 36.0f);
            layoutParams.topMargin = l2;
            layoutParams.rightMargin = l2;
            layoutParams.leftMargin = l2;
            layoutParams.bottomMargin = l2;
            layoutParams.addRule(10);
            layoutParams.addRule(21);
            layoutParams.addRule(11);
            this.l.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.l.setLayoutParams(layoutParams);
            this.l.setMaxHeight(l);
            this.l.setMaxWidth(l);
            this.l.setMinimumHeight(l);
            this.l.setMinimumWidth(l);
            com.byazt.jm.ix ixVar = new com.byazt.jm.ix(tp.l(this.st, 28.0f));
            ixVar.st(Color.parseColor("#66161823"));
            float l3 = tp.l(this.st, 2.0f);
            ixVar.st(l3);
            com.byazt.jm.l lVar = new com.byazt.jm.l(tp.l(this.st, 12.0f));
            lVar.st(-1);
            lVar.st(l3);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{ixVar, lVar});
            layerDrawable.setLayerInset(0, 0, 0, 0, 0);
            int l4 = tp.l(this.st, 8.0f);
            layerDrawable.setLayerInset(1, l4, l4, l4, l4);
            this.l.setImageDrawable(layerDrawable);
            this.z.addView(this.l);
        }
        return linearLayout;
    }

    private void st(int i, ViewGroup viewGroup) {
        this.sl = new TextView(this.st);
        if (i == 1) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            layoutParams.addRule(2, this.t.getId());
            int l = tp.l(this.st, 16.0f);
            layoutParams.leftMargin = l;
            layoutParams.rightMargin = l;
            layoutParams.topMargin = tp.l(this.st, 30.0f);
            this.sl.setLayoutParams(layoutParams);
            this.sl.setGravity(17);
        } else {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = GravityCompat.START;
            this.sl.setLayoutParams(layoutParams2);
        }
        this.sl.setEllipsize(TextUtils.TruncateAt.END);
        this.sl.setTextColor(Color.parseColor("#57161823"));
        if (i == 0) {
            this.sl.setTextSize(10.0f);
        } else {
            this.sl.setTextSize(12.0f);
        }
        viewGroup.addView(this.sl);
    }

    private void st(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        if (i2 == 1) {
            layoutParams.topMargin = tp.l(this.st, 14.0f);
            layoutParams.bottomMargin = tp.l(this.st, 46.0f);
            layoutParams.addRule(12);
        } else {
            layoutParams.topMargin = tp.l(this.st, 10.0f);
            layoutParams.bottomMargin = tp.l(this.st, 24.0f);
            layoutParams.addRule(2, this.t.getId());
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable.setCornerRadius(tp.l(this.st, 3.0f));
        this.iy.setBackground(gradientDrawable);
        this.iy.setGravity(17);
        this.iy.setText("立即下载");
        int l = tp.l(this.st, 13.0f);
        this.iy.setPadding(0, l, 0, l);
        this.iy.setTextColor(-1);
        this.iy.setLayoutParams(layoutParams);
        this.iy.setTextSize(15.0f);
        this.z.addView(this.iy);
        if (i2 != 1 || TextUtils.isEmpty(this.dw)) {
            return;
        }
        int l2 = tp.l(this.st, 60.0f);
        com.byazt.oi.ix ixVar = new com.byazt.oi.ix(this.st);
        this.f = ixVar;
        ixVar.st(OapsKey.KEY_SRC, this.dw);
        this.f.st("loop", "true");
        this.f.st("autoPlay", "true");
        this.f.st("width", String.valueOf(l2));
        this.f.st("height", String.valueOf(l2));
        this.f.st("scaleType", "fitXY");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(l2, l2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(3, this.iy.getId());
        layoutParams2.rightMargin = tp.l(this.st, 73.0f);
        layoutParams2.topMargin = -tp.l(this.st, 85.0f);
        this.f.st(layoutParams2);
        UgenLottieView lg = this.f.lg();
        if (lg == null) {
            return;
        }
        this.f.ix();
        this.z.addView(lg);
    }

    private View st(RelativeLayout relativeLayout) {
        View view = new View(this.st);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, tp.l(this.st, 1.0f));
        layoutParams.addRule(3, relativeLayout.getId());
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        view.setId(View.generateViewId());
        this.z.addView(view);
        return view;
    }

    public l st(String str) {
        this.q = str;
        return this;
    }

    public l st(JSONArray jSONArray) {
        this.gi = jSONArray;
        return this;
    }

    public l st(float f) {
        this.qj = f;
        return this;
    }

    public l st(st stVar) {
        this.wy = stVar;
        return this;
    }
}
