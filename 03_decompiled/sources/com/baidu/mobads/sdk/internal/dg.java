package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.EntryResponse;
import com.baidu.mobads.sdk.api.ExpressResponse;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.XAdEntryResponse;
import com.baidu.mobads.sdk.api.XAdNativeResponse;
import com.baidu.mobads.sdk.internal.g;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dg extends bj {
    private int A;
    private RequestParameters B;
    private boolean C;
    private g.a D;
    private BaiduNativeManager.ExpressAdListener E;
    private BaiduNativeManager.EntryAdListener F;
    private g.b G;
    private int H;
    private int I;
    private int J;

    /* renamed from: a, reason: collision with root package name */
    private List<NativeResponse> f3603a;
    private List<ExpressResponse> t;
    private List<EntryResponse> u;
    private int v;
    private boolean w;
    private String x;
    private String y;
    private int z;

    public dg(Context context, String str, String str2, boolean z, int i) {
        super(context);
        this.C = false;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.y = str;
        this.x = str2;
        this.w = z;
        this.v = i;
        this.z = 600;
        this.A = 500;
    }

    public void a(g.a aVar) {
        this.D = aVar;
    }

    public void b(boolean z) {
        this.C = z;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void c(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        String str2 = (String) data.get("type");
        int i = 0;
        if (this.E != null && this.t != null) {
            while (i < this.t.size()) {
                bs bsVar = (bs) this.t.get(i);
                if (TextUtils.equals(bsVar.a(), str)) {
                    if (TextUtils.equals(br.b.V, str2)) {
                        bsVar.d();
                    } else if (TextUtils.equals("click", str2)) {
                        Object obj = data.get("reason");
                        bsVar.b(obj instanceof String ? (String) obj : "");
                    } else if (TextUtils.equals("close", str2)) {
                        bsVar.e();
                    }
                }
                i++;
            }
            return;
        }
        if (this.f3603a != null) {
            while (i < this.f3603a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                    if (TextUtils.equals(br.b.V, str2)) {
                        xAdNativeResponse.onDislikeShow();
                    } else if (TextUtils.equals("click", str2)) {
                        Object obj2 = data.get("reason");
                        xAdNativeResponse.onDislikeClick(obj2 instanceof String ? (String) obj2 : "");
                    } else if (TextUtils.equals("close", str2)) {
                        xAdNativeResponse.onDislikeClose();
                    }
                }
                i++;
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void d() {
        g.a aVar = this.D;
        if (aVar != null) {
            aVar.a();
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.E;
        if (expressAdListener != null) {
            expressAdListener.onLpClosed();
            return;
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.F;
        if (entryAdListener != null) {
            entryAdListener.onLpClosed();
        }
    }

    public String e() {
        return this.x;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void f(IOAdEvent iOAdEvent) {
        if (iOAdEvent == null) {
            return;
        }
        Map<String, Object> data = iOAdEvent.getData();
        int i = 0;
        if (this.D != null && data != null && this.f3603a != null) {
            String str = (String) data.get("instanceInfo");
            while (i < this.f3603a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse != null && xAdNativeResponse.getUniqueId().equals(str)) {
                    this.D.a(xAdNativeResponse, Integer.parseInt((String) data.get("showState")));
                }
                i++;
            }
            return;
        }
        if (this.F == null || data == null || this.u == null) {
            return;
        }
        String str2 = (String) data.get("instanceInfo");
        while (i < this.u.size()) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.u.get(i);
            if (xAdEntryResponse != null && xAdEntryResponse.getUniqueId().equals(str2)) {
                xAdEntryResponse.onADExposureFailed(Integer.parseInt((String) data.get("showState")));
            }
            i++;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void g(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        int i = 0;
        if (this.E != null && this.t != null) {
            while (i < this.t.size()) {
                bs bsVar = (bs) this.t.get(i);
                if (TextUtils.equals(bsVar.a(), str)) {
                    bsVar.a(bsVar);
                }
                i++;
            }
            return;
        }
        if (this.f3603a != null) {
            while (i < this.f3603a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                    xAdNativeResponse.onAdClose(xAdNativeResponse);
                }
                i++;
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void h(IOAdEvent iOAdEvent) {
        String message = iOAdEvent.getMessage();
        int i = 0;
        if (this.D != null && !TextUtils.isEmpty(message) && this.f3603a != null) {
            while (i < this.f3603a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(message)) {
                    this.D.b(xAdNativeResponse);
                }
                i++;
            }
            return;
        }
        if (this.E != null && !TextUtils.isEmpty(message) && this.t != null) {
            while (i < this.t.size()) {
                bs bsVar = (bs) this.t.get(i);
                if (TextUtils.equals(message, bsVar.a())) {
                    bsVar.b();
                }
                i++;
            }
            return;
        }
        if (this.F == null || TextUtils.isEmpty(message) || this.u == null) {
            return;
        }
        while (i < this.u.size()) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.u.get(i);
            if (TextUtils.equals(message, xAdEntryResponse.getUniqueId())) {
                xAdEntryResponse.onAdClick();
            }
            i++;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void i(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (this.E == null || iOAdEvent == null || this.t == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        View view = (View) data.get("expressView");
        int intValue = ((Integer) data.get("viewWidth")).intValue();
        int intValue2 = ((Integer) data.get("viewHeight")).intValue();
        for (int i = 0; i < this.t.size(); i++) {
            bs bsVar = (bs) this.t.get(i);
            if (TextUtils.equals(bsVar.a(), str)) {
                bsVar.a(view, intValue, intValue2);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void j(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (this.E == null || iOAdEvent == null || this.t == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        View view = (View) data.get("expressView");
        int intValue = ((Integer) data.get("error_code")).intValue();
        String str2 = (String) data.get("error_message");
        for (int i = 0; i < this.t.size(); i++) {
            bs bsVar = (bs) this.t.get(i);
            if (TextUtils.equals(bsVar.a(), str)) {
                bsVar.a(view, str2, intValue);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void k(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || this.f3603a == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        String str = (String) data.get("uniqueId");
        String str2 = (String) data.get("type");
        for (int i = 0; i < this.f3603a.size(); i++) {
            XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
            if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                if (TextUtils.equals(br.b.C, str2)) {
                    xAdNativeResponse.onShakeViewDismiss();
                } else if (TextUtils.equals("coupon_float_dismiss", str2)) {
                    xAdNativeResponse.onCouponFloatDismiss();
                } else if (TextUtils.equals("e_commerce_dismiss", str2)) {
                    xAdNativeResponse.onECommerceDismiss();
                } else if (TextUtils.equals("magnetic_patch_dismiss", str2)) {
                    xAdNativeResponse.onMagneticPatchDismiss();
                }
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void l(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || this.f3603a == null || (data = iOAdEvent.getData()) == null) {
            return;
        }
        int code = iOAdEvent.getCode();
        String str = (String) data.remove("uniqueId");
        for (int i = 0; i < this.f3603a.size(); i++) {
            XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
            if (TextUtils.equals(xAdNativeResponse.getUniqueId(), str)) {
                xAdNativeResponse.onAdEvent(code, data);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    @Override // com.baidu.mobads.sdk.internal.bj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mobads.sdk.internal.dg.q():void");
    }

    public void a(BaiduNativeManager.ExpressAdListener expressAdListener) {
        this.E = expressAdListener;
    }

    public void b(Activity activity) {
        JSONObject jSONObject = new JSONObject();
        HashMap hashMap = new HashMap();
        try {
            jSONObject.put("msg", "bindExpressActivity");
            hashMap.put("activity", activity);
        } catch (JSONException e) {
            bv.a().a(e);
        }
        a(jSONObject, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void e(IOAdEvent iOAdEvent) {
        String message = iOAdEvent.getMessage();
        int i = 0;
        if (this.D != null && !TextUtils.isEmpty(message) && this.f3603a != null) {
            while (i < this.f3603a.size()) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(message)) {
                    this.D.a(xAdNativeResponse);
                }
                i++;
            }
            return;
        }
        if (this.E != null && !TextUtils.isEmpty(message) && this.t != null) {
            while (i < this.t.size()) {
                bs bsVar = (bs) this.t.get(i);
                if (TextUtils.equals(message, bsVar.a())) {
                    bsVar.c();
                }
                i++;
            }
            return;
        }
        if (this.F == null || TextUtils.isEmpty(message) || this.u == null) {
            return;
        }
        while (i < this.u.size()) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.u.get(i);
            if (TextUtils.equals(message, xAdEntryResponse.getUniqueId())) {
                xAdEntryResponse.onADExposed();
            }
            i++;
        }
    }

    public void a(BaiduNativeManager.EntryAdListener entryAdListener) {
        this.F = entryAdListener;
    }

    public void a(g.b bVar) {
        this.G = bVar;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void a() {
        IAdInterListener iAdInterListener = this.m;
        if (iAdInterListener == null) {
            this.n = false;
        } else {
            this.n = true;
            iAdInterListener.loadAd(j(), k());
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void d(String str) {
        if (!TextUtils.isEmpty(str) && this.f3603a != null) {
            for (int i = 0; i < this.f3603a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onAdUnionClick();
                }
            }
        }
        if (!TextUtils.isEmpty(str) && this.t != null) {
            for (int i2 = 0; i2 < this.t.size(); i2++) {
                bs bsVar = (bs) this.t.get(i2);
                if (TextUtils.equals(str, bsVar.a())) {
                    bsVar.f();
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.u == null) {
            return;
        }
        for (int i3 = 0; i3 < this.u.size(); i3++) {
            XAdEntryResponse xAdEntryResponse = (XAdEntryResponse) this.u.get(i3);
            if (TextUtils.equals(str, xAdEntryResponse.getUniqueId())) {
                xAdEntryResponse.onAdUnionClick();
            }
        }
    }

    public void b(ViewGroup viewGroup, a aVar) {
        JSONObject jSONObject = new JSONObject();
        HashMap hashMap = new HashMap();
        try {
            jSONObject.put("msg", "destroyExpressView");
            jSONObject.put("uniqueId", aVar.K());
            hashMap.put(TtmlNode.RUBY_CONTAINER, viewGroup);
        } catch (JSONException e) {
            bv.a().a(e);
        }
        a(jSONObject, hashMap);
    }

    public void a(RequestParameters requestParameters) {
        int width = requestParameters.getWidth();
        int height = requestParameters.getHeight();
        if (width > 0 && height > 0) {
            this.z = width;
            this.A = height;
        }
        this.B = requestParameters;
        a(requestParameters.getExtras());
        c(requestParameters.getExt());
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public JSONObject j() {
        this.s = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, this.x);
            this.m.createProdHandler(jSONObject2);
            this.m.setAdContainer(this.h);
            m();
            jSONObject.put(IAdInterListener.AdReqParam.PROD, this.x);
            jSONObject.put(IAdInterListener.AdReqParam.APID, this.y);
            if (cs.a().b()) {
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON,HTML");
            } else {
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON,HTML,CLICK2VIDEO");
            }
            jSONObject.put("n", "1");
            if (!TextUtils.isEmpty(this.q)) {
                jSONObject.put("appid", this.q);
            }
            if ("video".equals(this.x)) {
                jSONObject.put("at", "10");
                jSONObject.put(IAdInterListener.AdReqParam.MIME_TYPE, "video/mp4,image/jpg,image/gif,image/png");
                jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,HTML,MSSP,VIDEO,NMON");
            } else {
                jSONObject.put("at", "2");
            }
            jSONObject.put(IAdInterListener.AdReqParam.WIDTH, "" + this.z);
            jSONObject.put("h", "" + this.A);
            jSONObject.put("msa", 143);
            jSONObject = m.a(jSONObject, b(this.o));
            jSONObject.put("opt", this.H);
            if (this.H == 0) {
                jSONObject.put("optn", 1);
            }
            b(jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public String g() {
        return this.y;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void b(IOAdEvent iOAdEvent) {
        if (this.G == null || iOAdEvent == null || this.f3603a == null) {
            return;
        }
        String message = iOAdEvent.getMessage();
        for (int i = 0; i < this.f3603a.size(); i++) {
            XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
            if (xAdNativeResponse.getUniqueId().equals(message)) {
                this.G.a(xAdNativeResponse);
            }
        }
    }

    public void a(int i) {
        this.H = i;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void f(String str) {
        if (!TextUtils.isEmpty(str) && this.f3603a != null) {
            for (int i = 0; i < this.f3603a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onADFunctionClick();
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            bs bsVar = (bs) this.t.get(i2);
            if (TextUtils.equals(str, bsVar.a())) {
                bsVar.h();
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timeout", this.v);
            jSONObject.put("isCacheVideo", this.w);
            jSONObject.put("cacheVideoOnlyWifi", this.C);
            RequestParameters requestParameters = this.B;
            jSONObject.put("appConfirmPolicy", requestParameters == null ? 1 : requestParameters.getAPPConfirmPolicy());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public void a(int i, int i2) {
        this.I = i;
        this.J = i2;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void e(String str) {
        if (!TextUtils.isEmpty(str) && this.f3603a != null) {
            for (int i = 0; i < this.f3603a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onADPrivacyClick();
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            bs bsVar = (bs) this.t.get(i2);
            if (TextUtils.equals(str, bsVar.a())) {
                bsVar.g();
            }
        }
    }

    public ViewGroup a(a aVar) {
        JSONObject jSONObject = new JSONObject();
        HashMap hashMap = new HashMap();
        try {
            jSONObject.put("msg", "initExpressContainer");
            jSONObject.put("uniqueId", aVar.K());
        } catch (JSONException e) {
            bv.a().a(e);
        }
        a(jSONObject, hashMap);
        Object obj = hashMap.get(TtmlNode.RUBY_CONTAINER);
        if (obj instanceof ViewGroup) {
            return (ViewGroup) obj;
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void b() {
        g.a aVar = this.D;
        if (aVar != null) {
            aVar.b();
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.E;
        if (expressAdListener != null) {
            expressAdListener.onVideoDownloadSuccess();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void b(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && this.f3603a != null) {
            for (int i = 0; i < this.f3603a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onAdDownloadWindow(z);
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            bs bsVar = (bs) this.t.get(i2);
            if (TextUtils.equals(str, bsVar.a())) {
                bsVar.b(z);
            }
        }
    }

    public RequestParameters f() {
        return this.B;
    }

    public void a(ViewGroup viewGroup, a aVar) {
        JSONObject jSONObject = new JSONObject();
        HashMap hashMap = new HashMap();
        try {
            jSONObject.put("msg", "renderExpressView");
            jSONObject.put("uniqueId", aVar.K());
            hashMap.put(IAdInterListener.AdReqParam.WIDTH, Integer.valueOf(this.I));
            hashMap.put("h", Integer.valueOf(this.J));
            hashMap.put(TtmlNode.RUBY_CONTAINER, viewGroup);
        } catch (JSONException e) {
            bv.a().a(e);
        }
        a(jSONObject, hashMap);
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void c() {
        g.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
            return;
        }
        BaiduNativeManager.ExpressAdListener expressAdListener = this.E;
        if (expressAdListener != null) {
            expressAdListener.onVideoDownloadFailed();
        }
    }

    public void c(Map<String, String> map) {
        try {
            HashMap<String, String> a2 = m.a(map);
            if (this.o == null) {
                this.o = new HashMap<>();
            }
            if (a2.isEmpty()) {
                return;
            }
            for (String str : a2.keySet()) {
                if (!TextUtils.isEmpty(str)) {
                    String str2 = a2.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        this.o.put(str, str2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(View view, a aVar, int i) {
        JSONObject jSONObject = new JSONObject();
        HashMap hashMap = new HashMap();
        try {
            jSONObject.put("msg", "switchTheme");
            hashMap.put("view", view);
            hashMap.put("code", Integer.valueOf(i));
        } catch (JSONException e) {
            bv.a().a(e);
        }
        a(jSONObject, hashMap);
        Object obj = hashMap.get("result");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void a(String str, int i, String str2) {
        if (this.D != null) {
            XAdNativeResponse xAdNativeResponse = new XAdNativeResponse(this.i, this, null);
            xAdNativeResponse.setNoAdUniqueId(str2);
            this.D.b(i, str, xAdNativeResponse);
        }
        if (this.E != null) {
            bs bsVar = new bs(this.i, this, null);
            bsVar.a(str2);
            this.E.onNativeFail(i, str, bsVar);
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.F;
        if (entryAdListener != null) {
            entryAdListener.onNativeFail(i, str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void a(int i, String str, String str2) {
        if (this.D != null) {
            XAdNativeResponse xAdNativeResponse = new XAdNativeResponse(this.i, this, null);
            xAdNativeResponse.setNoAdUniqueId(str2);
            this.D.a(i, str, xAdNativeResponse);
        }
        if (this.E != null) {
            bs bsVar = new bs(this.i, this, null);
            bsVar.a(str2);
            this.E.onNoAd(i, str, bsVar);
        }
        BaiduNativeManager.EntryAdListener entryAdListener = this.F;
        if (entryAdListener != null) {
            entryAdListener.onNoAd(i, str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void a(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && this.f3603a != null) {
            for (int i = 0; i < this.f3603a.size(); i++) {
                XAdNativeResponse xAdNativeResponse = (XAdNativeResponse) this.f3603a.get(i);
                if (xAdNativeResponse.getUniqueId().equals(str)) {
                    xAdNativeResponse.onADPermissionShow(z);
                }
            }
        }
        if (TextUtils.isEmpty(str) || this.t == null) {
            return;
        }
        for (int i2 = 0; i2 < this.t.size(); i2++) {
            bs bsVar = (bs) this.t.get(i2);
            if (TextUtils.equals(str, bsVar.a())) {
                bsVar.a(z);
            }
        }
    }

    @Override // com.baidu.mobads.sdk.internal.bj
    public void a(Map<String, String> map) {
        int length;
        if (map == null || map.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap(map);
        HashMap<String, String> hashMap2 = new HashMap<>();
        int i = 0;
        for (String str : ArticleInfo.PREDEFINED_KEYS) {
            if (hashMap.containsKey(str)) {
                String str2 = (String) hashMap.remove(str);
                if (!TextUtils.isEmpty(str2) && (length = str2.length() + i) < 150) {
                    hashMap2.put(str, str2);
                    i = length;
                }
            }
        }
        for (String str3 : ArticleInfo.PREDEFINED_KEYS_UNLIMITED) {
            if (hashMap.containsKey(str3)) {
                String str4 = (String) hashMap.remove(str3);
                if (!TextUtils.isEmpty(str4)) {
                    hashMap2.put(str3, str4);
                }
            }
        }
        if (!hashMap.isEmpty()) {
            for (String str5 : hashMap.keySet()) {
                if (!TextUtils.isEmpty(str5)) {
                    String str6 = (String) hashMap.get(str5);
                    if (!TextUtils.isEmpty(str6)) {
                        int length2 = i + str5.length() + str6.length();
                        if (length2 >= 150) {
                            break;
                        }
                        hashMap2.put("c_" + str5, str6);
                        i = length2 + 2;
                    } else {
                        continue;
                    }
                }
            }
        }
        this.o = hashMap2;
    }
}
