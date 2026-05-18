package com.opos.cmn.biz.requeststatistic;

import android.content.Context;
import com.efs.sdk.base.Constants;
import com.google.common.net.HttpHeaders;
import com.opos.cmn.biz.a.e;
import com.opos.cmn.func.a.a.d;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: com.opos.cmn.biz.requeststatistic.a$a, reason: collision with other inner class name */
    public static class RunnableC0851a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7337a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        public RunnableC0851a(Context context, String str, b bVar) {
            this.f7337a = context;
            this.b = str;
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.f7337a, this.b, this.c);
        }
    }

    public interface b {
        void onFail();

        void onSuccess();
    }

    private static Map<String, String> a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-type", "application/json");
        hashMap.put(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
        hashMap.put("Connection", HttpHeaders.KEEP_ALIVE);
        hashMap.put("Route-Data", e.a(context));
        return hashMap;
    }

    public static final void b(Context context, String str, b bVar) {
        com.opos.cmn.an.j.b.a().execute(new RunnableC0851a(context, str, bVar));
    }

    public static final void a(Context context, String str, b bVar) {
        com.opos.cmn.func.a.a.e eVar = null;
        try {
            try {
                Map<String, String> a2 = a(context);
                a2.put("Content-Encoding", Constants.CP_GZIP);
                byte[] a3 = a(str);
                eVar = com.opos.cmn.func.a.a.b.a().a(context, new d.a().a(a2).a(a3).a("POST").b(com.opos.cmn.biz.requeststatistic.b.a(context)).a());
                if (eVar == null || 200 != eVar.f7407a) {
                    if (bVar != null) {
                        bVar.onFail();
                    }
                } else if (bVar != null) {
                    bVar.onSuccess();
                }
                if (eVar == null) {
                    return;
                }
            } catch (Exception unused) {
                if (bVar != null) {
                    bVar.onFail();
                }
                if (0 == 0) {
                    return;
                }
            }
            eVar.a();
        } catch (Throwable th) {
            if (0 != 0) {
                eVar.a();
            }
            throw th;
        }
    }

    public static final byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }
}
