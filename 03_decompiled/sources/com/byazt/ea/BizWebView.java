package com.byazt.ea;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byazt.hd.lg;
import com.byazt.pn.ix;
import com.byazt.pn.l;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 321, 2202})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BizWebView extends MultiWebview implements l {
    public BizWebView(Context context) {
        super(context);
    }

    private void ix(Runnable runnable) {
        lg.ix().post(runnable);
    }

    @Override // com.byazt.ea.MultiWebview
    public void G_() {
        super.G_();
    }

    @Override // com.byazt.pn.l
    public void addJavascriptInterface(final Object obj, final String str) {
        if (this.ix != null) {
            this.ix.addJavascriptInterface(obj, str);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.addJavascriptInterface(obj, str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public boolean canGoBack() {
        if (this.ix != null) {
            if (this.ix.canGoBack()) {
                return true;
            }
            if (getWebViewCount() > 1 && st() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.pn.l
    public void clearCache(boolean z) {
        if (this.ix != null) {
            this.ix.clearCache(z);
        }
    }

    @Override // com.byazt.pn.l
    public void clearHistory() {
        if (this.ix != null) {
            this.ix.clearHistory();
        }
    }

    @Override // com.byazt.pn.l
    public void clearView() {
        if (this.ix != null) {
            this.ix.clearView();
        }
    }

    @Override // android.view.View, com.byazt.pn.l
    public void computeScroll() {
        if (this.ix != null) {
            this.ix.computeScroll();
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.28
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.computeScroll();
                }
            }
        });
    }

    @Override // com.byazt.ea.MultiWebview, com.byazt.pn.l
    public void destroy() {
        super.destroy();
    }

    @Override // com.byazt.pn.l
    public void evaluateJavascript(final String str, final ValueCallback<String> valueCallback) {
        if (this.ix != null) {
            this.ix.evaluateJavascript(str, valueCallback);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.7
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.evaluateJavascript(str, valueCallback);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public int getContentHeight() {
        if (this.ix != null) {
            return this.ix.getContentHeight();
        }
        return 0;
    }

    @Override // com.byazt.pn.l
    public int getProgress() {
        if (this.ix != null) {
            return this.ix.getProgress();
        }
        return 0;
    }

    @Override // com.byazt.pn.l
    public String getUrl() {
        return this.ix != null ? this.ix.getUrl() : "";
    }

    @Override // com.byazt.pn.l
    public String getUserAgentString() {
        return this.ix != null ? this.ix.getUserAgentString() : "";
    }

    @Override // com.byazt.pn.l
    public View getView() {
        return this;
    }

    @Override // com.byazt.pn.l
    public WebView getWebView() {
        if (this.ix != null) {
            return this.ix.getWebView();
        }
        if (eb()) {
            return null;
        }
        long j = 500;
        while (this.st.get() < 3 && j > 0) {
            try {
                Thread.sleep(10L);
                j -= 10;
            } catch (Exception unused) {
            }
        }
        if (this.ix != null) {
            return this.ix.getWebView();
        }
        return null;
    }

    @Override // com.byazt.pn.l
    public void goBack() {
        if (this.ix != null) {
            this.ix.goBack();
        }
    }

    @Override // com.byazt.pn.l
    public void loadUrl(final String str) {
        if (this.ix != null) {
            this.ix.loadUrl(str);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.22
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.loadUrl(str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void onPause() {
        if (this.ix != null) {
            this.ix.onPause();
        }
    }

    @Override // com.byazt.pn.l
    public void onResume() {
        if (this.ix != null) {
            this.ix.onResume();
        }
    }

    @Override // com.byazt.pn.l
    public void pauseTimers() {
        if (this.ix != null) {
            this.ix.pauseTimers();
        }
    }

    @Override // com.byazt.pn.l
    public void removeJavascriptInterface(String str) {
        l lVar = this.ix;
        if (lVar != null) {
            lVar.removeJavascriptInterface(str);
        }
    }

    @Override // com.byazt.pn.l
    public void resumeTimers() {
        if (this.ix != null) {
            this.ix.resumeTimers();
        }
    }

    @Override // com.byazt.pn.l
    public void setAllowFileAccess(final boolean z) {
        if (this.ix != null) {
            this.ix.setAllowFileAccess(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.20
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setAllowFileAccess(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setAllowFileAccessFromFileURLs(final boolean z) {
        if (this.ix != null) {
            this.ix.setAllowFileAccessFromFileURLs(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.23
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setAllowFileAccessFromFileURLs(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setAllowUniversalAccessFromFileURLs(final boolean z) {
        if (this.ix != null) {
            this.ix.setAllowUniversalAccessFromFileURLs(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.24
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setAllowFileAccessFromFileURLs(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setAlpha(final float f) {
        super.setAlpha(f);
        if (this.ix != null) {
            this.ix.setAlpha(f);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.32
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setAlpha(f);
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setAppCacheEnabled(final boolean z) {
        if (this.ix != null) {
            this.ix.setAppCacheEnabled(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setAppCacheEnabled(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setBackgroundColor(final int i) {
        super.setBackgroundColor(i);
        if (this.ix != null) {
            this.ix.setBackgroundColor(i);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.27
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setBackgroundColor(i);
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setBlockNetworkImage(final boolean z) {
        if (this.ix != null) {
            this.ix.setBlockNetworkImage(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.21
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setBlockNetworkImage(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setBuiltInZoomControls(final boolean z) {
        if (this.ix != null) {
            this.ix.setBuiltInZoomControls(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.13
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setBuiltInZoomControls(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setCacheMode(final int i) {
        if (this.ix != null) {
            this.ix.setCacheMode(i);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.6
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setCacheMode(i);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setDatabaseEnabled(final boolean z) {
        if (this.ix != null) {
            this.ix.setDatabaseEnabled(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.19
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setDatabaseEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setDefaultFontSize(final int i) {
        if (this.ix != null) {
            this.ix.setDefaultFontSize(i);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.17
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setDefaultFontSize(i);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setDefaultTextEncodingName(final String str) {
        if (this.ix != null) {
            this.ix.setDefaultTextEncodingName(str);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.16
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setDefaultTextEncodingName(str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setDisplayZoomControls(final boolean z) {
        if (this.ix != null) {
            this.ix.setDisplayZoomControls(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.5
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setDisplayZoomControls(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setDomStorageEnabled(final boolean z) {
        if (this.ix != null) {
            this.ix.setDomStorageEnabled(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.12
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setDomStorageEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setDownloadListener(final DownloadListener downloadListener) {
        if (this.ix != null) {
            this.ix.setDownloadListener(downloadListener);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.37
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setDownloadListener(downloadListener);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setJavaScriptCanOpenWindowsAutomatically(final boolean z) {
        if (this.ix != null) {
            this.ix.setJavaScriptCanOpenWindowsAutomatically(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.11
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setJavaScriptCanOpenWindowsAutomatically(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setJavaScriptEnabled(final boolean z) {
        if (this.ix != null) {
            this.ix.setJavaScriptEnabled(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.4
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setJavaScriptEnabled(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setLayerType(final int i, final Paint paint) {
        if (this.ix != null) {
            this.ix.setLayerType(i, paint);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.29
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setLayerType(i, paint);
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setLayoutAlgorithm(final WebSettings.LayoutAlgorithm layoutAlgorithm) {
        if (this.ix != null) {
            this.ix.setLayoutAlgorithm(layoutAlgorithm);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.14
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setLayoutAlgorithm(layoutAlgorithm);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setLoadWithOverviewMode(final boolean z) {
        if (this.ix != null) {
            this.ix.setLoadWithOverviewMode(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.15
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setLoadWithOverviewMode(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setMediaPlaybackRequiresUserGesture(final boolean z) {
        if (this.ix != null) {
            this.ix.setMediaPlaybackRequiresUserGesture(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.26
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setMediaPlaybackRequiresUserGesture(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setMixedContentMode(final int i) {
        if (this.ix != null) {
            this.ix.setMixedContentMode(i);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.18
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setMixedContentMode(i);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setNetworkAvailable(final boolean z) {
        if (this.ix != null) {
            this.ix.setNetworkAvailable(z);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        ix(new Runnable() { // from class: com.byazt.ea.BizWebView.1
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setNetworkAvailable(z);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setOnScrollChangeListener(final View.OnScrollChangeListener onScrollChangeListener) {
        if (this.ix != null) {
            this.ix.setOnScrollChangeListener(onScrollChangeListener);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.33
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setOnScrollChangeListener(onScrollChangeListener);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setOverScrollMode(final int i) {
        super.setOverScrollMode(i);
        if (this.ix != null) {
            this.ix.setOverScrollMode(i);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.30
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setOverScrollMode(i);
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setSavePassword(final boolean z) {
        if (this.ix != null) {
            this.ix.setSavePassword(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.25
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setSavePassword(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setSupportZoom(final boolean z) {
        if (this.ix != null) {
            this.ix.setSupportZoom(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.9
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setSupportZoom(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.ix
    public void setTouchEventListener(final ix.st stVar) {
        if (this.ix != null) {
            this.ix.setTouchEventListener(stVar);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.34
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setTouchEventListener(stVar);
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setUseWideViewPort(final boolean z) {
        if (this.ix != null) {
            this.ix.setUseWideViewPort(z);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.10
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setUseWideViewPort(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setUserAgentString(final String str) {
        if (this.ix != null) {
            this.ix.setUserAgentString(str);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.35
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setUserAgentString(str);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.byazt.pn.l
    public void setVisibility(final int i) {
        super.setVisibility(i);
        if (this.ix != null) {
            this.ix.setVisibility(i);
            return;
        }
        AtomicInteger atomicInteger = this.st;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.ea.BizWebView.31
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.ix != null) {
                    BizWebView.this.ix.setVisibility(i);
                }
            }
        });
    }

    @Override // com.byazt.pn.l
    public void setWebChromeClient(final WebChromeClient webChromeClient) {
        if (this.ix != null) {
            this.ix.setWebChromeClient(webChromeClient);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setWebChromeClient(webChromeClient);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void setWebViewClient(final WebViewClient webViewClient) {
        if (this.ix != null) {
            this.ix.setWebViewClient(webViewClient);
        } else if (this.st.get() < 3) {
            ix(new Runnable() { // from class: com.byazt.ea.BizWebView.36
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.ix != null) {
                        BizWebView.this.ix.setWebViewClient(webViewClient);
                    }
                }
            });
        }
    }

    @Override // com.byazt.pn.l
    public void st(String str, String str2, Object obj) {
        if (this.ix != null) {
            this.ix.st(str, str2, obj);
        }
    }
}
