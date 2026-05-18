package com.byazt.zng;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.bgw.IDownloadListener;
import com.byazt.hv.jf;
import com.byazt.leu.BaseException;
import com.byazt.oqj.EnqueueType;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.igexin.push.core.b;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 667, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements IDownloadListener {
    public String eb;
    public String ix;
    public InterfaceC0336st k;
    public String l;
    public boolean re;
    public String st;
    public int mi = 0;
    public boolean dm = true;

    /* renamed from: com.byazt.zng.st$st, reason: collision with other inner class name */
    public interface InterfaceC0336st {
        void ix(DownloadInfo downloadInfo);

        void ix(DownloadInfo downloadInfo, int i);

        void st(DownloadInfo downloadInfo);

        void st(DownloadInfo downloadInfo, int i);

        void st(DownloadInfo downloadInfo, BaseException baseException);

        void st(DownloadInfo downloadInfo, BaseException baseException, int i);
    }

    public st(String str, String str2, String str3, String str4, boolean z, InterfaceC0336st interfaceC0336st) {
        this.st = str2;
        this.ix = str3;
        this.l = str4;
        this.k = interfaceC0336st;
        this.eb = str;
        this.re = z;
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        if (!this.dm) {
            InterfaceC0336st interfaceC0336st = this.k;
            if (interfaceC0336st != null) {
                interfaceC0336st.st(downloadInfo, baseException, this.mi);
                return;
            }
            return;
        }
        this.dm = false;
        InterfaceC0336st interfaceC0336st2 = this.k;
        if (interfaceC0336st2 != null) {
            interfaceC0336st2.st(downloadInfo, baseException);
        }
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        int i = this.mi + 1;
        this.mi = i;
        InterfaceC0336st interfaceC0336st = this.k;
        if (interfaceC0336st != null) {
            if (this.dm) {
                interfaceC0336st.st(downloadInfo);
            } else {
                interfaceC0336st.ix(downloadInfo, i);
            }
        }
    }

    @Override // com.byazt.bgw.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (!this.dm) {
            InterfaceC0336st interfaceC0336st = this.k;
            if (interfaceC0336st != null) {
                interfaceC0336st.st(downloadInfo, this.mi);
                return;
            }
            return;
        }
        this.dm = false;
        InterfaceC0336st interfaceC0336st2 = this.k;
        if (interfaceC0336st2 != null) {
            interfaceC0336st2.ix(downloadInfo);
        }
    }

    public void st(Context context) {
        DownloadTask monitorScene = com.byazt.juy.ix.with(context).url(this.st).name(this.l).onlyWifi(this.re).savePath(new File(this.ix).getAbsolutePath()).downloadSetting(st()).enqueueType(EnqueueType.ENQUEUE_TAIL).needIndependentProcess(false).subThreadListener(this).monitorScene("plugin_downloader");
        com.byazt.ytr.st.st(com.byazt.juy.l.st(this.st, new File(this.ix).getAbsolutePath()), st());
        monitorScene.asyncDownload(null);
    }

    private JSONObject st() {
        JSONObject jSONObject;
        JSONObject optJSONObject;
        JSONObject ph = jf.ix().ph();
        if (ph == null) {
            return null;
        }
        String optString = ph.optString(b.X);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(optString);
            optJSONObject = jSONObject.optJSONObject(this.eb);
        } catch (JSONException unused) {
        }
        if (optJSONObject != null) {
            return optJSONObject;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("default");
        if (optJSONObject2 != null) {
            return optJSONObject2;
        }
        return null;
    }
}
