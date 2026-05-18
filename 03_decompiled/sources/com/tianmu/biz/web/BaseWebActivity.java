package com.tianmu.biz.web;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tianmu.R;
import com.tianmu.biz.utils.d1;
import com.tianmu.c.g.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class BaseWebActivity extends Activity implements DownloadListener, d {

    /* renamed from: a, reason: collision with root package name */
    protected com.tianmu.biz.web.a f10405a;
    protected com.tianmu.biz.web.b b;
    protected WebView c;
    protected FrameLayout d;
    protected TextView e;
    protected RelativeLayout f;
    protected RelativeLayout g;
    protected ProgressBar h;
    protected LinearLayout i;
    protected FrameLayout j;
    private boolean k;
    protected View l;
    private TextView m;
    protected View n;
    private PopupWindow o;

    public class a extends com.tianmu.biz.listener.a {
        final BaseWebActivity d;

        public a(BaseWebActivity baseWebActivity) {
            this.d = baseWebActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.finish();
        }
    }

    public class b extends com.tianmu.biz.listener.a {
        final BaseWebActivity d;

        public b(BaseWebActivity baseWebActivity) {
            this.d = baseWebActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.a(view);
        }
    }

    public class c extends com.tianmu.biz.listener.a {
        final BaseWebActivity d;

        public c(BaseWebActivity baseWebActivity) {
            this.d = baseWebActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            String webUrl = this.d.getWebUrl();
            try {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(Uri.parse(webUrl));
                intent.setFlags(268435456);
                this.d.startActivity(intent);
                this.d.o.dismiss();
            } catch (Exception unused) {
                d1.a("无法打开链接" + webUrl);
            }
        }
    }

    private void d() {
        a aVar = new a(this);
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(aVar);
        }
        this.n.setOnClickListener(new b(this));
    }

    public abstract com.tianmu.biz.web.a a();

    public abstract com.tianmu.biz.web.b b();

    public void c() {
        WebView webView;
        if (!this.k || (webView = this.c) == null) {
            return;
        }
        this.k = false;
        try {
            webView.loadUrl(getWebUrl());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract String getWebUrl();

    public void initData() {
        this.k = true;
        this.f10405a = a();
        com.tianmu.biz.web.b b2 = b();
        this.b = b2;
        e.a(this.c, b2, this.f10405a, this);
    }

    public void initView() {
        this.i = (LinearLayout) findViewById(l.b);
        this.j = (FrameLayout) findViewById(l.c);
        this.l = findViewById(l.d);
        FrameLayout frameLayout = (FrameLayout) findViewById(l.e);
        this.d = (FrameLayout) findViewById(l.f);
        try {
            WebView webView = new WebView(getApplicationContext());
            this.c = webView;
            frameLayout.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.c == null) {
            d1.a("设备暂不支持WebView");
            finish();
            return;
        }
        this.e = (TextView) findViewById(l.g);
        this.f = (RelativeLayout) findViewById(l.h);
        this.g = (RelativeLayout) findViewById(l.i);
        this.h = (ProgressBar) findViewById(l.j);
        this.m = (TextView) findViewById(l.k);
        View findViewById = findViewById(l.l);
        this.n = findViewById;
        findViewById.setVisibility(isShowOpenSysWebBtn() ? 0 : 8);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        com.tianmu.biz.web.a aVar = this.f10405a;
        if (aVar != null) {
            aVar.a(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.tianmu.biz.web.a aVar = this.f10405a;
        if (aVar == null || !aVar.a()) {
            WebView webView = this.c;
            if (webView == null || !webView.canGoBack()) {
                super.onBackPressed();
            } else {
                this.c.goBack();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(l.f10603a);
        initView();
        d();
        initData();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        e.b(this.c);
        this.c = null;
        com.tianmu.biz.web.b bVar = this.b;
        if (bVar != null) {
            bVar.a();
            this.b = null;
        }
        com.tianmu.biz.web.a aVar = this.f10405a;
        if (aVar != null) {
            aVar.b();
            this.f10405a = null;
        }
        super.onDestroy();
        PopupWindow popupWindow = this.o;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.o.dismiss();
    }

    public void a(int i, int i2) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(i);
        }
        TextView textView2 = this.m;
        if (textView2 != null) {
            textView2.setVisibility(0);
            this.m.setText(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        View inflate = LayoutInflater.from(this).inflate(R.layout.tianmu_more_pop_activity_detail, (ViewGroup) frameLayout, false);
        PopupWindow popupWindow = new PopupWindow(inflate, -2, -2);
        this.o = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.o.setFocusable(true);
        this.o.setBackgroundDrawable(new ColorDrawable());
        ((TextView) inflate.findViewById(R.id.tianmu_more_pop_web_browser)).setOnClickListener(new c(this));
        this.o.showAsDropDown(view, this.n.getWidth() - frameLayout.getWidth(), 0);
    }
}
