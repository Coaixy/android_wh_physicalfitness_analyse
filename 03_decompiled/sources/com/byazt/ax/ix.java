package com.byazt.ax;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.qc.SSWebView;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 13})
@SuppressLint({"SetJavaScriptEnabled"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends AlertDialog {
    public static volatile AtomicInteger ix = new AtomicInteger(0);
    public String dm;
    public ImageView eb;
    public Button k;
    public Button l;
    public st lg;
    public String m;
    public SSWebView mi;
    public ListView re;
    public List<l> sl;
    public Context st;
    public boolean t;
    public HashMap<String, String> v;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 293})
    /* renamed from: com.byazt.ax.ix$ix, reason: collision with other inner class name */
    public class C0108ix extends ArrayAdapter<l> {

        @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 2115})
        /* renamed from: com.byazt.ax.ix$ix$st */
        public class st {
            public TextView ix;
            public ImageView k;
            public TextView l;

            public st() {
            }
        }

        public C0108ix(Context context, int i, List<l> list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            st stVar;
            View view2;
            l lVar = (l) getItem(i);
            if (view == null) {
                RelativeLayout relativeLayout = new RelativeLayout(ix.this.st);
                relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                relativeLayout.setPadding(0, 0, 0, tp.l(ix.this.st, 17.0f));
                TextView textView = new TextView(ix.this.st);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                int l = tp.l(ix.this.st, 16.0f);
                layoutParams.leftMargin = l;
                layoutParams.rightMargin = l;
                textView.setGravity(16);
                textView.setId(View.generateViewId());
                textView.setTextColor(Color.parseColor("#161823"));
                textView.setTextSize(16.0f);
                textView.setTypeface(null, 1);
                textView.setPadding(0, tp.l(ix.this.st, 19.0f), 0, 0);
                textView.setLayoutParams(layoutParams);
                relativeLayout.addView(textView);
                ImageView imageView = new ImageView(ix.this.st);
                imageView.setId(View.generateViewId());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(l, l);
                layoutParams2.topMargin = tp.l(ix.this.st, 7.0f);
                layoutParams2.addRule(3, textView.getId());
                layoutParams2.addRule(5, textView.getId());
                i.st(ix.this.st, "tt_open_app_detail_list_item", (View) imageView);
                imageView.setLayoutParams(layoutParams2);
                relativeLayout.addView(imageView);
                TextView textView2 = new TextView(ix.this.st);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.leftMargin = tp.l(ix.this.st, 8.0f);
                layoutParams3.topMargin = tp.l(ix.this.st, 6.0f);
                layoutParams3.addRule(3, textView.getId());
                layoutParams3.addRule(1, imageView.getId());
                textView2.setLayoutParams(layoutParams3);
                textView2.setTextColor(Color.parseColor("#161823"));
                textView2.setTextSize(13.0f);
                textView2.setAlpha(0.5f);
                textView2.setGravity(16);
                relativeLayout.addView(textView2);
                stVar = new st();
                stVar.ix = textView;
                stVar.l = textView2;
                stVar.k = imageView;
                relativeLayout.setTag(stVar);
                view2 = relativeLayout;
            } else {
                stVar = (st) view.getTag();
                view2 = view;
            }
            stVar.k.setVisibility(0);
            if ("补充中，可于应用官网查看".equals(lVar.st())) {
                stVar.k.setVisibility(4);
            }
            stVar.ix.setText(lVar.st());
            stVar.l.setText(lVar.ix());
            return view2;
        }
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 2330})
    public class l {
        public String ix;
        public String l;

        public l(String str, String str2) {
            this.ix = str;
            this.l = str2;
        }

        public String ix() {
            return this.l;
        }

        public String st() {
            return this.ix;
        }
    }

    public interface st {
        void ix(Dialog dialog);

        void l(Dialog dialog);

        void st(Dialog dialog);
    }

    public ix(Context context, String str) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.sl = new ArrayList();
        this.t = false;
        this.st = context;
        this.m = str;
    }

    private void eb() {
        if (this.st == null) {
            this.st = jf.getContext();
        }
        if (this.st.getResources().getConfiguration().orientation == 1) {
            setContentView(ix(1));
        } else {
            setContentView(ix(0));
        }
    }

    private LinearLayout ix(int i, LinearLayout linearLayout, LinearLayout linearLayout2) {
        if (i == 0) {
            return linearLayout;
        }
        View view = new View(this.st);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.st, 34.0f)));
        linearLayout2.addView(view);
        return linearLayout;
    }

    private void k() {
        if (this.st == null) {
            this.st = jf.getContext();
        }
        if (this.st.getResources().getConfiguration().orientation == 1) {
            setContentView(st(1));
        } else {
            setContentView(st(0));
        }
    }

    private LinearLayout l(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout2.setOrientation(0);
        int l2 = tp.l(this.st, 16.0f);
        linearLayout2.setPadding(l2, l2, l2, l2);
        linearLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(linearLayout2);
        this.k = new Button(this.st);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        int l3 = tp.l(this.st, 7.0f);
        layoutParams2.leftMargin = l3;
        layoutParams2.rightMargin = l3;
        layoutParams2.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(tp.l(this.st, 3.0f));
        gradientDrawable.setStroke(tp.l(this.st, 0.5f), Color.parseColor("#E0161823"));
        this.k.setBackground(gradientDrawable);
        int l4 = tp.l(this.st, 12.0f);
        this.k.setText("上一步");
        this.k.setPadding(0, l4, 0, l4);
        this.k.setTextColor(Color.parseColor("#A8161823"));
        this.k.setLayoutParams(layoutParams2);
        linearLayout2.addView(this.k);
        return st(i, linearLayout, relativeLayout, linearLayout2, l3, l4);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        ix.set(0);
        st stVar = this.lg;
        if (stVar != null) {
            stVar.ix(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ix();
        if (this.t) {
            eb();
        } else {
            k();
        }
        l();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    private View st(int i) {
        LinearLayout linearLayout = new LinearLayout(this.st);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams);
        View view = new View(this.st);
        LinearLayout.LayoutParams layoutParams2 = i == 0 ? new LinearLayout.LayoutParams(0, -1) : new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 0.38f;
        view.setLayoutParams(layoutParams2);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(this.st);
        LinearLayout.LayoutParams layoutParams3 = i == 0 ? new LinearLayout.LayoutParams(0, -1) : new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.62f;
        layoutParams3.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(tp.l(this.st, 8.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams3);
        linearLayout.addView(linearLayout2);
        RelativeLayout relativeLayout = new RelativeLayout(this.st);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        return st(i, linearLayout, linearLayout2, relativeLayout);
    }

    private View ix(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.st);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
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
        RelativeLayout relativeLayout = new RelativeLayout(this.st);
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
        relativeLayout.setBackground(gradientDrawable);
        relativeLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(relativeLayout);
        return st(i, linearLayout, relativeLayout);
    }

    private LinearLayout k(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        if (i == 0) {
            return linearLayout;
        }
        View view = new View(this.st);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.st, 34.0f)));
        relativeLayout.addView(view);
        return linearLayout;
    }

    public void l() {
        if (this.t) {
            st();
        } else {
            SSWebView sSWebView = this.mi;
            if (sSWebView != null) {
                sSWebView.setWebViewClient(new SSWebView.st());
            }
        }
        this.l.setVisibility(0);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.ix.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix.ix.set(0);
                if (ix.this.lg != null) {
                    ix.this.lg.st(ix.this);
                }
            }
        });
        this.eb.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.ix.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix.ix.set(0);
                if (ix.this.lg != null) {
                    ix.this.lg.ix(ix.this);
                }
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.ix.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix.ix.set(0);
                if (ix.this.lg != null) {
                    ix.this.lg.l(ix.this);
                }
            }
        });
        List<l> list = this.sl;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.re.setAdapter((ListAdapter) new C0108ix(this.st, 0, this.sl));
    }

    private LinearLayout ix(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        View view = new View(this.st);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.st, 1.0f)));
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        relativeLayout.addView(view);
        this.mi = new SSWebView(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        this.mi.setLayoutParams(layoutParams);
        relativeLayout.addView(this.mi);
        View view2 = new View(this.st);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.st, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        relativeLayout.addView(view2);
        return l(i, linearLayout, relativeLayout);
    }

    private LinearLayout st(int i, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout) {
        ImageView imageView = new ImageView(this.st);
        this.eb = imageView;
        imageView.setMaxHeight(tp.l(this.st, 46.0f));
        this.eb.setMaxWidth(tp.l(this.st, 46.0f));
        this.eb.setMinimumHeight(tp.l(this.st, 46.0f));
        this.eb.setMinimumWidth(tp.l(this.st, 46.0f));
        this.eb.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        com.byazt.jm.l lVar = new com.byazt.jm.l(tp.l(this.st, 14.0f));
        lVar.st(-16777216);
        lVar.st(tp.l(this.st, 2.0f));
        this.eb.setImageDrawable(lVar);
        relativeLayout.addView(this.eb);
        TextView textView = new TextView(this.st);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("权限列表");
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        linearLayout2.addView(relativeLayout);
        View view = new View(this.st);
        view.setId(View.generateViewId());
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, tp.l(this.st, 1.0f)));
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view);
        return st(i, linearLayout, st(linearLayout2, view));
    }

    public void ix() {
        if (TextUtils.isEmpty(this.m)) {
            st(this.v);
            return;
        }
        try {
            com.byazt.tmb.re eb = com.byazt.hv.st.eb(new JSONObject(this.m));
            if (eb != null) {
                HashMap<String, String> st2 = eb.st();
                this.v = st2;
                if (!st2.isEmpty()) {
                    this.t = false;
                    st(this.v);
                } else if (!TextUtils.isEmpty(eb.ix())) {
                    this.dm = eb.ix();
                    this.t = true;
                } else {
                    st(this.v);
                }
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private LinearLayout st(LinearLayout linearLayout, View view) {
        LinearLayout linearLayout2 = new LinearLayout(this.st);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, view.getId());
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2);
        this.re = new ListView(this.st);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        layoutParams2.topMargin = tp.l(this.st, 20.0f);
        int l2 = tp.l(this.st, 16.0f);
        this.re.setPadding(l2, 0, l2, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(2);
        gradientDrawable.setStroke(tp.l(this.st, 1.0f), Color.parseColor("#F0F0F0"));
        this.re.setDivider(gradientDrawable);
        this.re.setDividerHeight(tp.l(this.st, 24.0f));
        this.re.setSelector(new ColorDrawable(0));
        this.re.setLayoutParams(layoutParams2);
        linearLayout2.addView(this.re);
        View view2 = new View(this.st);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, tp.l(this.st, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view2);
        return linearLayout2;
    }

    private LinearLayout st(int i, LinearLayout linearLayout, LinearLayout linearLayout2) {
        LinearLayout linearLayout3 = new LinearLayout(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout3.setOrientation(0);
        int l2 = tp.l(this.st, 16.0f);
        linearLayout3.setPadding(l2, l2, l2, l2);
        linearLayout3.setLayoutParams(layoutParams);
        linearLayout2.addView(linearLayout3);
        this.k = new Button(this.st);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        int l3 = tp.l(this.st, 7.0f);
        layoutParams2.leftMargin = l3;
        layoutParams2.rightMargin = l3;
        layoutParams2.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(tp.l(this.st, 3.0f));
        gradientDrawable.setStroke(tp.l(this.st, 0.5f), Color.parseColor("#E0161823"));
        this.k.setBackground(gradientDrawable);
        int l4 = tp.l(this.st, 12.0f);
        this.k.setText("上一步");
        this.k.setPadding(0, l4, 0, l4);
        this.k.setTextColor(Color.parseColor("#A8161823"));
        this.k.setLayoutParams(layoutParams2);
        linearLayout3.addView(this.k);
        return st(l3, l4, linearLayout3, ix(i, linearLayout, linearLayout2));
    }

    private LinearLayout st(int i, int i2, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.l = new Button(this.st);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        layoutParams.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable.setCornerRadius(tp.l(this.st, 3.0f));
        this.l.setBackground(gradientDrawable);
        this.l.setText("立即下载");
        this.l.setPadding(0, i2, 0, i2);
        this.l.setTextColor(-1);
        this.l.setLayoutParams(layoutParams);
        linearLayout.addView(this.l);
        return linearLayout2;
    }

    private LinearLayout st(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        RelativeLayout relativeLayout2 = new RelativeLayout(this.st);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(this.st);
        this.eb = imageView;
        imageView.setMaxHeight(tp.l(this.st, 46.0f));
        this.eb.setMaxWidth(tp.l(this.st, 46.0f));
        this.eb.setMinimumHeight(tp.l(this.st, 46.0f));
        this.eb.setMinimumWidth(tp.l(this.st, 46.0f));
        this.eb.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        com.byazt.jm.l lVar = new com.byazt.jm.l(tp.l(this.st, 14.0f));
        lVar.st(-16777216);
        lVar.st(tp.l(this.st, 2.0f));
        this.eb.setImageDrawable(lVar);
        relativeLayout2.addView(this.eb);
        TextView textView = new TextView(this.st);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("权限列表");
        textView.setLayoutParams(layoutParams);
        relativeLayout2.addView(textView);
        relativeLayout.addView(relativeLayout2);
        return ix(i, linearLayout, relativeLayout);
    }

    private LinearLayout st(int i, LinearLayout linearLayout, RelativeLayout relativeLayout, LinearLayout linearLayout2, int i2, int i3) {
        return st(i2, i3, linearLayout2, k(i, linearLayout, relativeLayout));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void st() {
        this.mi.setWebViewClient(new com.byazt.uq.k(this.st, null, 0 == true ? 1 : 0) { // from class: com.byazt.ax.ix.1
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
                this.dm = ix.ix;
                return super.st(webView, webResourceRequest);
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, String str) {
                this.dm = ix.ix;
                return super.st(webView, str);
            }
        });
        this.mi.setJavaScriptEnabled(true);
        this.mi.setDisplayZoomControls(false);
        this.mi.setCacheMode(2);
        this.mi.loadUrl(this.dm);
    }

    private void st(HashMap<String, String> hashMap) {
        List<l> list = this.sl;
        if (list != null && list.size() > 0) {
            this.sl.clear();
        }
        if (this.sl == null) {
            this.sl = new ArrayList();
        }
        if (hashMap != null && hashMap.size() > 0) {
            for (String str : hashMap.keySet()) {
                this.sl.add(new l(str, hashMap.get(str)));
            }
            return;
        }
        this.sl.add(new l("补充中，可于应用官网查看", ""));
    }

    public ix st(st stVar) {
        this.lg = stVar;
        return this;
    }
}
