package com.opos.exoplayer.core.h;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.opos.exoplayer.core.h.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k implements d, t<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f7815a;
    private final d.a b;
    private final com.opos.exoplayer.core.i.t c;
    private final com.opos.exoplayer.core.i.e d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7816a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        public a(int i, long j, long j2) {
            this.f7816a = i;
            this.b = j;
            this.c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.b.a(this.f7816a, this.b, this.c);
        }
    }

    public k() {
        this(null, null);
    }

    @Override // com.opos.exoplayer.core.h.d
    public synchronized long a() {
        return this.j;
    }

    public k(Handler handler, d.a aVar) {
        this(handler, aVar, 2000);
    }

    public k(Handler handler, d.a aVar, int i) {
        this(handler, aVar, i, com.opos.exoplayer.core.i.e.f7830a);
    }

    private void a(int i, long j, long j2) {
        Handler handler = this.f7815a;
        if (handler == null || this.b == null) {
            return;
        }
        handler.post(new a(i, j, j2));
    }

    public k(Handler handler, d.a aVar, int i, com.opos.exoplayer.core.i.e eVar) {
        this.f7815a = handler;
        this.b = aVar;
        this.c = new com.opos.exoplayer.core.i.t(i);
        this.d = eVar;
        this.j = -1L;
    }

    @Override // com.opos.exoplayer.core.h.t
    public synchronized void a(Object obj) {
        try {
            com.opos.exoplayer.core.i.a.b(this.e > 0);
            long a2 = this.d.a();
            int i = (int) (a2 - this.f);
            this.h += i;
            long j = this.i;
            long j2 = this.g;
            this.i = j + j2;
            if (i > 0) {
                this.c.a((int) Math.sqrt(j2), (RtspMediaSource.DEFAULT_TIMEOUT_MS * j2) / r7);
                if (this.h < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    if (this.i >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    }
                }
                float a3 = this.c.a(0.5f);
                this.j = Float.isNaN(a3) ? -1L : (long) a3;
            }
            a(i, this.g, this.j);
            int i2 = this.e - 1;
            this.e = i2;
            if (i2 > 0) {
                this.f = a2;
            }
            this.g = 0L;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.opos.exoplayer.core.h.t
    public synchronized void a(Object obj, int i) {
        this.g += i;
    }

    @Override // com.opos.exoplayer.core.h.t
    public synchronized void a(Object obj, i iVar) {
        try {
            if (this.e == 0) {
                this.f = this.d.a();
            }
            this.e++;
        } catch (Throwable th) {
            throw th;
        }
    }
}
