package com.byazt.qz;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 1546, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public WeakReference<ix> st;

    public l(ix ixVar) {
        this.st = new WeakReference<>(ixVar);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().adAnalysisData(str);
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<ix> weakReference = this.st;
        return (weakReference == null || weakReference.get() == null) ? "" : this.st.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<ix> weakReference = this.st;
        return (weakReference == null || weakReference.get() == null) ? "" : this.st.get().appInfo();
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().changeVideoState(str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().clickEvent(str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().dynamicTrack(str);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<ix> weakReference = this.st;
        return (weakReference == null || weakReference.get() == null) ? "" : this.st.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<ix> weakReference = this.st;
        return (weakReference == null || weakReference.get() == null) ? "" : this.st.get().getData(str);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<ix> weakReference = this.st;
        return (weakReference == null || weakReference.get() == null) ? "" : this.st.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().initRenderFinish();
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().muteVideo(str);
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().renderDidFinish(str);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().requestPauseVideo(str);
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<ix> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().skipVideo();
    }

    public void st(ix ixVar) {
        if (ixVar == null) {
            this.st = null;
        } else {
            this.st = new WeakReference<>(ixVar);
        }
    }
}
