package com.byazt.ea;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.pn.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 321, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MIN_RECEIVED_BEFORE_ACK_DECIMATION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BaseWebView extends WebView {
    public Integer ax;
    public Integer c;
    public Boolean dm;
    public Boolean dw;
    public String e;
    public Integer eb;
    public Integer ek;
    public WebSettings.LayoutAlgorithm f;
    public Boolean g;
    public Boolean gi;
    public Boolean i;
    public com.byazt.qc.ix ix;
    public Boolean iy;
    public Boolean jf;
    public DownloadListener k;
    public WebChromeClient l;
    public Boolean lg;
    public Boolean m;
    public Boolean mi;
    public Boolean p;
    public Boolean q;
    public Boolean qj;
    public View.OnScrollChangeListener re;
    public Boolean sl;
    public Map<String, st> st;
    public Boolean t;
    public Boolean v;
    public Boolean x;
    public ix.st z;

    public BaseWebView(Context context) {
        super(context);
        this.re = null;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        ix();
        super.destroy();
    }

    public Boolean getAllowFileAccess() {
        return this.sl;
    }

    public Boolean getAllowFileAccessFromFileURLs() {
        return this.m;
    }

    public Boolean getAllowUniversalAccessFromFileURLs() {
        return this.lg;
    }

    public Boolean getAppCacheEnabled() {
        return this.x;
    }

    public Integer getBackgroundColor() {
        return this.eb;
    }

    public Boolean getBlockNetworkImage() {
        return this.v;
    }

    public Boolean getBuiltInZoomControls() {
        return this.q;
    }

    public Integer getCacheMode() {
        return this.c;
    }

    public WebChromeClient getChromeClient() {
        return this.l;
    }

    public com.byazt.qc.ix getClient() {
        return this.ix;
    }

    public Boolean getDatabaseEnabled() {
        return this.t;
    }

    public Integer getDefaultFontSize() {
        return this.ek;
    }

    public String getDefaultTextEncodingName() {
        return this.e;
    }

    public Boolean getDisplayZoomControls() {
        return this.dw;
    }

    public Boolean getDomStorageEnabled() {
        return this.g;
    }

    public DownloadListener getDownloadListener() {
        return this.k;
    }

    public Boolean getJavaScriptCanOpenWindowsAutomatically() {
        return this.jf;
    }

    public Boolean getJavaScriptEnabled() {
        return this.gi;
    }

    public Map<String, st> getJavascriptInterfaces() {
        return this.st;
    }

    public WebSettings.LayoutAlgorithm getLayoutAlgorithm() {
        return this.f;
    }

    public Boolean getLoadWithOverviewMod() {
        return this.iy;
    }

    public Boolean getMediaPlaybackRequiresUserGesture() {
        return this.mi;
    }

    public Integer getMixedContentMode() {
        return this.ax;
    }

    public Boolean getNetworkAvailable() {
        return this.qj;
    }

    public View.OnScrollChangeListener getOnScrollChangeListener() {
        return this.re;
    }

    public ix.st getOnTouchEventListener() {
        return this.z;
    }

    public Boolean getSavePassword() {
        return this.dm;
    }

    public Boolean getSupportZoom() {
        return this.i;
    }

    public Boolean getUseWideViewPort() {
        return this.p;
    }

    public void ix() {
        this.st = null;
        this.ix = null;
        this.l = null;
        this.k = null;
        this.re = null;
        this.eb = null;
        this.mi = null;
        this.dm = null;
        this.lg = null;
        this.m = null;
        this.v = null;
        this.sl = null;
        this.t = null;
        this.ax = null;
        this.ek = null;
        this.e = null;
        this.iy = null;
        this.f = null;
        this.q = null;
        this.g = null;
        this.jf = null;
        this.i = null;
        this.p = null;
        this.x = null;
        this.c = null;
        this.dw = null;
        this.gi = null;
        this.qj = null;
        this.z = null;
    }

    public void st(Runnable runnable) {
        if (st()) {
            runnable.run();
        } else {
            lg.ix().post(runnable);
        }
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.re = null;
    }

    public boolean st() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.re = null;
    }

    public void st(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("__msg_type", br.f.L);
            jSONObject2.putOpt("__callback_id", str2);
            jSONObject2.putOpt("__params", jSONObject);
            st(str, jSONObject2);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void st(String str, JSONObject jSONObject) {
        evaluateJavascript(BridgeUtil.JAVASCRIPT_STR + str + "._handleMessageFromToutiao(" + jSONObject + ")", null);
    }

    public void ix(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("__msg_type", "event");
            jSONObject2.putOpt("__event_id", str2);
            jSONObject2.putOpt("__params", jSONObject);
            st(str, jSONObject2);
        } catch (Throwable th) {
            ax.st(th);
        }
    }
}
