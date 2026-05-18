package com.kwad.sdk.crash;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.kwad.sdk.crash.c;
import com.kwad.sdk.crash.model.message.ExceptionMessage;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private com.kwad.sdk.crash.b.b bdi;
    private c bdj;
    private long bdk;

    public static class a {
        private static final e bdl = new e(0);
    }

    public /* synthetic */ e(byte b) {
        this();
    }

    public static e PT() {
        return a.bdl;
    }

    public final String[] PU() {
        return this.bdi.Qg();
    }

    public final String[] PV() {
        return this.bdi.PV();
    }

    public final String PW() {
        return this.bdj.bcG.bdM;
    }

    public final int PX() {
        return this.bdj.bcG.bdQ;
    }

    public final c PY() {
        return this.bdj;
    }

    public final h PZ() {
        return this.bdj.bcI;
    }

    public final long Qa() {
        return SystemClock.elapsedRealtime() - this.bdk;
    }

    public final void a(@NonNull c cVar) {
        this.bdj = cVar;
        this.bdk = SystemClock.elapsedRealtime();
        this.bdi.a(cVar.bcJ, cVar.bcK);
    }

    public final void b(int i, ExceptionMessage exceptionMessage) {
        f PQ = this.bdj.PQ();
        if (PQ != null) {
            PQ.a(i, exceptionMessage);
        }
    }

    public final String getAppId() {
        return this.bdj.bcH.mAppId;
    }

    public final Context getContext() {
        return this.bdj.context;
    }

    public final String getSdkVersion() {
        return this.bdj.bcG.mSdkVersion;
    }

    public final boolean isDebug() {
        return this.bdj.isDebugMode();
    }

    private e() {
        this.bdi = new com.kwad.sdk.crash.b.b();
        this.bdj = new c.a().PS();
    }
}
