package com.opos.exoplayer.core.e;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.opos.exoplayer.core.Format;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface f {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f7722a;

        @Nullable
        private final f b;
        private final long c;

        /* renamed from: com.opos.exoplayer.core.e.f$a$a, reason: collision with other inner class name */
        public class RunnableC0893a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.h.i f7723a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ Format d;
            final /* synthetic */ int e;
            final /* synthetic */ Object f;
            final /* synthetic */ long g;
            final /* synthetic */ long h;
            final /* synthetic */ long i;

            public RunnableC0893a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3) {
                this.f7723a = iVar;
                this.b = i;
                this.c = i2;
                this.d = format;
                this.e = i3;
                this.f = obj;
                this.g = j;
                this.h = j2;
                this.i = j3;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7723a, this.b, this.c, this.d, this.e, this.f, a.this.a(this.g), a.this.a(this.h), this.i);
            }
        }

        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.h.i f7724a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ Format d;
            final /* synthetic */ int e;
            final /* synthetic */ Object f;
            final /* synthetic */ long g;
            final /* synthetic */ long h;
            final /* synthetic */ long i;
            final /* synthetic */ long j;
            final /* synthetic */ long k;

            public b(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
                this.f7724a = iVar;
                this.b = i;
                this.c = i2;
                this.d = format;
                this.e = i3;
                this.f = obj;
                this.g = j;
                this.h = j2;
                this.i = j3;
                this.j = j4;
                this.k = j5;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7724a, this.b, this.c, this.d, this.e, this.f, a.this.a(this.g), a.this.a(this.h), this.i, this.j, this.k);
            }
        }

        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.h.i f7725a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ Format d;
            final /* synthetic */ int e;
            final /* synthetic */ Object f;
            final /* synthetic */ long g;
            final /* synthetic */ long h;
            final /* synthetic */ long i;
            final /* synthetic */ long j;
            final /* synthetic */ long k;

            public c(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
                this.f7725a = iVar;
                this.b = i;
                this.c = i2;
                this.d = format;
                this.e = i3;
                this.f = obj;
                this.g = j;
                this.h = j2;
                this.i = j3;
                this.j = j4;
                this.k = j5;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.b(this.f7725a, this.b, this.c, this.d, this.e, this.f, a.this.a(this.g), a.this.a(this.h), this.i, this.j, this.k);
            }
        }

        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.opos.exoplayer.core.h.i f7726a;
            final /* synthetic */ int b;
            final /* synthetic */ int c;
            final /* synthetic */ Format d;
            final /* synthetic */ int e;
            final /* synthetic */ Object f;
            final /* synthetic */ long g;
            final /* synthetic */ long h;
            final /* synthetic */ long i;
            final /* synthetic */ long j;
            final /* synthetic */ long k;
            final /* synthetic */ IOException l;
            final /* synthetic */ boolean m;

            public d(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
                this.f7726a = iVar;
                this.b = i;
                this.c = i2;
                this.d = format;
                this.e = i3;
                this.f = obj;
                this.g = j;
                this.h = j2;
                this.i = j3;
                this.j = j4;
                this.k = j5;
                this.l = iOException;
                this.m = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7726a, this.b, this.c, this.d, this.e, this.f, a.this.a(this.g), a.this.a(this.h), this.i, this.j, this.k, this.l, this.m);
            }
        }

        public class e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7727a;
            final /* synthetic */ Format b;
            final /* synthetic */ int c;
            final /* synthetic */ Object d;
            final /* synthetic */ long e;

            public e(int i, Format format, int i2, Object obj, long j) {
                this.f7727a = i;
                this.b = format;
                this.c = i2;
                this.d = obj;
                this.e = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.a(this.f7727a, this.b, this.c, this.d, a.this.a(this.e));
            }
        }

        public a(@Nullable Handler handler, @Nullable f fVar) {
            this(handler, fVar, 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long a(long j) {
            long a2 = com.opos.exoplayer.core.b.a(j);
            if (a2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.c + a2;
        }

        public void b(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
            Handler handler;
            if (this.b == null || (handler = this.f7722a) == null) {
                return;
            }
            handler.post(new c(iVar, i, i2, format, i3, obj, j, j2, j3, j4, j5));
        }

        public a(@Nullable Handler handler, @Nullable f fVar, long j) {
            this.f7722a = fVar != null ? (Handler) com.opos.exoplayer.core.i.a.a(handler) : null;
            this.b = fVar;
            this.c = j;
        }

        public void a(int i, Format format, int i2, Object obj, long j) {
            Handler handler;
            if (this.b == null || (handler = this.f7722a) == null) {
                return;
            }
            handler.post(new e(i, format, i2, obj, j));
        }

        public void a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3) {
            Handler handler;
            if (this.b == null || (handler = this.f7722a) == null) {
                return;
            }
            handler.post(new RunnableC0893a(iVar, i, i2, format, i3, obj, j, j2, j3));
        }

        public void a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
            Handler handler;
            if (this.b == null || (handler = this.f7722a) == null) {
                return;
            }
            handler.post(new b(iVar, i, i2, format, i3, obj, j, j2, j3, j4, j5));
        }

        public void a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            Handler handler;
            if (this.b == null || (handler = this.f7722a) == null) {
                return;
            }
            handler.post(new d(iVar, i, i2, format, i3, obj, j, j2, j3, j4, j5, iOException, z));
        }
    }

    void a(int i, Format format, int i2, Object obj, long j);

    void a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3);

    void a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5);

    void a(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z);

    void b(com.opos.exoplayer.core.h.i iVar, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5);
}
