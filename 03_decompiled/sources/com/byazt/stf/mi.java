package com.byazt.stf;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.bk.IDownloadHttpService;
import com.efs.sdk.base.Constants;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

@com.byazt.od.st(st = {0, 1, 314, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements IDownloadHttpService {
    public final com.byazt.eox.dm<String, OkHttpClient> st = new com.byazt.eox.dm<>(4, 8);

    private OkHttpClient st(String str, final String str2) {
        try {
            final String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(str2)) {
                String str3 = host + BundleUtil.UNDERLINE_TAG + str2;
                synchronized (this.st) {
                    try {
                        OkHttpClient okHttpClient = this.st.get(str3);
                        if (okHttpClient != null) {
                            return okHttpClient;
                        }
                        OkHttpClient.Builder jf = com.byazt.juy.l.jf();
                        jf.dns(new Dns() { // from class: com.byazt.stf.mi.2
                        });
                        OkHttpClient build = jf.build();
                        synchronized (this.st) {
                            this.st.put(str3, build);
                        }
                        return build;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            com.byazt.hd.ax.st(th2);
        }
        return com.byazt.juy.l.q();
    }

    @Override // com.byazt.bk.IDownloadHttpService
    public com.byazt.bk.lg downloadWithConnection(int i, String str, List<com.byazt.yon.l> list) throws IOException {
        String str2;
        Request.Builder url = new Request.Builder().url(str);
        if (list == null || list.size() <= 0) {
            str2 = null;
        } else {
            str2 = null;
            for (com.byazt.yon.l lVar : list) {
                String st = lVar.st();
                if (str2 == null && "ss_d_request_host_ip_114".equals(st)) {
                    str2 = lVar.ix();
                } else {
                    url.addHeader(st, com.byazt.eox.re.mi(lVar.ix()));
                }
            }
        }
        OkHttpClient st2 = !TextUtils.isEmpty(str2) ? st(str, str2) : com.byazt.juy.l.q();
        if (st2 == null) {
            throw new IOException("can't get httpClient");
        }
        final Call newCall = st2.newCall(url.build());
        final Response execute = newCall.execute();
        if (execute == null) {
            throw new IOException("can't get response");
        }
        final ResponseBody body = execute.body();
        if (body == null) {
            return null;
        }
        InputStream byteStream = body.byteStream();
        String header = execute.header("Content-Encoding");
        final InputStream gZIPInputStream = (header == null || !Constants.CP_GZIP.equalsIgnoreCase(header) || (byteStream instanceof GZIPInputStream)) ? byteStream : new GZIPInputStream(byteStream);
        return new com.byazt.bk.eb() { // from class: com.byazt.stf.mi.1
            @Override // com.byazt.bk.st
            public String eb() {
                return "";
            }

            @Override // com.byazt.bk.mi
            public int ix() throws IOException {
                return execute.code();
            }

            @Override // com.byazt.bk.lg
            public void k() {
                try {
                    ResponseBody responseBody = body;
                    if (responseBody != null) {
                        responseBody.close();
                    }
                    Call call = newCall;
                    if (call == null || call.getCanceled()) {
                        return;
                    }
                    newCall.cancel();
                } catch (Throwable unused) {
                }
            }

            @Override // com.byazt.bk.mi
            public void l() {
                Call call = newCall;
                if (call == null || call.getCanceled()) {
                    return;
                }
                newCall.cancel();
            }

            @Override // com.byazt.bk.lg
            public InputStream st() throws IOException {
                return gZIPInputStream;
            }

            @Override // com.byazt.bk.mi
            public String st(String str3) {
                return execute.header(str3);
            }
        };
    }
}
