package com.opos.exoplayer.core.video;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.opos.exoplayer.core.Format;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface f {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f7888a;

        @Nullable
        private final f b;

        /* renamed from: com.opos.exoplayer.core.video.f$a$a, reason: collision with other inner class name */
        public class RunnableC0905a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.b.d f7889a;

            public RunnableC0905a(com.opos.exoplayer.core.b.d dVar) {
                this.f7889a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7889a);
            }
        }

        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f7890a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;

            public b(String str, long j, long j2) {
                this.f7890a = str;
                this.b = j;
                this.c = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7890a, this.b, this.c);
            }
        }

        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Format f7891a;

            public c(Format format) {
                this.f7891a = format;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7891a);
            }
        }

        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7892a;
            final /* synthetic */ long b;

            public d(int i, long j) {
                this.f7892a = i;
                this.b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7892a, this.b);
            }
        }

        public class e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7893a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ float d;

            public e(int i, int i2, int i3, float f) {
                this.f7893a = i;
                this.b = i2;
                this.c = i3;
                this.d = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7893a, this.b, this.c, this.d);
            }
        }

        /* renamed from: com.opos.exoplayer.core.video.f$a$f, reason: collision with other inner class name */
        public class RunnableC0906f implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Surface f7894a;

            public RunnableC0906f(Surface surface) {
                this.f7894a = surface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7894a);
            }
        }

        public class g implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.b.d f7895a;

            public g(com.opos.exoplayer.core.b.d dVar) {
                this.f7895a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7895a.a();
                a.this.b.b(this.f7895a);
            }
        }

        public a(@Nullable Handler handler, @Nullable f fVar) {
            this.f7888a = fVar != null ? (Handler) com.opos.exoplayer.core.i.a.a(handler) : null;
            this.b = fVar;
        }

        public void b(com.opos.exoplayer.core.b.d dVar) {
            if (this.b != null) {
                this.f7888a.post(new g(dVar));
            }
        }

        public void a(int i, int i2, int i3, float f) {
            if (this.b != null) {
                this.f7888a.post(new e(i, i2, i3, f));
            }
        }

        public void a(int i, long j) {
            if (this.b != null) {
                this.f7888a.post(new d(i, j));
            }
        }

        public void a(Surface surface) {
            if (this.b != null) {
                this.f7888a.post(new RunnableC0906f(surface));
            }
        }

        public void a(Format format) {
            if (this.b != null) {
                this.f7888a.post(new c(format));
            }
        }

        public void a(com.opos.exoplayer.core.b.d dVar) {
            if (this.b != null) {
                this.f7888a.post(new RunnableC0905a(dVar));
            }
        }

        public void a(String str, long j, long j2) {
            if (this.b != null) {
                this.f7888a.post(new b(str, j, j2));
            }
        }
    }

    void a(int i, int i2, int i3, float f);

    void a(int i, long j);

    void a(Surface surface);

    void a(Format format);

    void a(com.opos.exoplayer.core.b.d dVar);

    void a(String str, long j, long j2);

    void b(com.opos.exoplayer.core.b.d dVar);
}
