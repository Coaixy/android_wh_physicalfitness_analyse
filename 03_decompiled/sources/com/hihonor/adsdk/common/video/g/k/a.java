package com.hihonor.adsdk.common.video.g.k;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.common.f.q;
import com.hihonor.adsdk.common.video.g.d;
import com.hihonor.adsdk.common.video.g.f;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Map;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a implements b {
    private static final String hnadsg = "HttpUrlSource";
    private static final OkHttpClient hnadsh = new OkHttpClient();
    public final String hnadsa;
    private Call hnadsb;
    private InputStream hnadsc;
    private volatile long hnadsd;
    private volatile String hnadse;
    private Map<String, String> hnadsf;

    public a(String str) {
        this(str, com.hihonor.adsdk.common.video.g.l.a.hnadsd(str));
    }

    private Response hnadsb(long j) throws IOException {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Open okHttpClient ");
        if (j > 0) {
            str = " with offset " + j;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(" to ");
        sb.append(this.hnadsa);
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsg, (Object) sb.toString());
        Request.Builder url = new Request.Builder().url(this.hnadsa);
        if (this.hnadsf != null) {
            hnadsa(url);
        }
        if (j > 0) {
            url.addHeader("Range", "bytes=" + j + "-");
        }
        Call newCall = hnadsh.newCall(url.build());
        this.hnadsb = newCall;
        return newCall.execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void hnadsc() throws com.hihonor.adsdk.common.video.g.f {
        /*
            r8 = this;
            java.lang.String r0 = "Error fetching info from "
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Read content info from "
            r1.append(r2)
            java.lang.String r2 = r8.hnadsa
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "HttpUrlSource"
            com.hihonor.adsdk.common.b.b.hnadsa(r2, r1)
            r3 = 0
            r1 = 0
            okhttp3.Response r3 = r8.hnadsb(r3)     // Catch: java.lang.Throwable -> L87 java.io.IOException -> L8a
            long r4 = r8.hnadsa(r3)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r8.hnadsd = r4     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r4 = "Content-Type"
            java.lang.String r4 = r3.header(r4)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r8.hnadse = r4     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            okhttp3.ResponseBody r4 = r3.body()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            if (r4 == 0) goto L7d
            okhttp3.ResponseBody r4 = r3.body()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.io.InputStream r1 = r4.byteStream()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r4.<init>()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r5 = "Content info for `"
            r4.append(r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r5 = r8.hnadsa     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r4.append(r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r5 = "`: mime: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r5 = r8.hnadse     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r4.append(r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r5 = ", content-length: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            long r5 = r8.hnadsd     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r4.append(r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            com.hihonor.adsdk.common.b.b.hnadsc(r2, r4, r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            com.hihonor.adsdk.common.video.g.l.a.hnadsa(r1)
            okhttp3.Call r0 = r8.hnadsb
            r0.cancel()
            return
        L73:
            r0 = move-exception
            r7 = r3
            r3 = r1
            r1 = r7
            goto Lc5
        L78:
            r4 = move-exception
            r7 = r3
            r3 = r1
            r1 = r7
            goto L8c
        L7d:
            com.hihonor.adsdk.common.video.g.f r4 = new com.hihonor.adsdk.common.video.g.f     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            java.lang.String r5 = "Error fetching info,response body is null"
            r6 = 30059(0x756b, float:4.2122E-41)
            r4.<init>(r6, r5)     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
            throw r4     // Catch: java.lang.Throwable -> L73 java.io.IOException -> L78
        L87:
            r0 = move-exception
            r3 = r1
            goto Lc5
        L8a:
            r4 = move-exception
            r3 = r1
        L8c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r5.<init>()     // Catch: java.lang.Throwable -> Lc4
            r5.append(r0)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r6 = r8.hnadsa     // Catch: java.lang.Throwable -> Lc4
            r5.append(r6)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object[] r6 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> Lc4
            com.hihonor.adsdk.common.b.b.hnadsb(r2, r5, r6)     // Catch: java.lang.Throwable -> Lc4
            com.hihonor.adsdk.common.video.g.f r2 = new com.hihonor.adsdk.common.video.g.f     // Catch: java.lang.Throwable -> Lc4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            r5.<init>()     // Catch: java.lang.Throwable -> Lc4
            r5.append(r0)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r0 = r8.hnadsa     // Catch: java.lang.Throwable -> Lc4
            r5.append(r0)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> Lc4
            r5.append(r0)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> Lc4
            r4 = 30058(0x756a, float:4.212E-41)
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> Lc4
            throw r2     // Catch: java.lang.Throwable -> Lc4
        Lc4:
            r0 = move-exception
        Lc5:
            com.hihonor.adsdk.common.video.g.l.a.hnadsa(r3)
            if (r1 == 0) goto Lcf
            okhttp3.Call r1 = r8.hnadsb
            r1.cancel()
        Lcf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.common.video.g.k.a.hnadsc():void");
    }

    @Override // com.hihonor.adsdk.common.video.g.k.b
    public void hnadsa(long j) throws f {
        try {
            Response hnadsb = hnadsb(j);
            this.hnadse = hnadsb.header("Content-Type");
            if (hnadsb.body() == null) {
                throw new f(d.hnadsb, "Error opening okHttpClient,response.body is null");
            }
            this.hnadsc = new BufferedInputStream(hnadsb.body().byteStream(), 8192);
            this.hnadsd = hnadsa(hnadsb, j, hnadsb.code());
        } catch (IOException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsg, "open, IOException: " + e.getMessage(), new Object[0]);
            throw new f(d.hnadsa, "Error opening okHttpClient for " + this.hnadsa + " with offset " + j + e.getMessage());
        }
    }

    public synchronized String hnadsd() throws f {
        try {
            if (TextUtils.isEmpty(this.hnadse)) {
                hnadsc();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.hnadse;
    }

    public String hnadse() {
        return this.hnadsa;
    }

    @NonNull
    public String toString() {
        return "HttpUrlSource{url='" + this.hnadsa + com.alipay.sdk.util.f.d;
    }

    public a(String str, Map<String, String> map) {
        this(str, com.hihonor.adsdk.common.video.g.l.a.hnadsd(str));
        this.hnadsf = map;
    }

    public a(@NonNull String str, String str2) {
        this.hnadsb = null;
        this.hnadsd = -2147483648L;
        this.hnadsa = str;
        this.hnadse = str2;
    }

    public a(a aVar) {
        this.hnadsb = null;
        this.hnadsd = -2147483648L;
        this.hnadsa = aVar.hnadsa;
        this.hnadse = aVar.hnadse;
        this.hnadsd = aVar.hnadsd;
    }

    private void hnadsa(Request.Builder builder) {
        for (Map.Entry<String, String> entry : this.hnadsf.entrySet()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsg, "request header key:" + entry.getKey() + " Value" + entry.getValue(), new Object[0]);
            builder.addHeader(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.hihonor.adsdk.common.video.g.k.b
    public synchronized long hnadsb() throws f {
        try {
            if (this.hnadsd == -2147483648L) {
                hnadsc();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.hnadsd;
    }

    private long hnadsa(Response response, long j, int i) {
        long hnadsa = hnadsa(response);
        return i == 200 ? hnadsa : i == 206 ? hnadsa + j : this.hnadsd;
    }

    private long hnadsa(Response response) {
        return q.hnadsa(response.header("Content-Length", "-1"), -1L);
    }

    @Override // com.hihonor.adsdk.common.video.g.k.b
    public int hnadsa(byte[] bArr) throws f {
        InputStream inputStream = this.hnadsc;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsg, "read, InterruptedIOException: " + e.getMessage(), new Object[0]);
                throw new f(d.hnadsa, "Reading source " + this.hnadsa + " is interrupted: " + e.getMessage());
            } catch (IOException e2) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsg, "read, IOException: " + e2.getMessage(), new Object[0]);
                throw new f(d.hnadsa, "Error reading data from " + this.hnadsa + e2.getMessage());
            }
        }
        throw new f(d.hnadsb, "Error reading data from " + this.hnadsa + ": okHttpClient is absent!");
    }

    @Override // com.hihonor.adsdk.common.video.g.k.b
    public void hnadsa() throws f {
        Call call = this.hnadsb;
        if (call != null) {
            call.cancel();
        }
        InputStream inputStream = this.hnadsc;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsg, "close, inputStream close IOException: " + e.getMessage(), new Object[0]);
                throw new f(d.hnadsa, "inputStream close " + e.getMessage());
            }
        }
    }
}
