package com.byazt.ax;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.qc.SSWebView;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends AlertDialog {
    public static volatile AtomicInteger l = new AtomicInteger(0);
    public Button dm;
    public Context eb;
    public String ix;
    public SSWebView k;
    public st lg;
    public Button mi;
    public ImageView re;
    public String st;

    public interface st {
        void ix(Dialog dialog);

        void l(Dialog dialog);

        void st(Dialog dialog);
    }

    public eb(Context context, String str, String str2, String str3) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.eb = context;
        this.st = str;
        this.ix = str3;
        if (TextUtils.isEmpty(str) || !(this.st.startsWith("https") || this.st.startsWith("http"))) {
            this.st = str2;
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        l.set(0);
        st stVar = this.lg;
        if (stVar != null) {
            stVar.ix(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.eb == null) {
            this.eb = jf.getContext();
        }
        st();
    }

    private View st(int i) {
        LinearLayout linearLayout = new LinearLayout(this.eb);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams);
        View view = new View(this.eb);
        LinearLayout.LayoutParams layoutParams2 = i == 0 ? new LinearLayout.LayoutParams(0, -1) : new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 0.38f;
        view.setLayoutParams(layoutParams2);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(this.eb);
        LinearLayout.LayoutParams layoutParams3 = i == 0 ? new LinearLayout.LayoutParams(0, -1) : new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.62f;
        layoutParams3.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(tp.l(this.eb, 8.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams3);
        linearLayout.addView(linearLayout2);
        RelativeLayout relativeLayout = new RelativeLayout(this.eb);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(this.eb);
        this.re = imageView;
        imageView.setMaxHeight(tp.l(this.eb, 46.0f));
        this.re.setMaxWidth(tp.l(this.eb, 46.0f));
        this.re.setMinimumHeight(tp.l(this.eb, 46.0f));
        this.re.setMinimumWidth(tp.l(this.eb, 46.0f));
        this.re.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        com.byazt.jm.l lVar = new com.byazt.jm.l(tp.l(this.eb, 14.0f));
        lVar.st(-16777216);
        lVar.st(tp.l(this.eb, 2.0f));
        this.re.setImageDrawable(lVar);
        relativeLayout.addView(this.re);
        TextView textView = new TextView(this.eb);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams4.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText(this.ix);
        textView.setLayoutParams(layoutParams4);
        relativeLayout.addView(textView);
        linearLayout2.addView(relativeLayout);
        View view2 = new View(this.eb);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.eb, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view2);
        this.k = new SSWebView(this.eb);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams5.weight = 1.0f;
        this.k.setLayoutParams(layoutParams5);
        linearLayout2.addView(this.k);
        View view3 = new View(this.eb);
        view3.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.eb, 1.0f)));
        view3.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view3);
        LinearLayout linearLayout3 = new LinearLayout(this.eb);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout3.setOrientation(0);
        int l2 = tp.l(this.eb, 16.0f);
        linearLayout3.setPadding(l2, l2, l2, l2);
        linearLayout3.setLayoutParams(layoutParams6);
        linearLayout2.addView(linearLayout3);
        this.dm = new Button(this.eb);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        int l3 = tp.l(this.eb, 7.0f);
        layoutParams7.leftMargin = l3;
        layoutParams7.rightMargin = l3;
        layoutParams7.weight = 1.0f;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(tp.l(this.eb, 3.0f));
        gradientDrawable2.setStroke(tp.l(this.eb, 0.5f), Color.parseColor("#E0161823"));
        this.dm.setBackground(gradientDrawable2);
        int l4 = tp.l(this.eb, 12.0f);
        this.dm.setText("上一步");
        this.dm.setPadding(0, l4, 0, l4);
        this.dm.setTextColor(Color.parseColor("#A8161823"));
        this.dm.setLayoutParams(layoutParams7);
        linearLayout3.addView(this.dm);
        this.mi = new Button(this.eb);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2);
        layoutParams8.leftMargin = l3;
        layoutParams8.rightMargin = l3;
        layoutParams8.weight = 1.0f;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable3.setCornerRadius(tp.l(this.eb, 3.0f));
        this.mi.setBackground(gradientDrawable3);
        this.mi.setText("立即下载");
        this.mi.setPadding(0, l4, 0, l4);
        this.mi.setTextColor(-1);
        this.mi.setLayoutParams(layoutParams8);
        linearLayout3.addView(this.mi);
        if (i == 0) {
            return linearLayout;
        }
        View view4 = new View(this.eb);
        view4.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.eb, 34.0f)));
        linearLayout2.addView(view4);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void st() {
        if (this.eb.getResources().getConfiguration().orientation == 1) {
            setContentView(st(1));
        } else {
            setContentView(st(0));
        }
        this.re.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.eb.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                eb.l.set(0);
                if (eb.this.lg != null) {
                    eb.this.lg.ix(eb.this);
                }
            }
        });
        this.dm.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.eb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                eb.l.set(0);
                if (eb.this.lg != null) {
                    eb.this.lg.l(eb.this);
                }
            }
        });
        this.mi.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.eb.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                eb.l.set(0);
                if (eb.this.lg != null) {
                    eb.this.lg.st(eb.this);
                }
            }
        });
        this.k.setWebViewClient(new com.byazt.uq.k(this.eb, null, 0 == true ? 1 : 0) { // from class: com.byazt.ax.eb.4
            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (webView == null) {
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(str)) {
                        return true;
                    }
                    String scheme = Uri.parse(str).getScheme();
                    if (TextUtils.isEmpty(scheme)) {
                        return true;
                    }
                    String lowerCase = scheme.toLowerCase(Locale.ROOT);
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, WebResourceRequest webResourceRequest) {
                this.dm = eb.l;
                return super.st(webView, webResourceRequest);
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, String str) {
                this.dm = eb.l;
                return super.st(webView, str);
            }
        });
        this.k.setJavaScriptEnabled(true);
        this.k.setDisplayZoomControls(false);
        this.k.setCacheMode(2);
        this.k.loadUrl(this.st);
    }

    public eb st(st stVar) {
        this.lg = stVar;
        return this;
    }
}
