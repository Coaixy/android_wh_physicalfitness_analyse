package com.byazt.vr;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.cvx.t;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 188, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends Dialog {
    public String dm;
    public Activity eb;
    public l ix;
    public boolean k;
    public boolean l;
    public String lg;
    public String mi;
    public String re;
    public k st;

    @com.byazt.od.st(st = {0, 1, 188, 163})
    public static class st {
        public l dm;
        public String eb;
        public String ix;
        public String k;
        public String l;
        public k mi;
        public boolean re;
        public Activity st;

        public st(Activity activity) {
            this.st = activity;
        }

        public st ix(String str) {
            this.l = str;
            return this;
        }

        public st k(String str) {
            this.eb = str;
            return this;
        }

        public st l(String str) {
            this.k = str;
            return this;
        }

        public st st(String str) {
            this.ix = str;
            return this;
        }

        public st st(boolean z) {
            this.re = z;
            return this;
        }

        public st st(k kVar) {
            this.mi = kVar;
            return this;
        }

        public st st(l lVar) {
            this.dm = lVar;
            return this;
        }

        public eb st() {
            return new eb(this.st, this.ix, this.l, this.k, this.eb, this.re, this.mi, this.dm);
        }
    }

    public eb(@NonNull Activity activity, String str, String str2, String str3, String str4, boolean z, @NonNull k kVar, l lVar) {
        super(activity);
        this.eb = activity;
        this.st = kVar;
        this.re = str;
        this.mi = str2;
        this.dm = str3;
        this.lg = str4;
        this.ix = lVar;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCanceledOnTouchOutside(z);
        st(this.eb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delete() {
        this.k = true;
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.eb.isFinishing()) {
            this.eb.finish();
        }
        if (this.l) {
            this.st.st();
        } else if (this.k) {
            this.ix.delete();
        } else {
            this.st.ix();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        dismiss();
    }

    private void st(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(st(context, 290), -2);
        linearLayout2.setBackgroundColor(Color.parseColor("#ffffff"));
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setBackground(st(context, "#ffffff", 4));
        linearLayout2.setOrientation(1);
        int st2 = st(context, 16);
        TextView textView = new TextView(context);
        textView.setTextSize(2, 16.0f);
        textView.setText("是否在WiFi环境下恢复下载？");
        textView.setTextColor(Color.parseColor("#222222"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(st2, st2, st2, st2);
        textView.setLayoutParams(layoutParams3);
        if (!TextUtils.isEmpty(this.re)) {
            textView.setText(this.re);
        }
        linearLayout2.addView(textView);
        LinearLayout linearLayout3 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = st(context, 26);
        layoutParams4.bottomMargin = st2;
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutParams(layoutParams4);
        TextView textView2 = new TextView(context);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(st(context, 70), st(context, 33)));
        textView2.setText("管理");
        textView2.setTextColor(Color.parseColor("#CFCFCF"));
        textView2.setTextSize(2, 13.0f);
        textView2.setGravity(17);
        if (!TextUtils.isEmpty(this.lg)) {
            textView2.setText(this.lg);
            linearLayout3.addView(textView2);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.vr.eb.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    eb.this.delete();
                }
            });
        }
        LinearLayout linearLayout4 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout4.setOrientation(0);
        layoutParams5.rightMargin = st(context, 16);
        linearLayout4.setGravity(5);
        linearLayout4.setLayoutParams(layoutParams5);
        TextView textView3 = new TextView(context);
        textView3.setLayoutParams(new LinearLayout.LayoutParams(st(context, 70), st(context, 33)));
        textView3.setTextColor(Color.parseColor("#CFCFCF"));
        textView3.setText("不，谢谢");
        textView3.setTextSize(2, 13.0f);
        textView3.setGravity(17);
        if (!TextUtils.isEmpty(this.dm)) {
            textView3.setText(this.dm);
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.vr.eb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                eb.this.ix();
            }
        });
        linearLayout4.addView(textView3);
        TextView textView4 = new TextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(st(context, 70), st(context, 33));
        layoutParams6.leftMargin = st(context, 8);
        layoutParams6.gravity = 5;
        textView4.setLayoutParams(layoutParams6);
        textView4.setTextColor(Color.parseColor("#ffffff"));
        textView4.setTextSize(2, 13.0f);
        textView4.setText("好的");
        textView4.setGravity(17);
        if (!TextUtils.isEmpty(this.mi)) {
            textView4.setText(this.mi);
        }
        textView4.setBackground(st(context, "#2A90D7", 2));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.vr.eb.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                eb.this.st();
            }
        });
        linearLayout4.addView(textView4);
        linearLayout3.addView(linearLayout4);
        linearLayout2.addView(linearLayout3);
        linearLayout.addView(linearLayout2);
        setContentView(linearLayout);
    }

    private static GradientDrawable st(Context context, String str, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setCornerRadius(st(context, i));
        return gradientDrawable;
    }

    private static int st(Context context, int i) {
        return t.st(context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        this.l = true;
        dismiss();
    }
}
