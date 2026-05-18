package com.miui.zeus.mimo.sdk.ad.template;

import android.webkit.JavascriptInterface;
import com.miui.zeus.mimo.sdk.ad.template.TemplateAdWebView;
import com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler;
import com.tencent.smtt.sdk.TbsListener;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TemplateJavaScriptHandler extends BaseJavaScriptHandler {

    /* renamed from: a, reason: collision with root package name */
    public TemplateAdWebView.d f6619a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{81, this});
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6621a;

        public b(String str) {
            this.f6621a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DOWNLOAD_THROWABLE), this});
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{82, this});
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{112, this});
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{122, this});
        }
    }

    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6625a;

        public f(int i) {
            this.f6625a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED), this});
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY), this});
        }
    }

    public TemplateJavaScriptHandler(TemplateAdWebView.d dVar) {
        this.f6619a = dVar;
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void cancelDownloadAppDirectly() {
        NCall.IV(new Object[]{83, this});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public boolean checkAppInstall() {
        return NCall.IZ(new Object[]{84, this});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void clickAppIntroduction() {
        NCall.IV(new Object[]{86, this});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void clickAppPermission() {
        NCall.IV(new Object[]{87, this});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void clickAppPrivacy() {
        NCall.IV(new Object[]{88, this});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void onClick(String str) {
        NCall.IV(new Object[]{89, this, str});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void onClose() {
        NCall.IV(new Object[]{90, this});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public void onVolumeStatusChanged(int i) {
        NCall.IV(new Object[]{91, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.view.BaseJavaScriptHandler
    @JavascriptInterface
    public boolean checkAppInstall(String str) {
        return NCall.IZ(new Object[]{85, this, str});
    }
}
