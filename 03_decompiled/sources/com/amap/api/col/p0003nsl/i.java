package com.amap.api.col.p0003nsl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.services.district.DistrictSearchQuery;
import com.autonavi.aps.amapapi.utils.b;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class i {
    a c;
    private Context d;
    private WebView f;

    /* renamed from: a, reason: collision with root package name */
    Object f2745a = new Object();
    private AMapLocationClient e = null;
    private String g = "AMap.Geolocation.cbk";
    AMapLocationClientOption b = null;
    private volatile boolean h = false;

    /* renamed from: com.amap.api.col.3nsl.i$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2747a;

        public AnonymousClass2(String str) {
            this.f2747a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.this.f.loadUrl(BridgeUtil.JAVASCRIPT_STR + i.this.g + "('" + this.f2747a + "')");
        }
    }

    public class a implements AMapLocationListener {
        public a() {
        }

        @Override // com.amap.api.location.AMapLocationListener
        public final void onLocationChanged(AMapLocation aMapLocation) {
            if (i.this.h) {
                i.this.b(i.b(aMapLocation));
            }
        }
    }

    public i(Context context, WebView webView) {
        this.f = null;
        this.c = null;
        this.d = context.getApplicationContext();
        this.f = webView;
        this.c = new a();
    }

    @JavascriptInterface
    public final void getLocation(String str) {
        synchronized (this.f2745a) {
            try {
                if (this.h) {
                    a(str);
                    AMapLocationClient aMapLocationClient = this.e;
                    if (aMapLocationClient != null) {
                        aMapLocationClient.setLocationOption(this.b);
                        this.e.stopLocation();
                        this.e.startLocation();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JavascriptInterface
    public final void stopLocation() {
        AMapLocationClient aMapLocationClient;
        if (this.h && (aMapLocationClient = this.e) != null) {
            aMapLocationClient.stopLocation();
        }
    }

    public final void b() {
        synchronized (this.f2745a) {
            try {
                this.h = false;
                AMapLocationClient aMapLocationClient = this.e;
                if (aMapLocationClient != null) {
                    aMapLocationClient.unRegisterLocationListener(this.c);
                    this.e.stopLocation();
                    this.e.onDestroy();
                    this.e = null;
                }
                this.b = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (this.f == null || this.d == null || this.h) {
            return;
        }
        try {
            this.f.getSettings().setJavaScriptEnabled(true);
            this.f.addJavascriptInterface(this, "AMapAndroidLoc");
            if (!TextUtils.isEmpty(this.f.getUrl())) {
                this.f.reload();
            }
            if (this.e == null) {
                AMapLocationClient aMapLocationClient = new AMapLocationClient(this.d);
                this.e = aMapLocationClient;
                aMapLocationClient.setLocationListener(this.c);
            }
            this.h = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void b(String str) {
        try {
            WebView webView = this.f;
            if (webView != null) {
                webView.evaluateJavascript(BridgeUtil.JAVASCRIPT_STR + this.g + "('" + str + "')", new ValueCallback<String>() { // from class: com.amap.api.col.3nsl.i.1
                    @Override // android.webkit.ValueCallback
                    public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                    }
                });
            }
        } catch (Throwable th) {
            b.a(th, "H5LocationClient", "callbackJs()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(AMapLocation aMapLocation) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (aMapLocation == null) {
                jSONObject.put("errorCode", -1);
                jSONObject.put(MyLocationStyle.ERROR_INFO, "unknownError");
            } else if (aMapLocation.getErrorCode() == 0) {
                jSONObject.put("errorCode", 0);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", aMapLocation.getLongitude());
                jSONObject2.put("y", aMapLocation.getLatitude());
                jSONObject2.put("precision", aMapLocation.getAccuracy());
                jSONObject2.put("type", aMapLocation.getLocationType());
                jSONObject2.put("country", aMapLocation.getCountry());
                jSONObject2.put(DistrictSearchQuery.KEYWORDS_PROVINCE, aMapLocation.getProvince());
                jSONObject2.put("city", aMapLocation.getCity());
                jSONObject2.put("cityCode", aMapLocation.getCityCode());
                jSONObject2.put(DistrictSearchQuery.KEYWORDS_DISTRICT, aMapLocation.getDistrict());
                jSONObject2.put("adCode", aMapLocation.getAdCode());
                jSONObject2.put("street", aMapLocation.getStreet());
                jSONObject2.put("streetNum", aMapLocation.getStreetNum());
                jSONObject2.put("floor", aMapLocation.getFloor());
                jSONObject2.put(com.hihonor.adsdk.base.g.j.e.a.G0, aMapLocation.getAddress());
                jSONObject.put("result", jSONObject2);
            } else {
                jSONObject.put("errorCode", aMapLocation.getErrorCode());
                jSONObject.put(MyLocationStyle.ERROR_INFO, aMapLocation.getErrorInfo());
                jSONObject.put("locationDetail", aMapLocation.getLocationDetail());
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    private void a(String str) {
        boolean z;
        if (this.b == null) {
            this.b = new AMapLocationClientOption();
        }
        int i = 5;
        long j = 30000;
        try {
            JSONObject jSONObject = new JSONObject(str);
            j = jSONObject.optLong("to", 30000L);
            z = jSONObject.optInt("useGPS", 1) == 1;
            try {
                r4 = jSONObject.optInt("watch", 0) == 1;
                i = jSONObject.optInt(bm.aY, 5);
                String optString = jSONObject.optString(br.f.L, null);
                if (!TextUtils.isEmpty(optString)) {
                    this.g = optString;
                } else {
                    this.g = "AMap.Geolocation.cbk";
                }
            } catch (Throwable unused) {
                r4 = r4;
                z = z;
            }
        } catch (Throwable unused2) {
            r4 = false;
            z = false;
        }
        try {
            this.b.setHttpTimeOut(j);
            if (z) {
                this.b.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
            } else {
                this.b.setLocationMode(AMapLocationClientOption.AMapLocationMode.Battery_Saving);
            }
            this.b.setOnceLocation(!r4);
            if (r4) {
                this.b.setInterval(i * 1000);
            }
        } catch (Throwable unused3) {
        }
    }
}
