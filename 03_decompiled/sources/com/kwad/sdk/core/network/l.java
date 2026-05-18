package com.kwad.sdk.core.network;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.network.idc.DomainException;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.by;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class l<R extends f, T extends BaseResultData> extends a<R> {
    public static String HTTP_CODE_ERROR_MSG = "网络错误";
    private static final String TAG = "Networking";

    @Nullable
    private g<R, T> mListener = null;
    private final com.kwad.sdk.core.network.b.b mMonitorRecorder = com.kwad.sdk.core.network.b.c.Mw();

    private void checkAndSetHasData(BaseResultData baseResultData) {
        if (baseResultData.hasData()) {
            this.mMonitorRecorder.eo(1);
        }
    }

    private void checkIpDirect(c cVar) {
        com.kwad.sdk.service.a.f fVar;
        if (cVar == null || cVar.LZ() || (fVar = (com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)) == null || !aq.isNetworkConnected(fVar.getContext())) {
            return;
        }
        com.kwad.sdk.ip.direct.a.Ri();
    }

    private String getHostTypeByUrl(@NonNull String str) {
        return str.contains("/rest/zt/emoticon/package/list") ? "zt" : "api";
    }

    private void notifyOnErrorListener(@NonNull R r, c cVar, String str) {
        String url = r.getUrl();
        DomainException domainException = new DomainException(cVar.aSi, cVar.aSj);
        com.kwad.sdk.core.network.idc.a.Mh().a(url, getHostTypeByUrl(url), domainException);
        notifyOnErrorListener((l<R, T>) r, cVar.code, str);
    }

    private void notifyOnStartRequest(@NonNull R r) {
        g<R, T> gVar = this.mListener;
        if (gVar == null) {
            return;
        }
        gVar.onStartRequest(r);
    }

    private void notifyOnSuccess(@NonNull R r, T t) {
        if (com.kwad.sdk.core.network.idc.a.Mh().Mj()) {
            String hostTypeByUrl = getHostTypeByUrl(r.getUrl());
            if ("api".equals(hostTypeByUrl)) {
                com.kwad.sdk.core.network.idc.a.Mh().eL(hostTypeByUrl);
            }
        }
        g<R, T> gVar = this.mListener;
        if (gVar == null) {
            return;
        }
        gVar.onSuccess(r, t);
        this.mMonitorRecorder.Mv();
    }

    private void onRequest(@NonNull g<R, T> gVar) {
        this.mMonitorRecorder.Mp();
        this.mListener = gVar;
    }

    private void parseCommonData(String str, String str2) {
        try {
            q.Md().W(str, new JSONObject(str2).optString("requestSessionData"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void reportSdkCaughtException(Throwable th) {
        if (enableCrashReport()) {
            ServiceProvider.reportSdkCaughtException(th);
        } else {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    private void setMonitorRequestId(@NonNull f fVar) {
        Map<String, String> header = fVar.getHeader();
        if (header != null) {
            String str = header.get(d.TRACK_ID_KEY);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mMonitorRecorder.eV(str);
        }
    }

    public void afterParseData(T t) {
    }

    @Override // com.kwad.sdk.core.network.a
    public void cancel() {
        super.cancel();
        this.mListener = null;
    }

    public boolean enableCrashReport() {
        return true;
    }

    public boolean enableMonitorReport() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.a
    @WorkerThread
    public void fetchImpl() {
        R r = null;
        c cVar = null;
        try {
            this.mMonitorRecorder.Mt();
            R createRequest = createRequest();
            try {
                notifyOnStartRequest(createRequest);
                this.mMonitorRecorder.eR(createRequest.getUrl()).eS(createRequest.getUrl());
                setMonitorRequestId(createRequest);
                if (aq.isNetworkConnected(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext())) {
                    try {
                        String url = createRequest.getUrl();
                        AdHttpProxy EF = com.kwad.sdk.g.EF();
                        if (EF instanceof com.kwad.sdk.core.network.c.b) {
                            this.mMonitorRecorder.eU("ok_http").Ms();
                        } else {
                            this.mMonitorRecorder.eU("http").Ms();
                        }
                        cVar = isPostByJson() ? EF.doPost(url, createRequest.getHeader(), createRequest.getBody()) : EF.doPost(url, createRequest.getHeader(), createRequest.getBodyMap());
                        com.kwad.sdk.core.d.c.i(TAG, "url: " + url + ", response: " + cVar);
                    } catch (Exception e) {
                        notifyOnErrorListener((l<R, T>) createRequest, e.aSv.errorCode, by.y(e));
                        com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                        this.mMonitorRecorder.eT("requestError:" + e.getMessage());
                    }
                    this.mMonitorRecorder.Mq().Mr().eq(com.kwad.sdk.ip.direct.a.getType());
                    try {
                        onResponse(createRequest, cVar);
                    } catch (Exception e2) {
                        notifyOnErrorListener((l<R, T>) createRequest, e.aSv.errorCode, by.y(e2));
                        this.mMonitorRecorder.eT("onResponseError:" + e2.getMessage());
                        com.kwad.sdk.core.d.c.w(TAG, "jky onResponseError: " + createRequest.getUrl());
                        com.kwad.sdk.core.d.c.printStackTraceOnly(e2);
                    }
                } else {
                    e eVar = e.aSo;
                    notifyOnErrorListener((l<R, T>) createRequest, eVar.errorCode, eVar.msg);
                    this.mMonitorRecorder.en(e.aSo.errorCode).eT(e.aSo.msg);
                }
            } catch (Throwable th) {
                th = th;
                r = createRequest;
                try {
                    try {
                        this.mMonitorRecorder.eT("requestError:" + th.getMessage());
                    } catch (Exception unused) {
                    }
                    notifyOnErrorListener((l<R, T>) r, e.aSv.errorCode, by.y(th));
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                    try {
                        if (enableMonitorReport()) {
                            this.mMonitorRecorder.report();
                        }
                    } catch (Exception unused2) {
                    }
                } finally {
                    try {
                        if (enableMonitorReport()) {
                            this.mMonitorRecorder.report();
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean isPostByJson() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.a
    public void onResponse(R r, c cVar) {
        if (cVar == null) {
            e eVar = e.aSo;
            notifyOnErrorListener((l<R, T>) r, eVar.errorCode, eVar.msg);
            this.mMonitorRecorder.eT("responseBase is null");
            com.kwad.sdk.core.d.c.e(TAG, "request responseBase is null");
            return;
        }
        this.mMonitorRecorder.en(cVar.code);
        checkIpDirect(cVar);
        if (TextUtils.isEmpty(cVar.aSk) || !cVar.LZ()) {
            notifyOnErrorListener((l<R, T>) r, cVar, HTTP_CODE_ERROR_MSG);
            this.mMonitorRecorder.eT("httpCodeError:" + cVar.code + ":" + cVar.aSk);
            StringBuilder sb = new StringBuilder("request responseBase httpCodeError:");
            sb.append(cVar.code);
            com.kwad.sdk.core.d.c.w(TAG, sb.toString());
            return;
        }
        try {
            parseCommonData(r.getUrl(), cVar.aSk);
            T parseData = parseData(cVar.aSk);
            afterParseData(parseData);
            if (cVar.aSk != null) {
                this.mMonitorRecorder.aB(r7.length()).Mu().ep(parseData.result);
            }
            if (!parseData.isResultOk()) {
                this.mMonitorRecorder.eT("serverCodeError:" + parseData.result + ":" + parseData.errorMsg);
                if (parseData.notifyFailOnResultError()) {
                    notifyOnErrorListener((l<R, T>) r, parseData.result, parseData.errorMsg);
                    return;
                }
            }
            if (parseData.isDataEmpty()) {
                notifyOnErrorListener((l<R, T>) r, e.aSq.errorCode, !TextUtils.isEmpty(parseData.testErrorMsg) ? parseData.testErrorMsg : e.aSq.msg);
            } else {
                checkAndSetHasData(parseData);
                notifyOnSuccess(r, parseData);
            }
        } catch (Exception e) {
            e eVar2 = e.aSp;
            notifyOnErrorListener((l<R, T>) r, eVar2.errorCode, eVar2.msg);
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            this.mMonitorRecorder.eT("parseDataError:" + e.getMessage());
        }
    }

    @NonNull
    public abstract T parseData(String str);

    public void request(@NonNull g<R, T> gVar) {
        try {
            onRequest(gVar);
            fetch();
        } catch (Throwable th) {
            notifyOnErrorListener((l<R, T>) null, e.aSv.errorCode, by.y(th));
            reportSdkCaughtException(th);
        }
    }

    private void notifyOnErrorListener(@NonNull R r, int i, String str) {
        try {
            h.Ma().b(r, i);
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
        g<R, T> gVar = this.mListener;
        if (gVar == null) {
            return;
        }
        gVar.onError(r, i, str);
        this.mMonitorRecorder.Mv();
    }
}
