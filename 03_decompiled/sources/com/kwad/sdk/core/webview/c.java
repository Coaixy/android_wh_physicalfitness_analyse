package com.kwad.sdk.core.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.cd;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends WebView {
    private boolean bbc;
    private com.kwad.sdk.core.webview.a.a bbd;

    public c(Context context) {
        super(cn(context));
        this.bbc = true;
        init();
    }

    private static Context cn(Context context) {
        Context eL = m.eL(context);
        if (m.eO(eL)) {
            return eL;
        }
        ((com.kwad.sdk.service.a.e) ServiceProvider.get(com.kwad.sdk.service.a.e.class)).gatherException(new IllegalArgumentException("KSApiWebView context not except--context:" + eL.getClass().getName() + "--classloader:" + eL.getClass().getClassLoader() + "--context2:" + m.eL(ServiceProvider.TU()).getClass().getName()));
        return m.eL(ServiceProvider.TU());
    }

    private void init() {
        cd.b(this);
        com.kwad.sdk.core.webview.a.a aVar = new com.kwad.sdk.core.webview.a.a();
        this.bbd = aVar;
        setWebViewClient(aVar);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.bbc) {
            release();
        }
    }

    public final void release() {
        try {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this);
            }
            removeAllViews();
            super.destroy();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    public void setEnableDestroy(boolean z) {
        this.bbc = z;
    }

    public void setNeedHybridLoad(boolean z) {
        this.bbd.setNeedHybridLoad(z);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(cn(context), attributeSet);
        this.bbc = true;
        init();
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(cn(context), attributeSet, i);
        this.bbc = true;
        init();
    }

    @RequiresApi(api = 21)
    public c(Context context, AttributeSet attributeSet, int i, int i2) {
        super(cn(context), attributeSet, i, i2);
        this.bbc = true;
        init();
    }

    public c(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(cn(context), attributeSet, i, z);
        this.bbc = true;
        init();
    }
}
