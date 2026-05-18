package com.hihonor.adsdk.base.callback;

import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.callback.filter.ResFilterBean;
import com.hihonor.adsdk.base.net.ApiResult;
import com.hihonor.adsdk.base.net.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i<RESP> implements com.hihonor.adsdk.base.net.f<RESP> {
    private static final String hnadsc = "HttpCallbackProxy";
    protected e<RESP> hnadsa;
    protected boolean hnadsb = false;

    public i(e<RESP> eVar) {
        this.hnadsa = eVar;
    }

    public void hnadsa(String str, RESP resp, String str2) {
    }

    public void hnadsb(RESP resp) {
        if (this.hnadsb) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "Resp isSuccess, but timeout", new Object[0]);
            hnadsd(resp);
            hnadsc(resp);
            return;
        }
        ResFilterBean hnadsa = hnadsa((i<RESP>) resp);
        if (hnadsa == null) {
            this.hnadsa.hnadsa(String.valueOf(ErrorCode.AD_EXCEPTION_FILTERED), new Throwable("ResFilterBean is null by adDataFiltered end. Normally does not appearAD_FILTERING_LIST list is null"));
            hnadsc(resp);
            return;
        }
        if (hnadsa.isNeedFilter() && hnadsa.isEmptyResult()) {
            this.hnadsa.hnadsa(String.valueOf(30012), new Throwable("AD filter by SDK, ad list is empty.AD_FILTERING_LIST" + com.hihonor.adsdk.base.j.g.hnadsa(hnadsa.getListResultsData())));
        } else {
            this.hnadsa.hnadsa(resp);
        }
        hnadsc(resp);
    }

    public void hnadsc(RESP resp) {
    }

    public void hnadsd(RESP resp) {
    }

    public void hnadsa(ApiResult<RESP> apiResult, boolean z) {
        this.hnadsb = z;
        hnadsa((ApiResult) apiResult);
    }

    public void hnadsa(String str, Throwable th, boolean z) {
        this.hnadsb = z;
        hnadsa(str, th);
    }

    @Override // com.hihonor.adsdk.base.net.f
    public void hnadsa(ApiResult<RESP> apiResult) {
        RESP resp;
        if (this.hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "apiCallback is null", new Object[0]);
            return;
        }
        if (apiResult == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "Resp is null", new Object[0]);
            hnadsa(String.valueOf(30006), new Throwable(d.a.hnadsd), (Throwable) null);
        } else if (apiResult.hnadsa() && (resp = apiResult.data) != null) {
            hnadsb(resp);
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "Resp isSuccess is false", new Object[0]);
            hnadsa(apiResult.errorCode, new Throwable(apiResult.errorMessage), (Throwable) apiResult.data);
        }
    }

    @Override // com.hihonor.adsdk.base.net.f
    public void hnadsa(String str, Throwable th) {
        hnadsa(str, th, (Throwable) null);
    }

    public void hnadsa(String str, Throwable th, RESP resp) {
        hnadsa(str, (String) resp, th.getMessage());
        if (this.hnadsb) {
            return;
        }
        this.hnadsa.hnadsa(str, th);
    }

    public ResFilterBean hnadsa(RESP resp) {
        return new ResFilterBean();
    }
}
