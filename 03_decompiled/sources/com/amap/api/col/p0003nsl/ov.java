package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.pa;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ov {

    /* renamed from: a, reason: collision with root package name */
    private ox f3064a;
    private pa b;
    private long c;
    private long d;

    public interface a {
        void onDownload(byte[] bArr, long j);

        void onException(Throwable th);

        void onFinish();

        void onStop();
    }

    public ov(pa paVar) {
        this(paVar, (byte) 0);
    }

    public final void a(a aVar) {
        try {
            ox oxVar = new ox();
            this.f3064a = oxVar;
            oxVar.b(this.d);
            this.f3064a.a(this.c);
            ot.a();
            if (ot.b(this.b)) {
                this.b.setDegradeType(pa.b.NEVER_GRADE);
                this.f3064a.a(this.b, aVar);
            } else {
                this.b.setDegradeType(pa.b.DEGRADE_ONLY);
                this.f3064a.a(this.b, aVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ov(pa paVar, byte b) {
        this(paVar, 0L, -1L, false);
    }

    public ov(pa paVar, long j, long j2, boolean z) {
        this.b = paVar;
        this.c = j;
        this.d = j2;
        paVar.setHttpProtocol(z ? pa.c.HTTPS : pa.c.HTTP);
        this.b.setDegradeAbility(pa.a.SINGLE);
    }

    public final void a() {
        ox oxVar = this.f3064a;
        if (oxVar != null) {
            oxVar.a();
        }
    }
}
