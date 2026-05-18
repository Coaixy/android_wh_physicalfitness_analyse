package com.efs.sdk.net;

import com.efs.sdk.base.Constants;
import com.efs.sdk.net.a.a.e;
import com.efs.sdk.net.a.a.f;
import com.efs.sdk.net.a.a.g;
import com.efs.sdk.net.a.a.h;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class OkHttpInterceptor implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    private final f f4119a = g.c();

    public static class a extends ResponseBody {

        /* renamed from: a, reason: collision with root package name */
        private final ResponseBody f4120a;
        private final BufferedSource b;

        public a(ResponseBody responseBody, InputStream inputStream) {
            this.f4120a = responseBody;
            this.b = Okio.buffer(Okio.source(inputStream));
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentLength */
        public final long getContentLength() {
            return this.f4120a.getContentLength();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentType */
        public final MediaType get$contentType() {
            return this.f4120a.get$contentType();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: source */
        public final BufferedSource getSource() {
            return this.b;
        }
    }

    public static class b implements f.a {

        /* renamed from: a, reason: collision with root package name */
        private final String f4121a;
        private final Request b;
        private h c;

        public b(String str, Request request, h hVar) {
            this.f4121a = str;
            this.b = request;
            this.c = hVar;
        }

        @Override // com.efs.sdk.net.a.a.f.b
        public final String a() {
            return this.f4121a;
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final String b() {
            return this.b.url().getUrl();
        }

        @Override // com.efs.sdk.net.a.a.f.a
        public final String c() {
            return this.b.method();
        }

        @Override // com.efs.sdk.net.a.a.f.a
        @Nullable
        public final byte[] d() {
            RequestBody body = this.b.body();
            if (body == null) {
                return null;
            }
            h hVar = this.c;
            String header = this.b.header("Content-Encoding");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            com.efs.sdk.net.a.a.a aVar = new com.efs.sdk.net.a.a.a(Constants.CP_GZIP.equals(header) ? e.a(byteArrayOutputStream) : "deflate".equals(header) ? new InflaterOutputStream(byteArrayOutputStream) : byteArrayOutputStream);
            hVar.c = aVar;
            hVar.b = byteArrayOutputStream;
            BufferedSink buffer = Okio.buffer(Okio.sink(aVar));
            try {
                body.writeTo(buffer);
                buffer.close();
                h hVar2 = this.c;
                hVar2.b();
                return hVar2.b.toByteArray();
            } catch (Throwable th) {
                buffer.close();
                throw th;
            }
        }
    }

    public static class c implements f.c {

        /* renamed from: a, reason: collision with root package name */
        private final String f4122a;
        private final Request b;
        private final Response c;

        @Nullable
        private final Connection d;

        public c(String str, Request request, Response response, @Nullable Connection connection) {
            this.f4122a = str;
            this.b = request;
            this.c = response;
            this.d = connection;
        }

        @Override // com.efs.sdk.net.a.a.f.d
        public final String a() {
            return this.f4122a;
        }

        @Override // com.efs.sdk.net.a.a.f.d
        public final int b() {
            return this.c.code();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|1|(3:2|3|(1:5))|(6:10|11|(3:34|35|(1:37)(1:38))|(1:16)|17|(6:19|(1:21)(1:31)|22|(1:24)|25|(2:27|28)(1:30))(2:32|33))|57|45|46|47|48|49|11|(0)|(2:14|16)|17|(0)(0)|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|2|3|(1:5)|(6:10|11|(3:34|35|(1:37)(1:38))|(1:16)|17|(6:19|(1:21)(1:31)|22|(1:24)|25|(2:27|28)(1:30))(2:32|33))|57|45|46|47|48|49|11|(0)|(2:14|16)|17|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0036, code lost:
    
        com.efs.sdk.base.core.util.Log.d("NetTrace-Interceptor", "intercept request is " + r1.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0088, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0089, code lost:
    
        r8 = r3;
        r3 = r0;
        r0 = r5;
        r5 = r4;
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0093, code lost:
    
        r0.printStackTrace();
        r0 = r3;
        r3 = r4;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0090, code lost:
    
        r5 = r4;
        r4 = r3;
        r3 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:35:0x009f, B:14:0x00aa, B:16:0x00b0, B:17:0x00bd, B:19:0x00c3, B:21:0x00d3, B:22:0x00de, B:24:0x00e2, B:25:0x00e6, B:27:0x00f9, B:32:0x010b, B:33:0x0112), top: B:34:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c3 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:35:0x009f, B:14:0x00aa, B:16:0x00b0, B:17:0x00bd, B:19:0x00c3, B:21:0x00d3, B:22:0x00de, B:24:0x00e2, B:25:0x00e6, B:27:0x00f9, B:32:0x010b, B:33:0x0112), top: B:34:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010b A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:35:0x009f, B:14:0x00aa, B:16:0x00b0, B:17:0x00bd, B:19:0x00c3, B:21:0x00d3, B:22:0x00de, B:24:0x00e2, B:25:0x00e6, B:27:0x00f9, B:32:0x010b, B:33:0x0112), top: B:34:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.efs.sdk.net.OkHttpInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
