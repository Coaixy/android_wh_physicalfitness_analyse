package com.kwad.components.core.video.a;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.video.j;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.core.video.a.a {
    private String Cd;
    private long anA;
    private long anB;
    private int anC;
    private boolean anD;
    private long anr;
    private long ans;
    private long ant;
    private String anu;
    private boolean anv;
    private boolean anw;
    private boolean anx;
    private long any;
    private long anz;
    private int mMediaPlayerType;
    private j xO;

    @KsJson
    public static class a extends com.kwad.sdk.commercial.c.a {
        public String anI;
        public int anJ;
        public long authorId;
        public int code;
        public long creativeId;
        public long llsid;
        public String msg;
        public String videoUrl;
    }

    @KsJson
    public static class b extends com.kwad.sdk.commercial.c.a implements Cloneable {
        public int adStyle;
        public String anI;
        public int anJ;
        public long anK;
        public long anL;
        public long anM;
        public int anp;
        public long authorId;
        public long creativeId;
        public long llsid;
        public long videoDuration;
        public String videoUrl;

        /* renamed from: xX, reason: merged with bridge method [inline-methods] */
        public final b clone() {
            try {
                return (b) super.clone();
            } catch (CloneNotSupportedException unused) {
                return new b();
            }
        }
    }

    private d(@NonNull AdTemplate adTemplate, int i, boolean z) {
        this.anv = false;
        this.anw = false;
        this.anx = false;
        this.mMediaPlayerType = 0;
        this.anD = false;
        try {
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
            this.Cd = com.kwad.sdk.core.response.b.a.M(eM);
            this.anr = com.kwad.sdk.core.response.b.e.eJ(adTemplate);
            this.ans = com.kwad.sdk.core.response.b.e.eW(adTemplate);
            this.ant = com.kwad.sdk.core.response.b.a.cu(eM);
            this.anu = com.kwad.sdk.core.response.b.a.cq(eM);
            this.anC = com.kwad.sdk.core.response.b.e.eG(adTemplate);
            this.mMediaPlayerType = i;
            this.anD = z;
            this.xO = new j();
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    private void b(boolean z, int i, int i2) {
        if (this.anx) {
            this.xO.xQ();
            this.anB = SystemClock.elapsedRealtime();
            a(z, i, i2);
            reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a r(int i, int i2) {
        a aVar = new a();
        aVar.code = i;
        aVar.msg = String.valueOf(i2);
        aVar.videoUrl = this.Cd;
        aVar.llsid = this.anr;
        aVar.creativeId = this.ans;
        aVar.authorId = this.ant;
        aVar.anI = this.anu;
        aVar.anJ = this.mMediaPlayerType;
        return aVar;
    }

    private void reset() {
        this.xO.reset();
        this.any = 0L;
        this.anz = 0L;
        this.anB = 0L;
        this.anA = 0L;
        this.anv = false;
        this.anw = false;
        this.anx = false;
    }

    private b xW() {
        b bVar = new b();
        long j = this.anz;
        long j2 = this.any;
        bVar.anK = j - j2;
        bVar.anL = this.anA - j2;
        bVar.anM = this.xO.xS().xV();
        bVar.videoDuration = this.anB - this.any;
        bVar.anp = this.xO.xS().xU();
        bVar.videoUrl = this.Cd;
        bVar.llsid = this.anr;
        bVar.creativeId = this.ans;
        bVar.authorId = this.ant;
        bVar.anI = this.anu;
        bVar.adStyle = this.anC;
        bVar.anJ = this.mMediaPlayerType;
        return bVar;
    }

    @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
    public final void onMediaPlayError(int i, int i2) {
        super.onMediaPlayError(i, i2);
        this.xO.xQ();
        b(false, i, i2);
    }

    @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
    public final void onMediaPlayPaused() {
        super.onMediaPlayPaused();
        this.xO.xQ();
    }

    @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
    public final void onMediaPlayStart() {
        super.onMediaPlayStart();
        if (this.anw) {
            return;
        }
        this.anz = SystemClock.elapsedRealtime();
        this.anw = true;
    }

    @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
    public final void onMediaPlaying() {
        super.onMediaPlaying();
        qL();
        this.xO.xQ();
    }

    @Override // com.kwad.components.core.video.a.c
    public final void onRelease() {
        b(true, 0, 0);
    }

    @Override // com.kwad.components.core.video.a.c
    public final void onReset() {
        b(false, 0, 0);
    }

    @Override // com.kwad.components.core.video.a.c
    public final void onStart() {
        if (this.anv) {
            return;
        }
        this.any = SystemClock.elapsedRealtime();
        this.anv = true;
    }

    @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.l
    public final void onVideoPlayBufferingPaused() {
        super.onVideoPlayBufferingPaused();
        this.xO.xP();
    }

    @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.l
    public final void onVideoPlayBufferingPlaying() {
        super.onVideoPlayBufferingPlaying();
        this.xO.xP();
    }

    @Override // com.kwad.components.core.video.a.a
    public final void qL() {
        if (this.anx) {
            return;
        }
        this.anA = SystemClock.elapsedRealtime();
        this.anx = true;
    }

    private void a(final boolean z, final int i, final int i2) {
        final b clone = xW().clone();
        i.execute(new bi() { // from class: com.kwad.components.core.video.a.d.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (z) {
                    com.kwad.sdk.commercial.c.t(clone);
                } else {
                    com.kwad.sdk.commercial.c.u(d.this.r(i, i2));
                }
            }
        });
    }

    public static com.kwad.components.core.video.a.a a(@NonNull AdTemplate adTemplate, int i, boolean z) {
        return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOY) ? new d(adTemplate, i, false) : new com.kwad.components.core.video.a.b();
    }

    public static com.kwad.components.core.video.a.a a(AdTemplate adTemplate, AdTemplate adTemplate2, String str, int i, boolean z) {
        if (!com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOY)) {
            return new com.kwad.components.core.video.a.b();
        }
        if (adTemplate != null) {
            return new d(adTemplate, i, z);
        }
        if (adTemplate2 == null) {
            return new d(str, i);
        }
        return new d(adTemplate2, i, z);
    }

    private d(String str, int i) {
        this.anv = false;
        this.anw = false;
        this.anx = false;
        this.anD = false;
        this.Cd = str;
        this.mMediaPlayerType = i;
        this.xO = new j();
    }
}
