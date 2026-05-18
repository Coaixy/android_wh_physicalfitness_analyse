package com.opos.exoplayer.core.h;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.h.g;
import com.opos.exoplayer.core.i.y;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface q extends com.opos.exoplayer.core.h.g {

    /* renamed from: a, reason: collision with root package name */
    public static final com.opos.exoplayer.core.i.r<String> f7821a = new g();

    public static abstract class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private final f f7822a = new f();

        @Override // com.opos.exoplayer.core.h.g.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final q a() {
            return b(this.f7822a);
        }

        public abstract q b(f fVar);
    }

    public interface b extends g.a {
    }

    public static class c extends com.opos.exoplayer.core.i.c {

        /* renamed from: a, reason: collision with root package name */
        public final int f7823a;
        public final i b;

        public c(IOException iOException, i iVar, int i) {
            super(iOException);
            this.b = iVar;
            this.f7823a = i;
        }

        @Override // com.opos.exoplayer.core.i.c
        public String a() {
            return "HttpDataSourceException";
        }

        public c(String str, i iVar, int i) {
            super(str);
            this.b = iVar;
            this.f7823a = i;
        }

        public c(String str, IOException iOException, i iVar, int i) {
            super(str, iOException);
            this.b = iVar;
            this.f7823a = i;
        }
    }

    public static final class d extends c {
        public final String c;

        public d(String str, i iVar) {
            super("Invalid content type: " + str, iVar, 1);
            this.c = str;
        }

        @Override // com.opos.exoplayer.core.h.q.c, com.opos.exoplayer.core.i.c
        public String a() {
            return "InvalidContentTypeException";
        }
    }

    public static final class e extends c {
        public final int c;
        public final Map<String, List<String>> d;

        public e(int i, Map<String, List<String>> map, i iVar) {
            super("Response code: " + i, iVar, 1);
            this.c = i;
            this.d = map;
        }

        @Override // com.opos.exoplayer.core.h.q.c, com.opos.exoplayer.core.i.c
        public String a() {
            return "InvalidResponseCodeException";
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        private final Map<String, String> f7824a = new HashMap();
        private Map<String, String> b;

        public synchronized Map<String, String> a() {
            try {
                if (this.b == null) {
                    this.b = Collections.unmodifiableMap(new HashMap(this.f7824a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.b;
        }
    }

    public static class g implements com.opos.exoplayer.core.i.r<String> {
        @Override // com.opos.exoplayer.core.i.r
        public boolean a(String str) {
            String d = y.d(str);
            return (TextUtils.isEmpty(d) || (d.contains("text") && !d.contains(MimeTypes.TEXT_VTT)) || d.contains(com.baidu.mobads.sdk.internal.a.f) || d.contains("xml")) ? false : true;
        }
    }
}
