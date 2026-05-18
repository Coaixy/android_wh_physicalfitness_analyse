package com.zx.a.I8b7;

import com.google.android.exoplayer2.audio.AacUtil;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class z2 {

    /* renamed from: a, reason: collision with root package name */
    public final e0 f12741a;
    public final List<u0> b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final boolean e;
    public final int f;
    public final int g;

    public static final class a {
        public SSLSocketFactory c;
        public final List<u0> b = new ArrayList();

        /* renamed from: a, reason: collision with root package name */
        public e0 f12742a = new e0();
        public boolean e = true;
        public int f = AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND;
        public int g = AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND;
        public HostnameVerifier d = y2.f12737a;
    }

    public z2(a aVar) {
        this.f12741a = aVar.f12742a;
        List<u0> a2 = m2.a(aVar.b);
        this.b = a2;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        if (a2.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + a2);
        }
    }
}
