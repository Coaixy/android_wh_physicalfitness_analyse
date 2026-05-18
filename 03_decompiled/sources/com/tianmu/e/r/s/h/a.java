package com.tianmu.e.r.s.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.tianmu.e.q.a;
import com.tianmu.e.r.f;
import com.tianmu.e.r.k;
import com.tianmu.e.r.m;
import com.tianmu.e.w.l;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements m<ByteBuffer, c> {
    private static final C1126a f = new C1126a();
    private static final b g = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Context f11068a;
    private final List<com.tianmu.e.r.f> b;
    private final b c;
    private final C1126a d;
    private final com.tianmu.e.r.s.h.b e;

    @VisibleForTesting
    /* renamed from: com.tianmu.e.r.s.h.a$a, reason: collision with other inner class name */
    public static class C1126a {
        public com.tianmu.e.q.a a(a.InterfaceC1106a interfaceC1106a, com.tianmu.e.q.c cVar, ByteBuffer byteBuffer, int i) {
            return new com.tianmu.e.q.e(interfaceC1106a, cVar, byteBuffer, i);
        }
    }

    @VisibleForTesting
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Queue<com.tianmu.e.q.d> f11069a = l.a(0);

        public com.tianmu.e.q.d a(ByteBuffer byteBuffer) {
            com.tianmu.e.q.d a2;
            synchronized (this) {
                try {
                    com.tianmu.e.q.d poll = this.f11069a.poll();
                    if (poll == null) {
                        poll = new com.tianmu.e.q.d();
                    }
                    a2 = poll.a(byteBuffer);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return a2;
        }

        public void a(com.tianmu.e.q.d dVar) {
            synchronized (this) {
                dVar.a();
                this.f11069a.offer(dVar);
            }
        }
    }

    public a(Context context, List<com.tianmu.e.r.f> list, com.tianmu.e.r.q.a0.e eVar, com.tianmu.e.r.q.a0.b bVar) {
        this(context, list, eVar, bVar, g, f);
    }

    private static int a(com.tianmu.e.q.c cVar, int i, int i2) {
        int min = Math.min(cVar.a() / i2, cVar.d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Downsampling GIF, sampleSize: ");
            sb.append(max);
            sb.append(", target dimens: [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("], actual dimens: [");
            sb.append(cVar.d());
            sb.append("x");
            sb.append(cVar.a());
            sb.append("]");
        }
        return max;
    }

    @VisibleForTesting
    public a(Context context, List<com.tianmu.e.r.f> list, com.tianmu.e.r.q.a0.e eVar, com.tianmu.e.r.q.a0.b bVar, b bVar2, C1126a c1126a) {
        this.f11068a = context.getApplicationContext();
        this.b = list;
        this.d = c1126a;
        this.e = new com.tianmu.e.r.s.h.b(eVar, bVar);
        this.c = bVar2;
    }

    @Nullable
    private e a(ByteBuffer byteBuffer, int i, int i2, com.tianmu.e.q.d dVar, k kVar) {
        StringBuilder sb;
        long a2 = com.tianmu.e.w.g.a();
        try {
            com.tianmu.e.q.c b2 = dVar.b();
            e eVar = null;
            if (b2.b() > 0 && b2.c() == 0) {
                Bitmap.Config config = kVar.a(i.f11076a) == com.tianmu.e.r.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                com.tianmu.e.q.a a3 = this.d.a(this.e, b2, byteBuffer, a(b2, i, i2));
                a3.a(config);
                a3.g();
                Bitmap f2 = a3.f();
                if (f2 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Decoded GIF from stream in ");
                        sb2.append(com.tianmu.e.w.g.a(a2));
                    }
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                        sb.append("Decoded GIF from stream in ");
                        sb.append(com.tianmu.e.w.g.a(a2));
                    }
                    return eVar;
                }
                eVar = new e(new c(this.f11068a, a3, com.tianmu.e.r.s.c.a(), i, i2, f2));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Decoded GIF from stream in ");
                    sb3.append(com.tianmu.e.w.g.a(a2));
                }
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    sb = new StringBuilder();
                    sb.append("Decoded GIF from stream in ");
                    sb.append(com.tianmu.e.w.g.a(a2));
                }
                return eVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder();
                sb.append("Decoded GIF from stream in ");
                sb.append(com.tianmu.e.w.g.a(a2));
            }
            return eVar;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Decoded GIF from stream in ");
                sb4.append(com.tianmu.e.w.g.a(a2));
            }
            throw th;
        }
    }

    @Override // com.tianmu.e.r.m
    public e a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull k kVar) {
        com.tianmu.e.q.d a2 = this.c.a(byteBuffer);
        try {
            e a3 = a(byteBuffer, i, i2, a2, kVar);
            return a3;
        } finally {
            this.c.a(a2);
        }
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull k kVar) {
        return !((Boolean) kVar.a(i.b)).booleanValue() && com.tianmu.e.r.g.a(this.b, byteBuffer) == f.b.GIF;
    }
}
