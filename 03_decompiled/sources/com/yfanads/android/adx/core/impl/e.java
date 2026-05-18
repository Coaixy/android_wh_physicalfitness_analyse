package com.yfanads.android.adx.core.impl;

import android.os.Handler;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.heytap.nearx.tapplugin.pluginapi.BuildConfig;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.adx.AdxSdkConfig;
import com.yfanads.android.adx.api.AdxScene;
import com.yfanads.android.adx.api.LoadManager;
import com.yfanads.android.adx.core.impl.e;
import com.yfanads.android.adx.core.model.AdxReqNew;
import com.yfanads.android.adx.core.model.NativeSourceNew;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.libs.net.NetCallBack;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.yfanads.android.libs.thirdpart.gson.Gson;
import com.yfanads.android.libs.thirdpart.gson.GsonBuilder;
import com.yfanads.android.libs.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class e implements LoadManager {

    /* renamed from: a, reason: collision with root package name */
    public final Gson f12476a = new GsonBuilder().create();

    public class a extends NetCallBack.NetCallBackString {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12477a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(false);
            this.f12477a = str;
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        /* renamed from: onFailure */
        public final void lambda$onError$0(int i, String str) {
            com.yfanads.android.adx.utils.a.b("failure code = " + i + " , msg = " + str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.f12477a.hashCode());
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        /* renamed from: onResponse */
        public final void lambda$onSuccess$3(String str) {
            com.yfanads.android.adx.utils.a.a("success response= " + str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.f12477a.hashCode());
        }
    }

    public class b extends NetCallBack.NetCallBackString {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LoadManager.NativeAdListener f12478a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LoadManager.NativeAdListener nativeAdListener) {
            super(false);
            this.f12478a = nativeAdListener;
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        /* renamed from: onFailure */
        public final void lambda$onError$0(final int i, final String str) {
            com.yfanads.android.adx.utils.a.a("code = " + i + " , msg = " + str);
            Handler handler = com.yfanads.android.adx.utils.b.b;
            final LoadManager.NativeAdListener nativeAdListener = this.f12478a;
            handler.post(new Runnable() { // from class: un1
                @Override // java.lang.Runnable
                public final void run() {
                    LoadManager.NativeAdListener.this.onError(i, str);
                }
            });
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void lambda$onSuccess$3(String str) {
            com.yfanads.android.adx.utils.a.a("success ");
            NativeSourceNew nativeSource = NativeSourceNew.getNativeSource(str);
            if (nativeSource != null && nativeSource.isSuccess()) {
                e eVar = e.this;
                LoadManager.NativeAdListener nativeAdListener = this.f12478a;
                eVar.getClass();
                e.a(nativeSource, nativeAdListener);
                return;
            }
            final int i = nativeSource != null ? nativeSource.code : -1;
            final String str2 = nativeSource != null ? nativeSource.msg : "has no data";
            Handler handler = com.yfanads.android.adx.utils.b.b;
            final LoadManager.NativeAdListener nativeAdListener2 = this.f12478a;
            handler.post(new Runnable() { // from class: tn1
                @Override // java.lang.Runnable
                public final void run() {
                    LoadManager.NativeAdListener.this.onError(i, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AdxScene adxScene, LoadManager.NativeAdListener nativeAdListener) {
        a("asy", adxScene, nativeAdListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final AdxScene adxScene, final LoadManager.NativeAdListener nativeAdListener) {
        c.a.f12505a.getClass();
        if (TextUtils.isEmpty(DeviceUtils.getUA())) {
            DeviceUtils.initWua(com.yfanads.android.adx.service.d.b, new DeviceUtils.OnUAResult() { // from class: kn1
                @Override // com.yfanads.android.libs.utils.DeviceUtils.OnUAResult
                public final void hasUAResult() {
                    e.this.a(adxScene, nativeAdListener);
                }
            });
        } else {
            a("syn", adxScene, nativeAdListener);
        }
    }

    public final void c(final AdxScene adxScene, final LoadManager.NativeAdListener nativeAdListener) {
        com.yfanads.android.adx.utils.b.f12509a.submit(new Runnable() { // from class: gn1
            @Override // java.lang.Runnable
            public final void run() {
                e.this.b(adxScene, nativeAdListener);
            }
        });
    }

    @Override // com.yfanads.android.adx.api.LoadManager
    public final void loadNativeAd(AdxScene adxScene, LoadManager.NativeAdListener nativeAdListener) {
        c(adxScene, nativeAdListener);
    }

    @Override // com.yfanads.android.adx.api.LoadManager
    public final void reportAdInfo(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
        String sb;
        HashMap hashMap;
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str)) {
                    sb = str;
                } else {
                    com.yfanads.android.adx.utils.a.a(Arrays.toString(strArr3) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + Arrays.toString(strArr5));
                    StringBuilder sb2 = new StringBuilder(str);
                    a(strArr2, strArr3, sb2);
                    a(strArr4, strArr5, sb2);
                    sb = sb2.toString();
                }
                com.yfanads.android.adx.utils.a.a("reportAdInfo = " + str.hashCode());
                try {
                    hashMap = new HashMap();
                    hashMap.put("User-Agent", com.yfanads.android.adx.service.d.d.deviceUA());
                } catch (Exception e) {
                    e.printStackTrace();
                    hashMap = null;
                }
                UrlHttpUtil.get(sb, null, hashMap, new a(str));
            }
        }
    }

    public final void a(String str, AdxScene adxScene, LoadManager.NativeAdListener nativeAdListener) {
        com.yfanads.android.adx.utils.a.a("requestRealData start ".concat(str));
        g gVar = com.yfanads.android.adx.service.d.d;
        AdxSdkConfig adxSdkConfig = com.yfanads.android.adx.service.d.c;
        AdxReqNew create = AdxReqNew.create(adxSdkConfig, gVar, adxScene);
        String adxReq = UrlConst.getAdxReq(adxSdkConfig != null ? adxSdkConfig.appId : "", adxScene != null ? adxScene.getPosId() : "");
        String deviceUA = gVar != null ? gVar.deviceUA() : "";
        String reqId = adxScene != null ? adxScene.getReqId() : "";
        HashMap hashMap = new HashMap();
        hashMap.put("Accept-Encoding", Constants.CP_GZIP);
        hashMap.put("User-Agent", deviceUA);
        hashMap.put("X-Request-Id", reqId);
        hashMap.put("api-version", BuildConfig.VERSION_NAME);
        UrlHttpUtil.postJson(adxReq, this.f12476a.toJson(create), hashMap, new b(nativeAdListener));
    }

    public static void a(NativeSourceNew nativeSourceNew, final LoadManager.NativeAdListener nativeAdListener) {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new NativeAdImpl(nativeSourceNew));
        com.yfanads.android.adx.utils.b.b.post(new Runnable() { // from class: bn1
            @Override // java.lang.Runnable
            public final void run() {
                LoadManager.NativeAdListener.this.onNativeAdLoad(arrayList);
            }
        });
    }

    public static void a(String[] strArr, String[] strArr2, StringBuilder sb) {
        if (strArr == null || strArr.length <= 0 || strArr2 == null || strArr2.length <= 0) {
            return;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (i < strArr2.length && !TextUtils.isEmpty(strArr2[i])) {
                String str = strArr[i];
                String str2 = strArr2[i];
                int indexOf = sb.indexOf(str);
                while (indexOf != -1) {
                    sb.replace(indexOf, str.length() + indexOf, str2);
                    indexOf = sb.indexOf(str, str2.length() + indexOf);
                }
            }
        }
    }
}
