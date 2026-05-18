package com.byazt.ea;

import android.webkit.JavascriptInterface;
import com.byazt.hd.ax;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 321, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public final String ix;
    public final Object st;

    public st(Object obj, String str) {
        this.st = obj;
        this.ix = str;
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        st("adAnalysisData", str);
    }

    @JavascriptInterface
    public String adInfo() {
        Object st = st("adInfo", new Object[0]);
        return st != null ? st.toString() : "";
    }

    @JavascriptInterface
    public String appInfo() {
        Object st = st("appInfo", new Object[0]);
        return st != null ? st.toString() : "";
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        st("changeVideoState", str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        st("clickEvent", str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        st("dynamicTrack", str);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        Object st = st("getCurrentVideoState", new Object[0]);
        return st != null ? st.toString() : "";
    }

    @JavascriptInterface
    public String getData(String str) {
        Object st = st("getData", str);
        return st != null ? st.toString() : "";
    }

    @JavascriptInterface
    public int getNetOperatorType() {
        Object st = st("getNetOperatorType", new Object[0]);
        if (st instanceof Integer) {
            return ((Integer) st).intValue();
        }
        return -3;
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        Object st = st("getTemplateInfo", new Object[0]);
        return st != null ? st.toString() : "";
    }

    @JavascriptInterface
    public void getUrl(String str) {
        st("getUrl", str);
    }

    @JavascriptInterface
    public void initRenderFinish() {
        st("initRenderFinish", new Object[0]);
    }

    @JavascriptInterface
    public Object invokeMethod(String str) {
        return st("invokeMethod", str);
    }

    public String ix() {
        return this.ix;
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        st("muteVideo", str);
    }

    @JavascriptInterface
    public void readHtml(String str, String str2) {
        st("readHtml", str, str2);
    }

    @JavascriptInterface
    public void readPercent(String str) {
        st("readPercent", str);
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        st("renderDidFinish", str);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        st("requestPauseVideo", str);
    }

    @JavascriptInterface
    public String sendNetworkSwitch(String str) {
        Object st = st("sendNetworkSwitch", str);
        return st != null ? st.toString() : "";
    }

    @JavascriptInterface
    public void skipVideo() {
        st("skipVideo", new Object[0]);
    }

    public Object st() {
        return this.st;
    }

    private Object st(String str, Object... objArr) {
        Method declaredMethod;
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Class<?>[] clsArr = new Class[objArr.length];
                    for (int i = 0; i < objArr.length; i++) {
                        clsArr[i] = objArr[i].getClass();
                    }
                    declaredMethod = this.st.getClass().getDeclaredMethod(str, clsArr);
                    declaredMethod.setAccessible(true);
                    return declaredMethod.invoke(this.st, objArr);
                }
            } catch (Exception e) {
                ax.ix("JavascriptInterfaceProxy", "invokeMethod name= ".concat(String.valueOf(str)), e);
                return null;
            }
        }
        declaredMethod = this.st.getClass().getDeclaredMethod(str, null);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(this.st, objArr);
    }
}
