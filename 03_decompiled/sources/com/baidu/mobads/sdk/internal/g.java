package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private dg f3609a;
    private String b;

    public interface a {
        void a();

        void a(int i, String str, NativeResponse nativeResponse);

        void a(NativeResponse nativeResponse);

        void a(NativeResponse nativeResponse, int i);

        void a(List<NativeResponse> list);

        void b();

        void b(int i, String str, NativeResponse nativeResponse);

        void b(NativeResponse nativeResponse);

        void c();
    }

    public interface b {
        void a(NativeResponse nativeResponse);
    }

    public g(Context context, String str, a aVar, boolean z, int i) {
        this(context, aVar, new dg(context, str, "feed", z, i));
    }

    public void a() {
        dg dgVar = this.f3609a;
        if (dgVar != null) {
            dgVar.p();
        }
    }

    public void b() {
        b((RequestParameters) null);
    }

    public g(Context context, String str, BaiduNativeManager.ExpressAdListener expressAdListener, boolean z, int i) {
        dg dgVar = new dg(context, str, "feed", z, i);
        this.f3609a = dgVar;
        dgVar.a(expressAdListener);
        this.f3609a.a(1);
    }

    public void b(RequestParameters requestParameters) {
        if (requestParameters == null) {
            requestParameters = new RequestParameters.Builder().build();
        }
        dg dgVar = this.f3609a;
        if (dgVar != null) {
            dgVar.h(this.b);
        }
        this.f3609a.a(requestParameters);
        this.f3609a.a();
    }

    public void a(b bVar) {
        dg dgVar = this.f3609a;
        if (dgVar != null) {
            dgVar.a(bVar);
        }
    }

    public void a(int i) {
        dg dgVar = this.f3609a;
        if (dgVar != null) {
            dgVar.r = i;
        }
    }

    public g(Context context, String str, BaiduNativeManager.EntryAdListener entryAdListener, boolean z, int i) {
        dg dgVar = new dg(context, str, IAdInterListener.AdProdType.PRODUCT_SONES, z, i);
        this.f3609a = dgVar;
        dgVar.a(entryAdListener);
    }

    public void a(boolean z) {
        dg dgVar = this.f3609a;
        if (dgVar != null) {
            dgVar.b(z);
        }
    }

    public void b(String str) {
        this.b = str;
    }

    public g(Context context, String str, a aVar, boolean z, int i, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            if (str2.equals(IAdInterListener.AdProdType.PRODUCT_INSITE)) {
                this.f3609a = new dg(context, str, IAdInterListener.AdProdType.PRODUCT_INSITE, z, i);
            } else if (str2.equals(IAdInterListener.AdProdType.PRODUCT_SUG)) {
                this.f3609a = new dg(context, str, IAdInterListener.AdProdType.PRODUCT_SUG, z, i);
            } else if (str2.equals(IAdInterListener.AdProdType.PRODUCT_PREROLL)) {
                this.f3609a = new dg(context, str, "video", z, i);
            } else {
                this.f3609a = new dg(context, str, "feed", z, i);
            }
        }
        this.f3609a.a(aVar);
    }

    public String a(RequestParameters requestParameters) {
        if (this.f3609a == null) {
            return null;
        }
        if (requestParameters == null) {
            requestParameters = new RequestParameters.Builder().build();
        }
        this.f3609a.h(this.b);
        this.f3609a.a(requestParameters);
        return this.f3609a.l();
    }

    public void a(String str) {
        dg dgVar = this.f3609a;
        if (dgVar != null) {
            dgVar.b(str);
        }
    }

    public g(Context context, a aVar, dg dgVar) {
        this.f3609a = dgVar;
        dgVar.a(aVar);
    }
}
