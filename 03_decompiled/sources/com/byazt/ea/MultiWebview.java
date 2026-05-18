package com.byazt.ea;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.byazt.hd.lg;
import com.byazt.pn.ix;
import com.byazt.pn.l;
import com.byazt.pn.st;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 321, 782})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class MultiWebview extends FrameLayout implements com.byazt.pn.st {
    public static int eb = 1;
    public static com.byazt.qc.st k;
    public Deque<l> dm;
    public volatile l ix;
    public WebViewImpl l;
    public Map<l, Set<String>> lg;
    public st.InterfaceC0248st mi;
    public long re;
    public final AtomicInteger st;

    public MultiWebview(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.l == null) {
            return;
        }
        removeAllViews();
        setBackground(null);
        try {
            this.l.getView().setId(2064056317);
        } catch (Throwable unused) {
        }
        addView(this.l.getView(), new FrameLayout.LayoutParams(-1, -1));
        this.dm.add(this.l);
        this.ix = this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l mi() {
        if (this.dm.size() < 2) {
            this.ix = this.l;
            return null;
        }
        l pollLast = this.dm.pollLast();
        if (pollLast != null) {
            removeView(pollLast.getView());
            pollLast.destroy();
            this.lg.remove(pollLast);
        }
        l last = this.dm.getLast();
        if (last != null) {
            last.setVisibility(0);
            last.onResume();
            this.ix = last;
        }
        return pollLast;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        while (true) {
            l st = st();
            if (st == null) {
                break;
            } else {
                removeView(st.getView());
            }
        }
        WebViewImpl webViewImpl = this.l;
        if (webViewImpl != null) {
            webViewImpl.ix();
        }
    }

    public static void setExceptionReport(com.byazt.qc.st stVar) {
        k = stVar;
    }

    public static void setMaxWebViewCount(int i) {
        eb = i + 1;
    }

    public void G_() {
        this.lg.clear();
        this.mi = null;
        st(new Runnable() { // from class: com.byazt.ea.MultiWebview.2
            @Override // java.lang.Runnable
            public void run() {
                MultiWebview.this.re();
            }
        });
    }

    public void destroy() {
        while (true) {
            l pollLast = this.dm.pollLast();
            if (pollLast == null) {
                this.l = null;
                this.ix = null;
                this.lg.clear();
                this.mi = null;
                return;
            }
            pollLast.destroy();
        }
    }

    public boolean eb() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public long getCreateDuration() {
        return this.re;
    }

    public l getCurrentWebView() {
        return this.ix;
    }

    public int getWebViewCount() {
        return this.dm.size();
    }

    public MultiWebview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l ix(String str) {
        l l = l();
        if (l != null) {
            l lVar = this.ix;
            this.dm.add(l);
            this.ix = l;
            addView(l.getView(), new FrameLayout.LayoutParams(-1, -1));
            st(l);
            l.loadUrl(str);
            if (lVar != null) {
                lVar.onPause();
                lVar.setVisibility(8);
            }
        }
        return l;
    }

    private l l() {
        String name = Thread.currentThread().getName();
        try {
            return new WebViewImpl(this, getContext());
        } catch (Throwable th) {
            com.byazt.qc.st stVar = k;
            if (stVar == null) {
                return null;
            }
            stVar.st(name, th);
            return null;
        }
    }

    public MultiWebview(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        AtomicInteger atomicInteger = new AtomicInteger();
        this.st = atomicInteger;
        this.dm = new LinkedList();
        this.lg = new ConcurrentHashMap();
        final long currentTimeMillis = System.currentTimeMillis();
        atomicInteger.set(1);
        if (eb()) {
            this.l = st(context, attributeSet, i);
            k();
            this.re = System.currentTimeMillis() - currentTimeMillis;
            return;
        }
        st(new Runnable() { // from class: com.byazt.ea.MultiWebview.1
            @Override // java.lang.Runnable
            public void run() {
                MultiWebview multiWebview = MultiWebview.this;
                multiWebview.l = multiWebview.st(context, attributeSet, i);
                MultiWebview.this.k();
                MultiWebview.this.re = System.currentTimeMillis() - currentTimeMillis;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebViewImpl st(Context context, AttributeSet attributeSet, int i) {
        WebViewImpl webViewImpl;
        try {
            this.st.set(2);
            if (i == 0) {
                webViewImpl = new WebViewImpl(this, context, attributeSet);
            } else {
                webViewImpl = new WebViewImpl(this, context, attributeSet, i);
            }
            this.st.set(3);
            return webViewImpl;
        } catch (Throwable th) {
            this.st.set(4);
            if (k == null) {
                return null;
            }
            k.st(Thread.currentThread().getName(), th);
            return null;
        }
    }

    @Override // com.byazt.pn.st
    public void ix(l lVar, String str) {
        Set<String> set;
        if (lVar == null || str == null || (set = this.lg.get(lVar)) == null) {
            return;
        }
        set.remove(str);
    }

    @Override // com.byazt.pn.st
    public int st(final String str) {
        l lVar;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (eb == 1) {
            return 2;
        }
        if (getWebViewCount() >= eb) {
            return 1;
        }
        if (eb()) {
            lVar = ix(str);
        } else {
            final l[] lVarArr = new l[1];
            final Object obj = new Object();
            st(new Runnable() { // from class: com.byazt.ea.MultiWebview.3
                @Override // java.lang.Runnable
                public void run() {
                    lVarArr[0] = MultiWebview.this.ix(str);
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            });
            try {
                if (lVarArr[0] == null) {
                    synchronized (obj) {
                        obj.wait(2500L);
                    }
                }
            } catch (InterruptedException unused) {
            }
            lVar = lVarArr[0];
        }
        return lVar != null ? 0 : -999;
    }

    private void st(l lVar) {
        st stVar;
        Object st;
        WebViewImpl webViewImpl = this.l;
        if (webViewImpl == null || lVar == null) {
            return;
        }
        Integer backgroundColor = webViewImpl.getBackgroundColor();
        if (backgroundColor != null) {
            lVar.setBackgroundColor(backgroundColor.intValue());
        }
        Boolean allowFileAccess = webViewImpl.getAllowFileAccess();
        if (allowFileAccess != null) {
            lVar.setAllowFileAccess(allowFileAccess.booleanValue());
        }
        Boolean databaseEnabled = webViewImpl.getDatabaseEnabled();
        if (databaseEnabled != null) {
            lVar.setDatabaseEnabled(databaseEnabled.booleanValue());
        }
        Boolean appCacheEnabled = webViewImpl.getAppCacheEnabled();
        if (appCacheEnabled != null) {
            lVar.setAppCacheEnabled(appCacheEnabled.booleanValue());
        }
        Boolean domStorageEnabled = webViewImpl.getDomStorageEnabled();
        if (domStorageEnabled != null) {
            lVar.setDomStorageEnabled(domStorageEnabled.booleanValue());
        }
        Boolean supportZoom = webViewImpl.getSupportZoom();
        if (supportZoom != null) {
            lVar.setSupportZoom(supportZoom.booleanValue());
        }
        Boolean builtInZoomControls = webViewImpl.getBuiltInZoomControls();
        if (builtInZoomControls != null) {
            lVar.setBuiltInZoomControls(builtInZoomControls.booleanValue());
        }
        Boolean useWideViewPort = webViewImpl.getUseWideViewPort();
        if (useWideViewPort != null) {
            lVar.setUseWideViewPort(useWideViewPort.booleanValue());
        }
        WebSettings.LayoutAlgorithm layoutAlgorithm = webViewImpl.getLayoutAlgorithm();
        if (layoutAlgorithm != null) {
            lVar.setLayoutAlgorithm(layoutAlgorithm);
        }
        Boolean javaScriptEnabled = webViewImpl.getJavaScriptEnabled();
        if (javaScriptEnabled != null) {
            lVar.setJavaScriptEnabled(javaScriptEnabled.booleanValue());
        }
        Boolean javaScriptCanOpenWindowsAutomatically = webViewImpl.getJavaScriptCanOpenWindowsAutomatically();
        if (javaScriptCanOpenWindowsAutomatically != null) {
            lVar.setJavaScriptCanOpenWindowsAutomatically(javaScriptCanOpenWindowsAutomatically.booleanValue());
        }
        View.OnScrollChangeListener onScrollChangeListener = webViewImpl.getOnScrollChangeListener();
        if (onScrollChangeListener != null) {
            lVar.setOnScrollChangeListener(onScrollChangeListener);
        }
        Boolean mediaPlaybackRequiresUserGesture = webViewImpl.getMediaPlaybackRequiresUserGesture();
        if (mediaPlaybackRequiresUserGesture != null) {
            lVar.setMediaPlaybackRequiresUserGesture(mediaPlaybackRequiresUserGesture.booleanValue());
        }
        Boolean savePassword = webViewImpl.getSavePassword();
        if (savePassword != null) {
            lVar.setSavePassword(savePassword.booleanValue());
        }
        Boolean allowFileAccessFromFileURLs = webViewImpl.getAllowFileAccessFromFileURLs();
        if (allowFileAccessFromFileURLs != null) {
            lVar.setAllowFileAccessFromFileURLs(allowFileAccessFromFileURLs.booleanValue());
        }
        Boolean allowUniversalAccessFromFileURLs = webViewImpl.getAllowUniversalAccessFromFileURLs();
        if (allowUniversalAccessFromFileURLs != null) {
            lVar.setAllowUniversalAccessFromFileURLs(allowUniversalAccessFromFileURLs.booleanValue());
        }
        Boolean blockNetworkImage = webViewImpl.getBlockNetworkImage();
        if (blockNetworkImage != null) {
            lVar.setBlockNetworkImage(blockNetworkImage.booleanValue());
        }
        Integer defaultFontSize = webViewImpl.getDefaultFontSize();
        if (defaultFontSize != null) {
            lVar.setDefaultFontSize(defaultFontSize.intValue());
        }
        String defaultTextEncodingName = webViewImpl.getDefaultTextEncodingName();
        if (defaultTextEncodingName != null) {
            lVar.setDefaultTextEncodingName(defaultTextEncodingName);
        }
        Integer cacheMode = webViewImpl.getCacheMode();
        if (cacheMode != null) {
            lVar.setCacheMode(cacheMode.intValue());
        }
        Boolean displayZoomControls = webViewImpl.getDisplayZoomControls();
        if (displayZoomControls != null) {
            lVar.setDisplayZoomControls(displayZoomControls.booleanValue());
        }
        Boolean loadWithOverviewMod = webViewImpl.getLoadWithOverviewMod();
        if (loadWithOverviewMod != null) {
            lVar.setLoadWithOverviewMode(loadWithOverviewMod.booleanValue());
        }
        String userAgentString = webViewImpl.getUserAgentString();
        if (userAgentString != null) {
            lVar.setUserAgentString(userAgentString);
        }
        ix.st onTouchEventListener = webViewImpl.getOnTouchEventListener();
        if (onTouchEventListener != null) {
            lVar.setTouchEventListener(onTouchEventListener);
        }
        DownloadListener downloadListener = webViewImpl.getDownloadListener();
        if (downloadListener != null) {
            lVar.setDownloadListener(downloadListener);
        }
        WebChromeClient chromeClient = webViewImpl.getChromeClient();
        if (chromeClient != null) {
            lVar.setWebChromeClient(chromeClient);
        }
        com.byazt.qc.ix client = webViewImpl.getClient();
        if (client != null) {
            lVar.setWebViewClient(client.st());
        }
        Map<String, st> javascriptInterfaces = webViewImpl.getJavascriptInterfaces();
        if (javascriptInterfaces != null) {
            for (String str : javascriptInterfaces.keySet()) {
                if (str != null && (stVar = javascriptInterfaces.get(str)) != null && (st = stVar.st()) != null) {
                    lVar.addJavascriptInterface(st, str);
                }
            }
        }
    }

    @Override // com.byazt.pn.st
    public l st() {
        if (eb()) {
            return mi();
        }
        final l[] lVarArr = new l[1];
        final Object obj = new Object();
        st(new Runnable() { // from class: com.byazt.ea.MultiWebview.4
            @Override // java.lang.Runnable
            public void run() {
                lVarArr[0] = MultiWebview.this.mi();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (lVarArr[0] == null) {
                synchronized (obj) {
                    obj.wait(2500L);
                }
            }
        } catch (InterruptedException unused) {
        }
        return lVarArr[0];
    }

    @Override // com.byazt.pn.st
    public void st(l lVar, String str, String str2, Object obj) {
        if (str2 == null || lVar == null) {
            return;
        }
        for (l lVar2 : this.lg.keySet()) {
            if (lVar2 != null && lVar != lVar2) {
                Set<String> set = this.lg.get(lVar2);
                if (set == null) {
                    return;
                }
                if (set.contains(str2)) {
                    lVar2.st(str, str2, obj);
                }
            }
        }
    }

    @Override // com.byazt.pn.st
    public void st(l lVar, String str) {
        if (lVar == null || str == null) {
            return;
        }
        Set<String> set = this.lg.get(lVar);
        if (set == null) {
            set = new HashSet<>();
            this.lg.put(lVar, set);
        }
        set.add(str);
    }

    public void st(Runnable runnable) {
        st(runnable, false);
    }

    public void st(final Runnable runnable, boolean z) {
        if (eb()) {
            runnable.run();
        } else if (z) {
            post(new Runnable() { // from class: com.byazt.ea.MultiWebview.5
                @Override // java.lang.Runnable
                public void run() {
                    if (MultiWebview.this.eb()) {
                        runnable.run();
                    } else {
                        lg.ix().post(runnable);
                    }
                }
            });
        } else {
            lg.ix().post(runnable);
        }
    }
}
