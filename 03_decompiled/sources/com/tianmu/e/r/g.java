package com.tianmu.e.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.tianmu.e.r.f;
import com.tianmu.e.r.s.d.w;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class g {

    public class a implements h {

        /* renamed from: a, reason: collision with root package name */
        final InputStream f10874a;

        public a(InputStream inputStream) {
            this.f10874a = inputStream;
        }

        @Override // com.tianmu.e.r.g.h
        public f.b a(com.tianmu.e.r.f fVar) {
            try {
                return fVar.a(this.f10874a);
            } finally {
                this.f10874a.reset();
            }
        }
    }

    public class b implements h {

        /* renamed from: a, reason: collision with root package name */
        final ByteBuffer f10875a;

        public b(ByteBuffer byteBuffer) {
            this.f10875a = byteBuffer;
        }

        @Override // com.tianmu.e.r.g.h
        public f.b a(com.tianmu.e.r.f fVar) {
            try {
                return fVar.a(this.f10875a);
            } finally {
                com.tianmu.e.w.a.b(this.f10875a);
            }
        }
    }

    public class c implements h {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.e.r.p.m f10876a;
        final com.tianmu.e.r.q.a0.b b;

        public c(com.tianmu.e.r.p.m mVar, com.tianmu.e.r.q.a0.b bVar) {
            this.f10876a = mVar;
            this.b = bVar;
        }

        @Override // com.tianmu.e.r.g.h
        public f.b a(com.tianmu.e.r.f fVar) {
            w wVar;
            try {
                wVar = new w(new FileInputStream(this.f10876a.a().getFileDescriptor()), this.b);
                try {
                    f.b a2 = fVar.a(wVar);
                    wVar.b();
                    this.f10876a.a();
                    return a2;
                } catch (Throwable th) {
                    th = th;
                    if (wVar != null) {
                        wVar.b();
                    }
                    this.f10876a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                wVar = null;
            }
        }
    }

    public class d implements InterfaceC1107g {

        /* renamed from: a, reason: collision with root package name */
        final ByteBuffer f10877a;
        final com.tianmu.e.r.q.a0.b b;

        public d(ByteBuffer byteBuffer, com.tianmu.e.r.q.a0.b bVar) {
            this.f10877a = byteBuffer;
            this.b = bVar;
        }

        @Override // com.tianmu.e.r.g.InterfaceC1107g
        public int a(com.tianmu.e.r.f fVar) {
            try {
                return fVar.a(this.f10877a, this.b);
            } finally {
                com.tianmu.e.w.a.b(this.f10877a);
            }
        }
    }

    public class e implements InterfaceC1107g {

        /* renamed from: a, reason: collision with root package name */
        final InputStream f10878a;
        final com.tianmu.e.r.q.a0.b b;

        public e(InputStream inputStream, com.tianmu.e.r.q.a0.b bVar) {
            this.f10878a = inputStream;
            this.b = bVar;
        }

        @Override // com.tianmu.e.r.g.InterfaceC1107g
        public int a(com.tianmu.e.r.f fVar) {
            try {
                return fVar.a(this.f10878a, this.b);
            } finally {
                this.f10878a.reset();
            }
        }
    }

    public class f implements InterfaceC1107g {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.e.r.p.m f10879a;
        final com.tianmu.e.r.q.a0.b b;

        public f(com.tianmu.e.r.p.m mVar, com.tianmu.e.r.q.a0.b bVar) {
            this.f10879a = mVar;
            this.b = bVar;
        }

        @Override // com.tianmu.e.r.g.InterfaceC1107g
        public int a(com.tianmu.e.r.f fVar) {
            w wVar;
            try {
                wVar = new w(new FileInputStream(this.f10879a.a().getFileDescriptor()), this.b);
                try {
                    int a2 = fVar.a(wVar, this.b);
                    wVar.b();
                    this.f10879a.a();
                    return a2;
                } catch (Throwable th) {
                    th = th;
                    if (wVar != null) {
                        wVar.b();
                    }
                    this.f10879a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                wVar = null;
            }
        }
    }

    /* renamed from: com.tianmu.e.r.g$g, reason: collision with other inner class name */
    public interface InterfaceC1107g {
        int a(com.tianmu.e.r.f fVar);
    }

    public interface h {
        f.b a(com.tianmu.e.r.f fVar);
    }

    private static int a(@NonNull List<com.tianmu.e.r.f> list, InterfaceC1107g interfaceC1107g) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int a2 = interfaceC1107g.a(list.get(i));
            if (a2 != -1) {
                return a2;
            }
        }
        return -1;
    }

    @NonNull
    @RequiresApi(21)
    public static f.b b(@NonNull List<com.tianmu.e.r.f> list, @NonNull com.tianmu.e.r.p.m mVar, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        return a(list, new c(mVar, bVar));
    }

    @RequiresApi(21)
    public static int a(@NonNull List<com.tianmu.e.r.f> list, @NonNull com.tianmu.e.r.p.m mVar, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        return a(list, new f(mVar, bVar));
    }

    @NonNull
    public static f.b b(@NonNull List<com.tianmu.e.r.f> list, @Nullable InputStream inputStream, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        if (inputStream == null) {
            return f.b.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return a(list, new a(inputStream));
    }

    public static int a(@NonNull List<com.tianmu.e.r.f> list, @Nullable InputStream inputStream, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return a(list, new e(inputStream, bVar));
    }

    public static int a(@NonNull List<com.tianmu.e.r.f> list, @Nullable ByteBuffer byteBuffer, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        if (byteBuffer == null) {
            return -1;
        }
        return a(list, new d(byteBuffer, bVar));
    }

    @NonNull
    private static f.b a(@NonNull List<com.tianmu.e.r.f> list, h hVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            f.b a2 = hVar.a(list.get(i));
            if (a2 != f.b.UNKNOWN) {
                return a2;
            }
        }
        return f.b.UNKNOWN;
    }

    @NonNull
    public static f.b a(@NonNull List<com.tianmu.e.r.f> list, @Nullable ByteBuffer byteBuffer) {
        return byteBuffer == null ? f.b.UNKNOWN : a(list, new b(byteBuffer));
    }
}
