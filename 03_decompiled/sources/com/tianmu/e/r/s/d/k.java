package com.tianmu.e.r.s.d;

import android.util.Log;
import androidx.annotation.NonNull;
import com.tianmu.e.r.f;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class k implements com.tianmu.e.r.f {

    /* renamed from: a, reason: collision with root package name */
    static final byte[] f11040a = "Exif����".getBytes(Charset.forName("UTF-8"));
    private static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static final class a implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f11041a;

        public a(ByteBuffer byteBuffer) {
            this.f11041a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public int a(byte[] bArr, int i) {
            int min = Math.min(i, this.f11041a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f11041a.get(bArr, 0, min);
            return min;
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public int b() {
            return (a() << 8) | a();
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public long a(long j) {
            int min = (int) Math.min(this.f11041a.remaining(), j);
            ByteBuffer byteBuffer = this.f11041a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public short a() {
            if (this.f11041a.remaining() >= 1) {
                return (short) (this.f11041a.get() & 255);
            }
            throw new c.a();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f11042a;

        public b(byte[] bArr, int i) {
            this.f11042a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public int a() {
            return this.f11042a.remaining();
        }

        public int b(int i) {
            if (a(i, 4)) {
                return this.f11042a.getInt(i);
            }
            return -1;
        }

        public short a(int i) {
            if (a(i, 2)) {
                return this.f11042a.getShort(i);
            }
            return (short) -1;
        }

        public void a(ByteOrder byteOrder) {
            this.f11042a.order(byteOrder);
        }

        private boolean a(int i, int i2) {
            return this.f11042a.remaining() - i >= i2;
        }
    }

    public interface c {

        public static final class a extends IOException {
            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a(byte[] bArr, int i);

        long a(long j);

        short a();

        int b();
    }

    public static final class d implements c {

        /* renamed from: a, reason: collision with root package name */
        private final InputStream f11043a;

        public d(InputStream inputStream) {
            this.f11043a = inputStream;
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public int a(byte[] bArr, int i) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f11043a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new c.a();
            }
            return i2;
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public int b() {
            return (a() << 8) | a();
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public long a(long j) {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f11043a.skip(j2);
                if (skip <= 0) {
                    if (this.f11043a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        @Override // com.tianmu.e.r.s.d.k.c
        public short a() {
            int read = this.f11043a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new c.a();
        }
    }

    private static int a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    private int b(c cVar) {
        while (true) {
            short a2 = cVar.a();
            if (a2 == 255) {
                short a3 = cVar.a();
                if (a3 == 218 || a3 == 217) {
                    break;
                }
                int b2 = cVar.b() - 2;
                if (a3 == 225) {
                    return b2;
                }
                long j = b2;
                long a4 = cVar.a(j);
                if (a4 != j) {
                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Unable to skip enough data, type: ");
                        sb.append((int) a3);
                        sb.append(", wanted to skip: ");
                        sb.append(b2);
                        sb.append(", but actually skipped: ");
                        sb.append(a4);
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unknown segmentId=");
                sb2.append((int) a2);
            }
        }
        return -1;
    }

    private static int a(b bVar) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        short a2 = bVar.a(8);
        if (a2 != 18761) {
            if (a2 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unknown endianness = ");
                sb2.append((int) a2);
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.a(byteOrder);
        int b2 = bVar.b(12) + 8;
        short a3 = bVar.a(b2);
        for (int i = 0; i < a3; i++) {
            int a4 = a(b2, i);
            short a5 = bVar.a(a4);
            if (a5 == 274) {
                short a6 = bVar.a(a4 + 2);
                if (a6 >= 1 && a6 <= 12) {
                    int b3 = bVar.b(a4 + 4);
                    if (b3 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Got tagIndex=");
                            sb3.append(i);
                            sb3.append(" tagType=");
                            sb3.append((int) a5);
                            sb3.append(" formatCode=");
                            sb3.append((int) a6);
                            sb3.append(" componentCount=");
                            sb3.append(b3);
                        }
                        int i2 = b3 + b[a6];
                        if (i2 <= 4) {
                            int i3 = a4 + 8;
                            if (i3 >= 0 && i3 <= bVar.a()) {
                                if (i2 >= 0 && i2 + i3 <= bVar.a()) {
                                    return bVar.a(i3);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("Illegal number of bytes for TI tag data tagType=");
                                    sb4.append((int) a5);
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("Illegal tagValueOffset=");
                                sb5.append(i3);
                                sb5.append(" tagType=");
                                sb5.append((int) a5);
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) a6);
                        }
                    } else {
                        continue;
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) a6);
                }
            }
        }
        return -1;
    }

    private int a(c cVar, com.tianmu.e.r.q.a0.b bVar) {
        try {
            int b2 = cVar.b();
            if (!a(b2)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parser doesn't handle magic number: ");
                    sb.append(b2);
                    return -1;
                }
                return -1;
            }
            int b3 = b(cVar);
            if (b3 == -1) {
                return -1;
            }
            byte[] bArr = (byte[]) bVar.a(b3, byte[].class);
            try {
                int a2 = a(cVar, bArr, b3);
                bVar.a((com.tianmu.e.r.q.a0.b) bArr);
                return a2;
            } catch (Throwable th) {
                bVar.a((com.tianmu.e.r.q.a0.b) bArr);
                throw th;
            }
        } catch (c.a unused) {
            return -1;
        }
    }

    private int a(c cVar, byte[] bArr, int i) {
        int a2 = cVar.a(bArr, i);
        if (a2 != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to read exif segment data, length: ");
                sb.append(i);
                sb.append(", actually read: ");
                sb.append(a2);
            }
        } else if (a(bArr, i)) {
            return a(new b(bArr, i));
        }
        return -1;
    }

    @Override // com.tianmu.e.r.f
    public int a(@NonNull InputStream inputStream, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        return a(new d((InputStream) com.tianmu.e.w.k.a(inputStream)), (com.tianmu.e.r.q.a0.b) com.tianmu.e.w.k.a(bVar));
    }

    @Override // com.tianmu.e.r.f
    public int a(@NonNull ByteBuffer byteBuffer, @NonNull com.tianmu.e.r.q.a0.b bVar) {
        return a(new a((ByteBuffer) com.tianmu.e.w.k.a(byteBuffer)), (com.tianmu.e.r.q.a0.b) com.tianmu.e.w.k.a(bVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x008b, code lost:
    
        if ((r6 & 16) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return com.tianmu.e.r.f.b.WEBP_A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a0, code lost:
    
        if ((r6.a() & 8) != 0) goto L33;
     */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.tianmu.e.r.f.b a(com.tianmu.e.r.s.d.k.c r6) {
        /*
            r5 = this;
            int r0 = r6.b()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r1 = 65496(0xffd8, float:9.178E-41)
            if (r0 != r1) goto Ld
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.JPEG     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        Ld:
            int r0 = r0 << 8
            short r1 = r6.a()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r0 = r0 | r1
            r1 = 4671814(0x474946, float:6.546606E-39)
            if (r0 != r1) goto L1d
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.GIF     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L1d:
            int r0 = r0 << 8
            short r1 = r6.a()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r0 = r0 | r1
            r1 = -1991225785(0xffffffff89504e47, float:-2.5073895E-33)
            if (r0 != r1) goto L40
            r0 = 21
            r6.a(r0)     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            short r6 = r6.a()     // Catch: com.tianmu.e.r.s.d.k.c.a -> L3d
            r0 = 3
            if (r6 < r0) goto L39
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.PNG_A     // Catch: com.tianmu.e.r.s.d.k.c.a -> L3d
            goto La5
        L39:
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.PNG     // Catch: com.tianmu.e.r.s.d.k.c.a -> L3d
            goto La5
        L3d:
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.PNG     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L40:
            r1 = 1380533830(0x52494646, float:2.1611685E11)
            if (r0 == r1) goto L4a
            com.tianmu.e.r.f$b r6 = r5.a(r6, r0)     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L4a:
            r0 = 4
            r6.a(r0)     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            int r2 = r6.b()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            int r2 = r2 << 16
            int r3 = r6.b()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r2 = r2 | r3
            r3 = 1464156752(0x57454250, float:2.168886E14)
            if (r2 == r3) goto L62
        L5f:
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.UNKNOWN     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L62:
            int r2 = r6.b()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            int r2 = r2 << 16
            int r3 = r6.b()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r2 = r2 | r3
            r3 = r2 & (-256(0xffffffffffffff00, float:NaN))
            r4 = 1448097792(0x56503800, float:5.7234734E13)
            if (r3 == r4) goto L75
            goto L5f
        L75:
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 88
            if (r2 != r3) goto L93
            r6.a(r0)     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            short r6 = r6.a()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r0 = r6 & 2
            if (r0 == 0) goto L89
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.ANIMATED_WEBP     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L89:
            r6 = r6 & 16
            if (r6 == 0) goto L90
        L8d:
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.WEBP_A     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L90:
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.WEBP     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            goto La5
        L93:
            r3 = 76
            if (r2 != r3) goto L90
            r6.a(r0)     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            short r6 = r6.a()     // Catch: com.tianmu.e.r.s.d.k.c.a -> La3
            r6 = r6 & 8
            if (r6 == 0) goto L90
            goto L8d
        La3:
            com.tianmu.e.r.f$b r6 = com.tianmu.e.r.f.b.UNKNOWN
        La5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.s.d.k.a(com.tianmu.e.r.s.d.k$c):com.tianmu.e.r.f$b");
    }

    private f.b a(c cVar, int i) {
        if (((cVar.b() << 16) | cVar.b()) == 1718909296) {
            int b2 = (cVar.b() << 16) | cVar.b();
            if (b2 != 1635150195) {
                int i2 = 0;
                boolean z = b2 == 1635150182;
                cVar.a(4L);
                int i3 = i - 16;
                if (i3 % 4 == 0) {
                    while (i2 < 5 && i3 > 0) {
                        int b3 = (cVar.b() << 16) | cVar.b();
                        if (b3 != 1635150195) {
                            if (b3 == 1635150182) {
                                z = true;
                            }
                            i2++;
                            i3 -= 4;
                        }
                    }
                }
                if (z) {
                    return f.b.AVIF;
                }
            }
            return f.b.ANIMATED_AVIF;
        }
        return f.b.UNKNOWN;
    }

    @Override // com.tianmu.e.r.f
    @NonNull
    public f.b a(@NonNull InputStream inputStream) {
        return a(new d((InputStream) com.tianmu.e.w.k.a(inputStream)));
    }

    @Override // com.tianmu.e.r.f
    @NonNull
    public f.b a(@NonNull ByteBuffer byteBuffer) {
        return a(new a((ByteBuffer) com.tianmu.e.w.k.a(byteBuffer)));
    }

    private static boolean a(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    private boolean a(byte[] bArr, int i) {
        boolean z = bArr != null && i > f11040a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f11040a;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
        return z;
    }
}
