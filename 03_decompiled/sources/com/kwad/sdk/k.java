package com.kwad.sdk;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.alibaba.idst.nui.FileUtil;
import com.kwad.framework.filedownloader.f.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.y;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k implements com.kwad.framework.filedownloader.a.b {
    private Request aFA;
    private Response aFB;
    private final OkHttpClient aFy;
    private final Request.Builder aFz;

    public static class a implements c.b {
        private OkHttpClient.Builder aFC;
        private volatile OkHttpClient aFy;

        public a() {
        }

        @Override // com.kwad.framework.filedownloader.f.c.b
        public final com.kwad.framework.filedownloader.a.b bV(String str) {
            if (this.aFy == null) {
                synchronized (a.class) {
                    try {
                        if (this.aFy == null) {
                            OkHttpClient.Builder builder = this.aFC;
                            this.aFy = builder != null ? builder.build() : new OkHttpClient();
                            this.aFC = null;
                        }
                    } finally {
                    }
                }
            }
            return new k(str, this.aFy, (byte) 0);
        }

        public a(boolean z) {
            if (z) {
                this.aFC = k.Gn();
            } else {
                this.aFC = k.Gm();
            }
        }
    }

    public /* synthetic */ k(String str, OkHttpClient okHttpClient, byte b) {
        this(str, okHttpClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OkHttpClient.Builder Gm() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builder.connectTimeout(10000L, timeUnit).addInterceptor(new com.kwad.sdk.j.a()).readTimeout(0L, timeUnit).connectionPool(new ConnectionPool(6, 60000L, timeUnit)).retryOnConnectionFailure(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static OkHttpClient.Builder Gn() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builder.connectTimeout(10000L, timeUnit).addInterceptor(new com.kwad.sdk.j.a()).protocols(Util.immutableList(new Protocol[]{Protocol.HTTP_1_1})).readTimeout(0L, timeUnit).connectionPool(new ConnectionPool(6, 60000L, timeUnit)).retryOnConnectionFailure(true);
    }

    private String cQ(String str) {
        String bU = bU("Content-Type");
        String extension = y.getExtension(str);
        boolean isEmpty = TextUtils.isEmpty(bU);
        String str2 = com.huawei.hms.ads.dynamicloader.b.b;
        if (isEmpty || !TextUtils.isEmpty(extension)) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return System.currentTimeMillis() + com.huawei.hms.ads.dynamicloader.b.b;
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(bU);
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        if (!TextUtils.isEmpty(extensionFromMimeType)) {
            str2 = FileUtil.FILE_EXTENSION_SEPARATOR + extensionFromMimeType;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final Map<String, List<String>> BN() {
        if (this.aFA == null) {
            this.aFA = this.aFz.build();
        }
        return this.aFA.headers().toMultimap();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final Map<String, List<String>> BO() {
        Response response = this.aFB;
        if (response == null) {
            return null;
        }
        return response.headers().toMultimap();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final void BP() {
        this.aFA = null;
        Response response = this.aFB;
        if (response != null && response.body() != null) {
            com.kwad.sdk.crash.utils.b.closeQuietly(this.aFB.body());
        }
        this.aFB = null;
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final void addHeader(String str, String str2) {
        this.aFz.addHeader(str, str2);
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final String bU(String str) {
        String str2;
        if (!"Content-Disposition".equals(str)) {
            Response response = this.aFB;
            if (response == null) {
                return null;
            }
            return response.header(str);
        }
        try {
        } catch (Exception unused) {
            str2 = "";
        }
        if (!TextUtils.isEmpty(com.kwad.framework.filedownloader.f.f.cl(this.aFB.header(str)))) {
            return this.aFB.header(str);
        }
        str2 = this.aFB.request().url().pathSegments().get(r3.size() - 1);
        return "attachment; filename=\"" + cQ(str2) + "\"";
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final void execute() {
        if (this.aFA == null) {
            this.aFA = this.aFz.build();
        }
        this.aFB = this.aFy.newCall(this.aFA).execute();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final InputStream getInputStream() {
        Response response = this.aFB;
        if (response == null) {
            throw new IllegalStateException("Please invoke #execute first!");
        }
        return ((com.kwad.sdk.service.a.j) ServiceProvider.get(com.kwad.sdk.service.a.j.class)).wrapInputStream(response.body().byteStream());
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final int getResponseCode() {
        Response response = this.aFB;
        if (response != null) {
            return response.code();
        }
        throw new IllegalStateException("Please invoke #execute first!");
    }

    private k(Request.Builder builder, OkHttpClient okHttpClient) {
        this.aFz = builder;
        this.aFy = okHttpClient;
    }

    private k(String str, OkHttpClient okHttpClient) {
        this(new Request.Builder().url(str), okHttpClient);
    }
}
