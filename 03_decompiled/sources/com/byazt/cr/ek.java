package com.byazt.cr;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ek extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.tmb.zw ix;
    public WeakReference<com.byazt.hv.mp> st;

    public ek(com.byazt.hv.mp mpVar, com.byazt.tmb.zw zwVar) {
        this.st = new WeakReference<>(mpVar);
        this.ix = zwVar;
    }

    private JSONObject l() {
        com.byazt.hv.mp mpVar;
        Context context;
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        int safeInsetTop;
        int safeInsetBottom;
        int safeInsetLeft;
        int safeInsetRight;
        WeakReference<com.byazt.hv.mp> weakReference = this.st;
        if (weakReference == null || (mpVar = weakReference.get()) == null || (context = mpVar.getContext()) == null || !(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (decorView = window.getDecorView()) == null || Build.VERSION.SDK_INT < 28 || (rootWindowInsets = decorView.getRootWindowInsets()) == null) {
            return null;
        }
        displayCutout = rootWindowInsets.getDisplayCutout();
        try {
            JSONObject jSONObject = new JSONObject();
            safeInsetTop = displayCutout.getSafeInsetTop();
            jSONObject.put(Constant.MAP_KEY_TOP, safeInsetTop);
            safeInsetBottom = displayCutout.getSafeInsetBottom();
            jSONObject.put("bottom", safeInsetBottom);
            safeInsetLeft = displayCutout.getSafeInsetLeft();
            jSONObject.put(TtmlNode.LEFT, safeInsetLeft);
            safeInsetRight = displayCutout.getSafeInsetRight();
            jSONObject.put("right", safeInsetRight);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.tmb.zw zwVar, com.byazt.hv.mp mpVar) {
        iyVar.st("getDeviceInfo", (com.byazt.se.eb<?, ?>) new ek(mpVar, zwVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("safeArea", l());
        com.byazt.tmb.zw zwVar = this.ix;
        if (zwVar != null) {
            jSONObject2.put("disableSafeArea", zwVar.mi());
        }
        return jSONObject2;
    }
}
