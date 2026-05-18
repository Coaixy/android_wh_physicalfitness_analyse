package com.opos.mobad.m;

import android.view.View;
import com.google.android.exoplayer2.ExoPlayer;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.tencent.connect.common.Constants;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private a f8467a;
    private com.opos.mobad.b b;
    private String c;
    private AdItemData d;
    private MaterialData e;
    private long h;
    private int k;
    private long f = -1;
    private boolean g = false;
    private boolean i = false;
    private boolean j = false;

    public interface a {
        void b();

        void b(long j);

        void b(String str);

        void g_();
    }

    public d(com.opos.mobad.b bVar, String str, a aVar) {
        this.f8467a = aVar;
        this.b = bVar;
        this.c = str;
    }

    private float b(long j, long j2) {
        float f = 0 != j ? j2 / (j * 1.0f) : 0.0f;
        com.opos.cmn.an.f.a.b("VideoPlayPresenter", "getVideoPercent=" + f);
        return f;
    }

    private long c(long j) {
        return j > 0 ? j : this.h;
    }

    private void b() {
        com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.m.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f8467a != null) {
                    d.this.f8467a.b();
                }
            }
        });
    }

    public void a() {
        this.g = true;
    }

    private void b(long j) {
        try {
            if (this.g) {
                return;
            }
            b.b(this.b, this.c, this.d, this.e, true, j);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("VideoPlayPresenter", "", (Throwable) e);
        }
    }

    public void a(final int i, String str, Map<String, String> map) {
        com.opos.cmn.an.f.a.b("VideoPlayPresenter", "onPlayError code=", Integer.valueOf(i), ", msg=", str);
        try {
            if (this.g) {
                return;
            }
            com.opos.mobad.cmn.func.b.e.a(this.b, this.c, this.d, this.e, true, String.valueOf(this.k), com.opos.mobad.cmn.func.b.e.a(i, str, map));
            final String a2 = com.opos.mobad.ad.a.a(i);
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.m.d.3
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.g || d.this.f8467a == null) {
                        return;
                    }
                    a aVar = d.this.f8467a;
                    StringBuilder sb = new StringBuilder();
                    sb.append("code=");
                    sb.append(i);
                    sb.append(",msg=");
                    String str2 = a2;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    aVar.b(sb.toString());
                }
            });
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("VideoPlayPresenter", "onPlayError", e);
        }
    }

    public void a(long j) {
        try {
            if (this.g) {
                return;
            }
            if (this.i) {
                com.opos.cmn.an.f.a.b("VideoPlayPresenter", "video has complete");
                return;
            }
            b.a(this.b, this.c, this.d, this.e, true, c(j));
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.m.d.2
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f8467a != null) {
                        d.this.f8467a.g_();
                    }
                }
            });
            this.i = true;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("VideoPlayPresenter", "", (Throwable) e);
        }
    }

    public void a(long j, long j2) {
        MaterialData materialData;
        com.opos.mobad.b bVar;
        String str;
        AdItemData adItemData;
        MaterialData materialData2;
        String str2;
        try {
            if (this.g) {
                return;
            }
            if (this.i) {
                com.opos.cmn.an.f.a.b("VideoPlayPresenter", "onProcess but has completed");
                return;
            }
            if (j2 <= 0) {
                j2 = this.h;
            } else if (!this.j && (materialData = this.e) != null && materialData.D() != null && this.e.D().size() > 0 && Math.abs(this.e.s() - j2) >= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                this.j = true;
                this.b.i().a(this.e.X(), this.e.D().get(0).a(), this.e.s(), j2);
            }
            long j3 = j2;
            if (this.f == -1) {
                b();
            }
            if (a(j3, j, 0.25f)) {
                bVar = this.b;
                str = this.c;
                adItemData = this.d;
                materialData2 = this.e;
                str2 = Constants.VIA_REPORT_TYPE_CHAT_AUDIO;
            } else if (a(j3, j, 0.5f)) {
                bVar = this.b;
                str = this.c;
                adItemData = this.d;
                materialData2 = this.e;
                str2 = "50";
            } else if (!a(j3, j, 0.75f)) {
                if (this.f == -1) {
                    b(j3);
                }
                this.f = j;
            } else {
                bVar = this.b;
                str = this.c;
                adItemData = this.d;
                materialData2 = this.e;
                str2 = "75";
            }
            b.a(bVar, str, adItemData, materialData2, true, str2, (int) j, j3);
            this.f = j;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("VideoPlayPresenter", "", (Throwable) e);
        }
    }

    public void a(View view, int[] iArr, final long j) {
        try {
            if (this.g) {
                return;
            }
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.m.d.4
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.g || d.this.f8467a == null) {
                        return;
                    }
                    d.this.f8467a.b(j);
                }
            });
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("VideoPlayPresenter", "", (Throwable) e);
        }
    }

    public void a(AdItemData adItemData, MaterialData materialData, long j, int i) {
        this.d = adItemData;
        this.e = materialData;
        this.f = -1L;
        this.i = false;
        if (j <= 0) {
            this.h = materialData.s();
        } else {
            this.h = j;
        }
        this.j = false;
        this.k = i;
    }

    private boolean a(long j, long j2, float f) {
        boolean z = false;
        if (0 != j) {
            try {
                if (b(j, this.f) < f) {
                    if (b(j, j2) >= f) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("VideoPlayPresenter", "", (Throwable) e);
            }
        }
        com.opos.cmn.an.f.a.b("VideoPlayPresenter", "meetVideoPercent percent=" + f + ",result=" + z);
        return z;
    }
}
