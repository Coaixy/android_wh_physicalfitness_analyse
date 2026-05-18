package com.byazt.rx;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.tmb.zw;
import com.byazt.uz.ix;
import com.byazt.vl.ax;
import com.huawei.openalliance.ad.constant.ba;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1644, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public JSONObject st;

    public String toString() {
        JSONObject jSONObject = this.st;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public boolean st() {
        JSONObject jSONObject = this.st;
        if (jSONObject != null && jSONObject.optInt("type") > 0) {
            return ix.st((float) this.st.optDouble("rate"), false);
        }
        return false;
    }

    public static st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return st(new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static st st(JSONObject jSONObject) {
        st stVar = new st();
        stVar.st = jSONObject;
        return stVar;
    }

    public void st(WebView webView, final zw zwVar) {
        View view;
        if (st() && webView != null) {
            try {
                System.currentTimeMillis();
                if (Build.VERSION.SDK_INT >= 28 && webView.getLayerType() == 2 && (view = (View) webView.getParent()) != null) {
                    int measuredWidth = (int) (view.getMeasuredWidth() * 0.6d);
                    int measuredHeight = (int) (view.getMeasuredHeight() * 0.6d);
                    if (st(jf.getContext(), measuredWidth, measuredHeight)) {
                        final Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.RGB_565);
                        view.draw(new Canvas(createBitmap));
                        System.currentTimeMillis();
                        mi.ix(new lg("") { // from class: com.byazt.rx.st.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    System.currentTimeMillis();
                                    st.this.st(createBitmap, zwVar);
                                    System.currentTimeMillis();
                                } catch (Throwable th) {
                                    try {
                                        th.getMessage();
                                        try {
                                            if (createBitmap.isRecycled()) {
                                                return;
                                            }
                                            createBitmap.recycle();
                                        } catch (Throwable unused) {
                                        }
                                    } finally {
                                        try {
                                            if (!createBitmap.isRecycled()) {
                                                createBitmap.recycle();
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Bitmap bitmap, zw zwVar) throws JSONException {
        Matrix matrix = new Matrix();
        matrix.setScale(0.4f, 0.4f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        try {
            bitmap.recycle();
        } catch (Throwable th) {
            th.getMessage();
        }
        float width = createBitmap.getWidth() * createBitmap.getHeight();
        float f = 0.0f;
        for (int i = 0; i < createBitmap.getWidth(); i++) {
            for (int i2 = 0; i2 < createBitmap.getHeight(); i2++) {
                if (createBitmap.getPixel(i, i2) == -1) {
                    f += 1.0f;
                }
            }
        }
        try {
            createBitmap.recycle();
        } catch (Throwable th2) {
            th2.getMessage();
        }
        if ((f / width) * 100.0f > 95.0d) {
            JSONObject jSONObject = new JSONObject();
            if (zwVar != null) {
                jSONObject.put("url", zwVar.oc());
                jSONObject.put("ad_id", zwVar.bq());
                jSONObject.put(ba.D, zwVar.yj());
            }
            ax.st().lg(jSONObject);
        }
    }

    public boolean st(Context context, int i, int i2) {
        ActivityManager.MemoryInfo memoryInfo;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
        } catch (Exception unused) {
        }
        if (memoryInfo.lowMemory) {
            return false;
        }
        return memoryInfo.availMem > Math.max((long) Math.max(((double) memoryInfo.totalMem) * 0.02d, 5.24288E7d), (long) (((float) ((i * i2) * 2)) * 2.0f));
    }
}
