package com.opos.mobad.service.g;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.opos.cmn.func.a.a.d;
import com.opos.cmn.func.a.a.e;
import java.io.IOException;
import java.util.HashMap;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    public interface a<T> {
        T b(BufferedSource bufferedSource) throws IOException;
    }

    /* renamed from: com.opos.mobad.service.g.b$b, reason: collision with other inner class name */
    public static final class C0970b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final int f8710a;
        public final String b;
        public final T c;

        public C0970b(int i, T t) {
            this.f8710a = i;
            this.b = null;
            this.c = t;
        }

        public C0970b(int i, String str) {
            this.f8710a = i;
            this.b = str;
            this.c = null;
        }
    }

    public static final <T> C0970b a(Context context, String str, byte[] bArr, a<T> aVar) {
        e a2;
        String a3;
        T t = (T) null;
        if (context == null || TextUtils.isEmpty(str)) {
            return new C0970b(-1, (String) null);
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-protobuf");
            hashMap.put("Accept-Encoding", Constants.CP_GZIP);
            hashMap.put("Accept", "application/x-protobuf");
            hashMap.put("Route-Data", com.opos.cmn.biz.a.e.a(context));
            if (bArr != null && bArr.length >= 1024) {
                com.opos.cmn.an.f.a.b("data", "data.length >= 1024 ,need gzip compress.");
                bArr = com.opos.cmn.b.c.a.a(bArr);
                hashMap.put("Content-Encoding", Constants.CP_GZIP);
            }
            d.a a4 = new d.a().a("POST").b(str).a(hashMap);
            if (bArr != null) {
                a4.a(bArr);
            }
            a2 = com.opos.cmn.func.a.a.b.a().a(context, a4.a());
        } catch (Throwable th) {
            th = th;
        }
        if (a2 == null) {
            if (a2 != null) {
                a2.a();
            }
            return new C0970b(-1, "unknown error.");
        }
        try {
            com.opos.cmn.an.f.a.b("data", "fetchAd netResponse=", a2);
            int i = a2.f7407a;
            if (200 != i) {
                C0970b c0970b = new C0970b(i, a2.b);
                a2.a();
                return c0970b;
            }
            if (aVar != null) {
                com.opos.cmn.func.a.a.a aVar2 = a2.f;
                boolean equalsIgnoreCase = (aVar2 == null || (a3 = aVar2.a("Content-Encoding")) == null) ? false : Constants.CP_GZIP.equalsIgnoreCase(a3);
                Source source = Okio.source(a2.c);
                if (equalsIgnoreCase) {
                    source = new GzipSource(source);
                }
                BufferedSource buffer = Okio.buffer(source);
                t = aVar.b(buffer);
                source.close();
                buffer.close();
            }
            C0970b c0970b2 = new C0970b(a2.f7407a, t);
            a2.a();
            return c0970b2;
        } catch (Throwable th2) {
            t = (T) a2;
            th = th2;
            try {
                com.opos.cmn.an.f.a.a("data", "", th);
                return new C0970b(-1, "unknown error.");
            } finally {
                if (t != null) {
                    t.a();
                }
            }
        }
    }
}
