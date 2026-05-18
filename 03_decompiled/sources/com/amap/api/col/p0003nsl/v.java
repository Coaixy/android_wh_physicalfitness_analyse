package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.col.p0003nsl.ov;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class v implements ov.a {

    /* renamed from: a, reason: collision with root package name */
    a f3145a;
    private final Context b;
    private RandomAccessFile c;
    private pc d;
    private String e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        protected String f3146a;
        protected String b;
        protected String c;
        protected String d;
        protected String e;
        protected c f;

        public a(String str, String str2, String str3, String str4) {
            this.f3146a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4 + ".tmp";
            this.e = str4;
        }

        public final String a() {
            return this.f3146a;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.d;
        }

        public final String d() {
            return this.e;
        }

        public final c e() {
            return this.f;
        }

        public final void a(c cVar) {
            this.f = cVar;
        }
    }

    public static class b extends dc {

        /* renamed from: a, reason: collision with root package name */
        private final a f3147a;

        public b(a aVar) {
            this.f3147a = aVar;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getIPV6URL() {
            return getURL();
        }

        @Override // com.amap.api.col.p0003nsl.dc, com.amap.api.col.p0003nsl.pa
        public final Map<String, String> getParams() {
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final Map<String, String> getRequestHead() {
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getURL() {
            a aVar = this.f3147a;
            if (aVar != null) {
                return aVar.a();
            }
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final boolean isSupportIPV6() {
            return false;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        protected String f3148a;
        protected String b;

        public c(String str, String str2) {
            this.f3148a = str;
            this.b = str2;
        }

        public final String a() {
            return this.f3148a;
        }

        public final String b() {
            return this.b;
        }

        public final boolean c() {
            return (TextUtils.isEmpty(this.f3148a) || TextUtils.isEmpty(this.b)) ? false : true;
        }
    }

    public static class d extends a {
        public d(String str, String str2, String str3, String str4) {
            super(str, str2, str3, str4);
        }

        public final void a(String str, String str2) {
            a(new c(str, str2));
        }
    }

    public v(Context context, a aVar) {
        this.b = context.getApplicationContext();
        this.f3145a = aVar;
        this.d = new pc(new b(aVar));
        this.e = aVar.c();
    }

    private boolean b() {
        c e = this.f3145a.e();
        return (e != null && e.c() && Cdo.a(this.b, e.a(), e.b(), "").equalsIgnoreCase(this.f3145a.b())) ? false : true;
    }

    public final void a() {
        pc pcVar;
        if (ac.f2456a == null || mo.a(ac.f2456a, dy.a()).f2985a == mo.c.SuccessCode) {
            try {
                if (!b() || (pcVar = this.d) == null) {
                    return;
                }
                pcVar.a(this);
            } catch (Throwable th) {
                nv.c(th, "AuthTaskDownload", "startDownload()");
            }
        }
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onDownload(byte[] bArr, long j) {
        try {
            if (this.c == null) {
                File file = new File(this.e);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.c = new RandomAccessFile(file, "rw");
            }
            this.c.seek(j);
            this.c.write(bArr);
        } catch (Throwable th) {
            nv.c(th, "AuthTaskDownload", "onDownload()");
        }
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onException(Throwable th) {
        try {
            RandomAccessFile randomAccessFile = this.c;
            if (randomAccessFile == null) {
                return;
            }
            randomAccessFile.close();
        } catch (Throwable th2) {
            nv.c(th2, "AuthTaskDownload", "onException()");
        }
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onFinish() {
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = this.c;
        } catch (Throwable th) {
            nv.c(th, "AuthTaskDownload", "onFinish()");
        }
        if (randomAccessFile == null) {
            return;
        }
        try {
            randomAccessFile.close();
        } catch (Throwable th2) {
            nv.c(th2, "AuthTaskDownload", "onFinish3");
        }
        String b2 = this.f3145a.b();
        String a2 = mn.a(this.e);
        if (a2 == null || !b2.equalsIgnoreCase(a2)) {
            try {
                new File(this.e).delete();
                return;
            } catch (Throwable th3) {
                nv.c(th3, "AuthTaskDownload", "onFinish");
                return;
            }
        }
        String d2 = this.f3145a.d();
        try {
            bq bqVar = new bq();
            File file = new File(this.e);
            bqVar.a(file, new File(d2), -1L, bw.a(file), null);
            c e = this.f3145a.e();
            if (e != null && e.c()) {
                Cdo.a(this.b, e.a(), e.b(), (Object) a2);
            }
            new File(this.e).delete();
            return;
        } catch (Throwable th4) {
            nv.c(th4, "AuthTaskDownload", "onFinish1");
            return;
        }
        nv.c(th, "AuthTaskDownload", "onFinish()");
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onStop() {
    }
}
