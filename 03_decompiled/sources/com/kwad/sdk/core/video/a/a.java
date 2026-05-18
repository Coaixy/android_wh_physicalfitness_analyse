package com.kwad.sdk.core.video.a;

import android.media.TimedText;
import com.kwad.sdk.core.video.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a implements c {
    private c.f aYi;
    private c.g aYj;
    private c.h aYk;
    private c.e ami;
    private c.i amj;
    private c.b amk;
    private c.InterfaceC0795c aml;
    private c.d amm;
    private c.a amn;

    public static void n(float f) {
        if (f == 0.0f) {
            com.kwad.sdk.core.video.a.a.a.fq("autoMute");
        } else {
            com.kwad.sdk.core.video.a.a.a.fq("autoVoice");
        }
    }

    public final void D(int i, int i2) {
        c.i iVar = this.amj;
        if (iVar != null) {
            iVar.m(i, i2);
        }
    }

    public final void Ov() {
        c.f fVar = this.aYi;
        if (fVar != null) {
            fVar.xs();
        }
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.f fVar) {
        this.aYi = fVar;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void b(c.e eVar) {
        this.ami = eVar;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void c(c.d dVar) {
        this.amm = dVar;
    }

    public final void notifyOnBufferingUpdate(int i) {
        c.a aVar = this.amn;
        if (aVar != null) {
            aVar.bh(i);
        }
    }

    public final void notifyOnCompletion() {
        c.b bVar = this.amk;
        if (bVar != null) {
            bVar.tJ();
        }
    }

    public final boolean notifyOnError(int i, int i2) {
        com.kwad.sdk.core.video.a.a.a.fq("videoPlayError");
        c.InterfaceC0795c interfaceC0795c = this.aml;
        return interfaceC0795c != null && interfaceC0795c.n(i, i2);
    }

    public final boolean notifyOnInfo(int i, int i2) {
        c.d dVar = this.amm;
        return dVar != null && dVar.o(i, i2);
    }

    public final void notifyOnPrepared() {
        c.e eVar = this.ami;
        if (eVar != null) {
            eVar.a(this);
        }
    }

    public final void notifyOnSeekComplete() {
        c.g gVar = this.aYj;
        if (gVar != null) {
            gVar.tK();
        }
    }

    public final void resetListeners() {
        this.aYi = null;
        this.ami = null;
        this.amn = null;
        this.amk = null;
        this.aYj = null;
        this.amj = null;
        this.aml = null;
        this.amm = null;
        this.aYk = null;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.b bVar) {
        this.amk = bVar;
    }

    public final void b(TimedText timedText) {
        c.h hVar = this.aYk;
        if (hVar != null) {
            hVar.a(timedText);
        }
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.a aVar) {
        this.amn = aVar;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.g gVar) {
        this.aYj = gVar;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.i iVar) {
        this.amj = iVar;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.InterfaceC0795c interfaceC0795c) {
        this.aml = interfaceC0795c;
    }

    @Override // com.kwad.sdk.core.video.a.c
    public final void a(c.h hVar) {
        this.aYk = hVar;
    }
}
