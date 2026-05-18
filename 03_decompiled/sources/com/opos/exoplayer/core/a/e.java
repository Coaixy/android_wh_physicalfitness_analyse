package com.opos.exoplayer.core.a;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.opos.exoplayer.core.Format;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface e {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f7570a;

        @Nullable
        private final e b;

        /* renamed from: com.opos.exoplayer.core.a.e$a$a, reason: collision with other inner class name */
        public class RunnableC0876a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.b.d f7571a;

            public RunnableC0876a(com.opos.exoplayer.core.b.d dVar) {
                this.f7571a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.c(this.f7571a);
            }
        }

        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f7572a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;

            public b(String str, long j, long j2) {
                this.f7572a = str;
                this.b = j;
                this.c = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.b(this.f7572a, this.b, this.c);
            }
        }

        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Format f7573a;

            public c(Format format) {
                this.f7573a = format;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.b(this.f7573a);
            }
        }

        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7574a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;

            public d(int i, long j, long j2) {
                this.f7574a = i;
                this.b = j;
                this.c = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7574a, this.b, this.c);
            }
        }

        /* renamed from: com.opos.exoplayer.core.a.e$a$e, reason: collision with other inner class name */
        public class RunnableC0877e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.b.d f7575a;

            public RunnableC0877e(com.opos.exoplayer.core.b.d dVar) {
                this.f7575a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7575a.a();
                a.this.b.d(this.f7575a);
            }
        }

        public class f implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7576a;

            public f(int i) {
                this.f7576a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7576a);
            }
        }

        public a(@Nullable Handler handler, @Nullable e eVar) {
            this.f7570a = eVar != null ? (Handler) com.opos.exoplayer.core.i.a.a(handler) : null;
            this.b = eVar;
        }

        public void b(com.opos.exoplayer.core.b.d dVar) {
            if (this.b != null) {
                this.f7570a.post(new RunnableC0877e(dVar));
            }
        }

        public void a(int i) {
            if (this.b != null) {
                this.f7570a.post(new f(i));
            }
        }

        public void a(int i, long j, long j2) {
            if (this.b != null) {
                this.f7570a.post(new d(i, j, j2));
            }
        }

        public void a(Format format) {
            if (this.b != null) {
                this.f7570a.post(new c(format));
            }
        }

        public void a(com.opos.exoplayer.core.b.d dVar) {
            if (this.b != null) {
                this.f7570a.post(new RunnableC0876a(dVar));
            }
        }

        public void a(String str, long j, long j2) {
            if (this.b != null) {
                this.f7570a.post(new b(str, j, j2));
            }
        }
    }

    void a(int i);

    void a(int i, long j, long j2);

    void b(Format format);

    void b(String str, long j, long j2);

    void c(com.opos.exoplayer.core.b.d dVar);

    void d(com.opos.exoplayer.core.b.d dVar);
}
