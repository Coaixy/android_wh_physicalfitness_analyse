package com.hihonor.adsdk.base.h;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.bean.BaseAdInfoResp;
import com.hihonor.adsdk.base.bean.b;
import com.hihonor.adsdk.base.h.b;
import com.hihonor.adsdk.base.init.InitCallback;
import com.hihonor.adsdk.base.init.i;
import com.hihonor.adsdk.base.net.ApiResult;
import com.hihonor.adsdk.base.net.request.BaseRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.RequestBody;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class b implements d {
    private static final String hnadsh = "AdRequest";
    protected final Handler hnadsa = new Handler(Looper.getMainLooper());
    protected final AtomicBoolean hnadsb = new AtomicBoolean(false);
    protected long hnadsc;
    protected int hnadsd;
    protected com.hihonor.adsdk.base.callback.f hnadse;
    private com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> hnadsf;
    protected String hnadsg;

    public b(int i) {
        this.hnadsd = i;
    }

    private void hnadsb(final long j) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsh, "Send timeout msg, media set ad timeout millis is %s ms", Long.valueOf(j));
        if (j <= 0) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsh, "timeout millis is 0 ms.", new Object[0]);
        } else {
            this.hnadsa.removeCallbacksAndMessages(null);
            this.hnadsa.postDelayed(new Runnable() { // from class: ah1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.hnadsa(j);
                }
            }, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hnadsd, reason: merged with bridge method [inline-methods] */
    public void hnadsc(com.hihonor.adsdk.base.bean.a aVar) {
        Context context = HnAds.get().getContext();
        AdSlot hnadsa = aVar.hnadsa();
        BaseRequest hnadsa2 = com.hihonor.adsdk.base.net.request.a.hnadsa(hnadsa, aVar.hnadsb());
        RequestBody hnadsa3 = com.hihonor.adsdk.base.net.request.a.hnadsa(context, hnadsa2);
        this.hnadsg = aVar.hnadsd();
        com.hihonor.adsdk.base.net.e hnadsa4 = hnadsa(context, hnadsa2);
        this.hnadsc = System.currentTimeMillis();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsh, "AdRepository#requestAdInfo#Start load ad", new Object[0]);
        com.hihonor.adsdk.base.bean.b hnadsa5 = new b.a().hnadsa(aVar.hnadsb()).hnadsd(hnadsa.getLoadType()).hnadsb(this.hnadsg).hnadsc(hnadsa.getSlotId()).hnadsc(com.hihonor.adsdk.base.b.hnadsa(hnadsa)).hnadsb(hnadsa.getTimeOutMillis()).hnadse(hnadsa.getRenderType()).hnadsa(this.hnadsc).hnadsb(hnadsa.getDataType()).hnadsa(com.hihonor.adsdk.base.g.c.hnadsa(hnadsa)).hnadsa(hnadsb()).hnadsa();
        if (i.hnadsa(hnadsa)) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsh, "is polymerization ad load", new Object[0]);
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsh, "is honor ad load", new Object[0]);
            hnadsb(hnadsa.getTimeOutMillis());
        }
        com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> hnadsc = aVar.hnadsc();
        this.hnadsf = hnadsc;
        this.hnadse = new com.hihonor.adsdk.base.callback.f(hnadsa5, hnadsc);
        hnadsa(hnadsa4, hnadsa3);
    }

    public abstract String hnadsa();

    @Override // com.hihonor.adsdk.base.h.d
    public void hnadsa(@NonNull final com.hihonor.adsdk.base.bean.a aVar) {
        if (!hnadsb(aVar)) {
            com.hihonor.adsdk.base.net.o.b.hnadsa().hnadsb(aVar.hnadsd());
        } else if (com.hihonor.adsdk.base.init.b.hnadsc().hnadsg()) {
            hnadsc(aVar);
        } else {
            com.hihonor.adsdk.base.init.b.hnadsc().hnadsa(new InitCallback() { // from class: jg1
                @Override // com.hihonor.adsdk.base.init.InitCallback
                public final void onResult() {
                    com.hihonor.adsdk.base.h.b.this.hnadsc(aVar);
                }
            });
        }
    }

    public abstract void hnadsa(com.hihonor.adsdk.base.net.e eVar, RequestBody requestBody, com.hihonor.adsdk.base.net.f<BaseAdInfoResp> fVar);

    public abstract boolean hnadsb();

    public class a implements com.hihonor.adsdk.base.net.f<BaseAdInfoResp> {
        public a() {
        }

        @Override // com.hihonor.adsdk.base.net.f
        public void hnadsa(ApiResult<BaseAdInfoResp> apiResult) {
            b.this.hnadsa.removeCallbacksAndMessages(null);
            com.hihonor.adsdk.common.b.b.hnadsc(b.hnadsh, "Ads response success time consuming is %s. isTimeout= %s", Long.valueOf(System.currentTimeMillis() - b.this.hnadsc), Boolean.valueOf(b.this.hnadsb.get()));
            b bVar = b.this;
            bVar.hnadse.hnadsa(apiResult, bVar.hnadsb.get());
        }

        @Override // com.hihonor.adsdk.base.net.f
        public void hnadsa(String str, Throwable th) {
            b.this.hnadsa.removeCallbacksAndMessages(null);
            com.hihonor.adsdk.common.b.b.hnadsc(b.hnadsh, "Ads response fail time consuming is %s. isTimeout= %s", Long.valueOf(System.currentTimeMillis() - b.this.hnadsc), Boolean.valueOf(b.this.hnadsb.get()));
            b bVar = b.this;
            bVar.hnadse.hnadsa(str, th, bVar.hnadsb.get());
        }
    }

    private boolean hnadsb(@NonNull com.hihonor.adsdk.base.bean.a aVar) {
        if (com.hihonor.adsdk.base.net.i.hnadsc()) {
            return true;
        }
        com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> hnadsc = aVar.hnadsc();
        if (hnadsc != null) {
            hnadsc.hnadsa(String.valueOf(1012), new Throwable(ErrorCode.NOT_NETWORK_MSG));
        }
        com.hihonor.adsdk.common.b.b.hnadse(hnadsh, ErrorCode.NOT_NETWORK_MSG, new Object[0]);
        return false;
    }

    public com.hihonor.adsdk.base.net.e hnadsa(Context context, BaseRequest baseRequest) {
        return com.hihonor.adsdk.base.net.request.a.hnadsa(context, hnadsa(), baseRequest.getJsonCache(), this.hnadsg);
    }

    public void hnadsa(com.hihonor.adsdk.base.net.e eVar, RequestBody requestBody) {
        com.hihonor.adsdk.common.b.b.hnadsc("ApiCall", "AdRequest开始请求", new Object[0]);
        com.hihonor.adsdk.base.net.o.b.hnadsa().hnadsa(this.hnadsg, 1);
        hnadsa(eVar, requestBody, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(long j) {
        this.hnadsb.set(true);
        String format = String.format("Ad response timed out, timeout: %s", Long.valueOf(j));
        com.hihonor.adsdk.base.callback.e<BaseAdInfoResp> eVar = this.hnadsf;
        if (eVar != null) {
            eVar.hnadsa(String.valueOf(ErrorCode.AD_LOADING_TIME_OUT), new Throwable(format));
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsh, format, new Object[0]);
    }
}
