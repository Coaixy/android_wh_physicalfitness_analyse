package com.miui.zeus.mimo.sdk;

import android.webkit.ValueCallback;
import com.miui.zeus.mimo.sdk.ad.template.TemplateAdWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6710a;
    public final /* synthetic */ TemplateAdWebView b;

    public class a implements ValueCallback<String> {
        public a(f3 f3Var) {
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(String str) {
        }
    }

    public f3(TemplateAdWebView templateAdWebView, int i) {
        this.b = templateAdWebView;
        this.f6710a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.f6615a != null) {
            this.b.f6615a.evaluateJavascript(ijiami_1011.s.s.s.d(new byte[]{9, 4, 19, 80, 69, 0, 19, 12, 66, 68, 13, 5, 2, 9, 9, 83, 87, 0, 10, 58, 68, 95, 91, 19, 14, 0, 77}, "cee16c") + this.f6710a + ijiami_1011.s.s.s.d(new byte[]{75}, "b0773d"), new a(this));
        }
    }
}
