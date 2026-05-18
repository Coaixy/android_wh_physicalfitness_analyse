package com.opos.exoplayer.core.c.b;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.c.g;
import com.opos.exoplayer.core.c.h;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.k;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.opos.exoplayer.core.c.e {

    /* renamed from: a, reason: collision with root package name */
    public static final h f7613a = new C0880a();
    private static final byte[] b = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] c = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final byte[] d = y.c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] e = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] f = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID g = new UUID(72057594037932032L, -9223371306706625679L);
    private c A;
    private boolean B;
    private int C;
    private long D;
    private boolean E;
    private long F;
    private long G;
    private long H;
    private k I;
    private k J;
    private boolean K;
    private int L;
    private long M;
    private long N;
    private int O;
    private int P;
    private int[] Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private byte Z;
    private int aa;
    private int ab;
    private int ac;
    private boolean ad;
    private boolean ae;
    private g af;
    private final com.opos.exoplayer.core.c.b.c h;
    private final f i;
    private final SparseArray<c> j;
    private final boolean k;
    private final p l;
    private final p m;
    private final p n;
    private final p o;
    private final p p;
    private final p q;
    private final p r;
    private final p s;
    private final p t;
    private ByteBuffer u;
    private long v;
    private long w;
    private long x;
    private long y;
    private long z;

    /* renamed from: com.opos.exoplayer.core.c.b.a$a, reason: collision with other inner class name */
    public static class C0880a implements h {
        @Override // com.opos.exoplayer.core.c.h
        public com.opos.exoplayer.core.c.e[] a() {
            return new com.opos.exoplayer.core.c.e[]{new a()};
        }
    }

    public final class b implements com.opos.exoplayer.core.c.b.d {
        private b() {
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public int a(int i) {
            return a.this.a(i);
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public boolean b(int i) {
            return a.this.b(i);
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public void c(int i) {
            a.this.c(i);
        }

        public /* synthetic */ b(a aVar, C0880a c0880a) {
            this();
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public void a(int i, double d) {
            a.this.a(i, d);
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public void a(int i, int i2, com.opos.exoplayer.core.c.f fVar) {
            a.this.a(i, i2, fVar);
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public void a(int i, long j) {
            a.this.a(i, j);
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public void a(int i, long j, long j2) {
            a.this.a(i, j, j2);
        }

        @Override // com.opos.exoplayer.core.c.b.d
        public void a(int i, String str) {
            a.this.a(i, str);
        }
    }

    public static final class c {
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;
        public long J;
        public long K;

        @Nullable
        public d L;
        public boolean M;
        public boolean N;
        public n O;
        public int P;
        private String Q;

        /* renamed from: a, reason: collision with root package name */
        public String f7615a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public byte[] f;
        public n.a g;
        public byte[] h;
        public DrmInitData i;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public byte[] o;
        public int p;
        public boolean q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public float w;
        public float x;
        public float y;
        public float z;

        private c() {
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = null;
            this.p = -1;
            this.q = false;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = 1000;
            this.v = 200;
            this.w = -1.0f;
            this.x = -1.0f;
            this.y = -1.0f;
            this.z = -1.0f;
            this.A = -1.0f;
            this.B = -1.0f;
            this.C = -1.0f;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 1;
            this.H = -1;
            this.I = 8000;
            this.J = 0L;
            this.K = 0L;
            this.N = true;
            this.Q = "eng";
        }

        private byte[] c() {
            if (this.w == -1.0f || this.x == -1.0f || this.y == -1.0f || this.z == -1.0f || this.A == -1.0f || this.B == -1.0f || this.C == -1.0f || this.D == -1.0f || this.E == -1.0f || this.F == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.w * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.x * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.y * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.z * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.A * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.B * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.C * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.D * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.E + 0.5f));
            wrap.putShort((short) (this.F + 0.5f));
            wrap.putShort((short) this.u);
            wrap.putShort((short) this.v);
            return bArr;
        }

        public void b() {
            d dVar = this.L;
            if (dVar != null) {
                dVar.a();
            }
        }

        public /* synthetic */ c(C0880a c0880a) {
            this();
        }

        private static List<byte[]> a(p pVar) {
            try {
                pVar.d(16);
                if (pVar.n() != 826496599) {
                    return null;
                }
                byte[] bArr = pVar.f7840a;
                for (int d = pVar.d() + 20; d < bArr.length - 4; d++) {
                    if (bArr[d] == 0 && bArr[d + 1] == 0 && bArr[d + 2] == 1 && bArr[d + 3] == 15) {
                        return Collections.singletonList(Arrays.copyOfRange(bArr, d, bArr.length));
                    }
                }
                throw new o("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new o("Error parsing FourCC VC1 codec private");
            }
        }

        private static boolean b(p pVar) {
            try {
                int i = pVar.i();
                if (i == 1) {
                    return true;
                }
                if (i != 65534) {
                    return false;
                }
                pVar.c(24);
                if (pVar.q() == a.g.getMostSignificantBits()) {
                    if (pVar.q() == a.g.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new o("Error parsing MS/ACM codec private");
            }
        }

        private static List<byte[]> a(byte[] bArr) {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw new o("Error parsing vorbis codec private");
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4];
                    if (i != -1) {
                        break;
                    }
                    i3 += 255;
                    i4++;
                }
                int i5 = i4 + 1;
                int i6 = i3 + i;
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if (i2 != -1) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + i2;
                if (bArr[i8] != 1) {
                    throw new o("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i6];
                System.arraycopy(bArr, i8, bArr2, 0, i6);
                int i10 = i8 + i6;
                if (bArr[i10] != 3) {
                    throw new o("Error parsing vorbis codec private");
                }
                int i11 = i10 + i9;
                if (bArr[i11] != 5) {
                    throw new o("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i11];
                System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new o("Error parsing vorbis codec private");
            }
        }

        public void a() {
            d dVar = this.L;
            if (dVar != null) {
                dVar.a(this);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0350  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0358  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x037f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(com.opos.exoplayer.core.c.g r42, int r43) {
            /*
                Method dump skipped, instructions count: 1340
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.b.a.c.a(com.opos.exoplayer.core.c.g, int):void");
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final byte[] f7616a = new byte[12];
        private boolean b;
        private int c;
        private int d;
        private long e;
        private int f;

        public void a() {
            this.b = false;
        }

        public void a(c cVar) {
            if (!this.b || this.c <= 0) {
                return;
            }
            cVar.O.a(this.e, this.f, this.d, 0, cVar.g);
            this.c = 0;
        }

        public void a(c cVar, long j) {
            if (this.b) {
                int i = this.c;
                int i2 = i + 1;
                this.c = i2;
                if (i == 0) {
                    this.e = j;
                }
                if (i2 < 8) {
                    return;
                }
                cVar.O.a(this.e, this.f, this.d, 0, cVar.g);
                this.c = 0;
            }
        }

        public void a(com.opos.exoplayer.core.c.f fVar, int i, int i2) {
            if (!this.b) {
                fVar.c(this.f7616a, 0, 12);
                fVar.a();
                if (com.opos.exoplayer.core.a.a.b(this.f7616a) == -1) {
                    return;
                }
                this.b = true;
                this.c = 0;
            }
            if (this.c == 0) {
                this.f = i;
                this.d = 0;
            }
            this.d += i2;
        }
    }

    public a() {
        this(0);
    }

    private void d() {
        this.U = 0;
        this.ac = 0;
        this.ab = 0;
        this.V = false;
        this.W = false;
        this.Y = false;
        this.aa = 0;
        this.Z = (byte) 0;
        this.X = false;
        this.q.a();
    }

    private l e() {
        k kVar;
        k kVar2;
        if (this.w == -1 || this.z == -9223372036854775807L || (kVar = this.I) == null || kVar.a() == 0 || (kVar2 = this.J) == null || kVar2.a() != this.I.a()) {
            this.I = null;
            this.J = null;
            return new l.b(this.z);
        }
        int a2 = this.I.a();
        int[] iArr = new int[a2];
        long[] jArr = new long[a2];
        long[] jArr2 = new long[a2];
        long[] jArr3 = new long[a2];
        int i = 0;
        for (int i2 = 0; i2 < a2; i2++) {
            jArr3[i2] = this.I.a(i2);
            jArr[i2] = this.w + this.J.a(i2);
        }
        while (true) {
            int i3 = a2 - 1;
            if (i >= i3) {
                iArr[i3] = (int) ((this.w + this.v) - jArr[i3]);
                jArr2[i3] = this.z - jArr3[i3];
                this.I = null;
                this.J = null;
                return new com.opos.exoplayer.core.c.a(iArr, jArr, jArr2, jArr3);
            }
            int i4 = i + 1;
            iArr[i] = (int) (jArr[i4] - jArr[i]);
            jArr2[i] = jArr3[i4] - jArr3[i];
            i = i4;
        }
    }

    public int a(int i) {
        switch (i) {
            case 131:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
            case 155:
            case 159:
            case 176:
            case 179:
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
            case 215:
            case 231:
            case 241:
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 251 */:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 2274716:
                return 3;
            case 160:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
                return 5;
            default:
                return 0;
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public void c() {
    }

    public a(int i) {
        this(new com.opos.exoplayer.core.c.b.b(), i);
    }

    @Override // com.opos.exoplayer.core.c.e
    public int a(com.opos.exoplayer.core.c.f fVar, com.opos.exoplayer.core.c.k kVar) {
        this.ad = false;
        boolean z = true;
        while (z && !this.ad) {
            z = this.h.a(fVar);
            if (z && a(kVar, fVar.c())) {
                return 1;
            }
        }
        if (z) {
            return 0;
        }
        for (int i = 0; i < this.j.size(); i++) {
            this.j.valueAt(i).a();
        }
        return -1;
    }

    public boolean b(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    public void c(int i) {
        if (i == 160) {
            if (this.L != 2) {
                return;
            }
            if (!this.ae) {
                this.T |= 1;
            }
            a(this.j.get(this.R), this.M);
            this.L = 0;
            return;
        }
        if (i == 174) {
            if (a(this.A.f7615a)) {
                c cVar = this.A;
                cVar.a(this.af, cVar.b);
                SparseArray<c> sparseArray = this.j;
                c cVar2 = this.A;
                sparseArray.put(cVar2.b, cVar2);
            }
            this.A = null;
            return;
        }
        if (i == 19899) {
            int i2 = this.C;
            if (i2 != -1) {
                long j = this.D;
                if (j != -1) {
                    if (i2 == 475249515) {
                        this.F = j;
                        return;
                    }
                    return;
                }
            }
            throw new o("Mandatory element SeekID or SeekPosition not found");
        }
        if (i == 25152) {
            c cVar3 = this.A;
            if (cVar3.e) {
                n.a aVar = cVar3.g;
                if (aVar == null) {
                    throw new o("Encrypted Track found but ContentEncKeyID was not found");
                }
                cVar3.i = new DrmInitData(new DrmInitData.SchemeData(com.opos.exoplayer.core.b.b, MimeTypes.VIDEO_WEBM, aVar.b));
                return;
            }
            return;
        }
        if (i == 28032) {
            c cVar4 = this.A;
            if (cVar4.e && cVar4.f != null) {
                throw new o("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i == 357149030) {
            if (this.x == -9223372036854775807L) {
                this.x = 1000000L;
            }
            long j2 = this.y;
            if (j2 != -9223372036854775807L) {
                this.z = a(j2);
                return;
            }
            return;
        }
        if (i == 374648427) {
            if (this.j.size() == 0) {
                throw new o("No valid tracks were found");
            }
            this.af.a();
        } else if (i == 475249515 && !this.B) {
            this.af.a(e());
            this.B = true;
        }
    }

    public a(com.opos.exoplayer.core.c.b.c cVar, int i) {
        this.w = -1L;
        this.x = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.F = -1L;
        this.G = -1L;
        this.H = -9223372036854775807L;
        this.h = cVar;
        cVar.a(new b(this, null));
        this.k = (i & 1) == 0;
        this.i = new f();
        this.j = new SparseArray<>();
        this.n = new p(4);
        this.o = new p(ByteBuffer.allocate(4).putInt(-1).array());
        this.p = new p(4);
        this.l = new p(com.opos.exoplayer.core.i.n.f7836a);
        this.m = new p(4);
        this.q = new p();
        this.r = new p();
        this.s = new p(8);
        this.t = new p();
    }

    private int a(com.opos.exoplayer.core.c.f fVar, n nVar, int i) {
        int a2;
        int b2 = this.q.b();
        if (b2 > 0) {
            a2 = Math.min(i, b2);
            nVar.a(this.q, a2);
        } else {
            a2 = nVar.a(fVar, i, false);
        }
        this.U += a2;
        this.ac += a2;
        return a2;
    }

    private long a(long j) {
        long j2 = this.x;
        if (j2 != -9223372036854775807L) {
            return y.d(j, j2, 1000L);
        }
        throw new o("Can't scale timecode prior to timecodeScale being set.");
    }

    public void a(int i, double d2) {
        if (i == 181) {
            this.A.I = (int) d2;
        }
        if (i == 17545) {
            this.y = (long) d2;
            return;
        }
        switch (i) {
            case 21969:
                this.A.w = (float) d2;
                break;
            case 21970:
                this.A.x = (float) d2;
                break;
            case 21971:
                this.A.y = (float) d2;
                break;
            case 21972:
                this.A.z = (float) d2;
                break;
            case 21973:
                this.A.A = (float) d2;
                break;
            case 21974:
                this.A.B = (float) d2;
                break;
            case 21975:
                this.A.C = (float) d2;
                break;
            case 21976:
                this.A.D = (float) d2;
                break;
            case 21977:
                this.A.E = (float) d2;
                break;
            case 21978:
                this.A.F = (float) d2;
                break;
        }
    }

    public void a(int i, int i2, com.opos.exoplayer.core.c.f fVar) {
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        int i7 = 1;
        int i8 = 0;
        if (i != 161 && i != 163) {
            if (i == 16981) {
                byte[] bArr = new byte[i2];
                this.A.f = bArr;
                fVar.b(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                fVar.b(bArr2, 0, i2);
                this.A.g = new n.a(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.p.f7840a, (byte) 0);
                fVar.b(this.p.f7840a, 4 - i2, i2);
                this.p.c(0);
                this.C = (int) this.p.m();
                return;
            }
            if (i == 25506) {
                byte[] bArr3 = new byte[i2];
                this.A.h = bArr3;
                fVar.b(bArr3, 0, i2);
                return;
            } else if (i == 30322) {
                byte[] bArr4 = new byte[i2];
                this.A.o = bArr4;
                fVar.b(bArr4, 0, i2);
                return;
            } else {
                throw new o("Unexpected id: " + i);
            }
        }
        if (this.L == 0) {
            this.R = (int) this.i.a(fVar, false, true, 8);
            this.S = this.i.b();
            this.N = -9223372036854775807L;
            this.L = 1;
            this.n.a();
        }
        c cVar = this.j.get(this.R);
        if (cVar == null) {
            fVar.b(i2 - this.S);
            this.L = 0;
            return;
        }
        if (this.L == 1) {
            a(fVar, 3);
            int i9 = (this.n.f7840a[2] & 6) >> 1;
            byte b2 = 255;
            if (i9 == 0) {
                this.P = 1;
                int[] a2 = a(this.Q, 1);
                this.Q = a2;
                a2[0] = (i2 - this.S) - 3;
            } else {
                if (i != 163) {
                    throw new o("Lacing only supported in SimpleBlocks.");
                }
                int i10 = 4;
                a(fVar, 4);
                int i11 = (this.n.f7840a[3] & 255) + 1;
                this.P = i11;
                int[] a3 = a(this.Q, i11);
                this.Q = a3;
                if (i9 == 2) {
                    int i12 = (i2 - this.S) - 4;
                    int i13 = this.P;
                    Arrays.fill(a3, 0, i13, i12 / i13);
                } else {
                    if (i9 != 1) {
                        if (i9 != 3) {
                            throw new o("Unexpected lacing value: " + i9);
                        }
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            int i16 = this.P - i7;
                            if (i14 < i16) {
                                this.Q[i14] = i8;
                                int i17 = i10 + 1;
                                a(fVar, i17);
                                if (this.n.f7840a[i10] == 0) {
                                    throw new o("No valid varint length mask found");
                                }
                                int i18 = i8;
                                while (true) {
                                    if (i18 >= 8) {
                                        j = 0;
                                        break;
                                    }
                                    int i19 = i7 << (7 - i18);
                                    if ((this.n.f7840a[i10] & i19) != 0) {
                                        i17 += i18;
                                        a(fVar, i17);
                                        j = (~i19) & this.n.f7840a[i10] & b2;
                                        int i20 = i10 + 1;
                                        while (i20 < i17) {
                                            j = (j << 8) | (this.n.f7840a[i20] & b2);
                                            i20++;
                                            b2 = 255;
                                        }
                                        if (i14 > 0) {
                                            j -= (1 << ((i18 * 7) + 6)) - 1;
                                        }
                                    } else {
                                        i18++;
                                        i7 = 1;
                                        b2 = 255;
                                    }
                                }
                                i10 = i17;
                                if (j < -2147483648L || j > 2147483647L) {
                                    break;
                                }
                                int i21 = (int) j;
                                int[] iArr = this.Q;
                                if (i14 != 0) {
                                    i21 += iArr[i14 - 1];
                                }
                                iArr[i14] = i21;
                                i15 += i21;
                                i14++;
                                i7 = 1;
                                i8 = 0;
                                b2 = 255;
                            } else {
                                this.Q[i16] = ((i2 - this.S) - i10) - i15;
                                break;
                            }
                        }
                        throw new o("EBML lacing sample size out of range.");
                    }
                    int i22 = 0;
                    int i23 = 0;
                    while (true) {
                        i4 = this.P - 1;
                        if (i22 >= i4) {
                            break;
                        }
                        this.Q[i22] = 0;
                        while (true) {
                            i5 = i10 + 1;
                            a(fVar, i5);
                            int i24 = this.n.f7840a[i10] & 255;
                            int[] iArr2 = this.Q;
                            i6 = iArr2[i22] + i24;
                            iArr2[i22] = i6;
                            if (i24 != 255) {
                                break;
                            } else {
                                i10 = i5;
                            }
                        }
                        i23 += i6;
                        i22++;
                        i10 = i5;
                    }
                    this.Q[i4] = ((i2 - this.S) - i10) - i23;
                }
            }
            byte[] bArr5 = this.n.f7840a;
            this.M = this.H + a((bArr5[1] & 255) | (bArr5[0] << 8));
            byte b3 = this.n.f7840a[2];
            this.T = ((cVar.c == 2 || (i == 163 && (b3 & 128) == 128)) ? 1 : 0) | ((b3 & 8) == 8 ? Integer.MIN_VALUE : 0);
            this.L = 2;
            this.O = 0;
            i3 = 163;
        } else {
            i3 = 163;
        }
        if (i != i3) {
            a(fVar, cVar, this.Q[0]);
            return;
        }
        while (true) {
            int i25 = this.O;
            if (i25 < this.P) {
                a(fVar, cVar, this.Q[i25]);
                a(cVar, this.M + ((this.O * cVar.d) / 1000));
                this.O++;
            } else {
                this.L = 0;
                return;
            }
        }
    }

    public void a(int i, long j) {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw new o("ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw new o("ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                this.A.c = (int) j;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                this.A.M = j == 1;
                return;
            case 155:
                this.N = a(j);
                return;
            case 159:
                this.A.G = (int) j;
                return;
            case 176:
                this.A.j = (int) j;
                return;
            case 179:
                this.I.a(a(j));
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
                this.A.k = (int) j;
                return;
            case 215:
                this.A.b = (int) j;
                return;
            case 231:
                this.H = a(j);
                return;
            case 241:
                if (this.K) {
                    return;
                }
                this.J.a(j);
                this.K = true;
                return;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 251 */:
                this.ae = true;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw new o("ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw new o("DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw new o("EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw new o("ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw new o("AESSettingsCipherMode " + j + " not supported");
            case 21420:
                this.D = j + this.w;
                return;
            case 21432:
                int i2 = (int) j;
                if (i2 == 0) {
                    this.A.p = 0;
                    return;
                }
                if (i2 == 1) {
                    this.A.p = 2;
                    return;
                } else if (i2 == 3) {
                    this.A.p = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.A.p = 3;
                    return;
                }
            case 21680:
                this.A.l = (int) j;
                return;
            case 21682:
                this.A.n = (int) j;
                return;
            case 21690:
                this.A.m = (int) j;
                return;
            case 21930:
                this.A.N = j == 1;
                return;
            case 22186:
                this.A.J = j;
                return;
            case 22203:
                this.A.K = j;
                return;
            case 25188:
                this.A.H = (int) j;
                return;
            case 2352003:
                this.A.d = (int) j;
                return;
            case 2807729:
                this.x = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i3 = (int) j;
                        if (i3 == 1) {
                            this.A.t = 2;
                            return;
                        } else {
                            if (i3 != 2) {
                                return;
                            }
                            this.A.t = 1;
                            return;
                        }
                    case 21946:
                        int i4 = (int) j;
                        if (i4 != 1) {
                            if (i4 == 16) {
                                this.A.s = 6;
                                return;
                            } else if (i4 == 18) {
                                this.A.s = 7;
                                return;
                            } else if (i4 != 6 && i4 != 7) {
                                return;
                            }
                        }
                        this.A.s = 3;
                        return;
                    case 21947:
                        c cVar = this.A;
                        cVar.q = true;
                        int i5 = (int) j;
                        if (i5 == 1) {
                            cVar.r = 1;
                            return;
                        }
                        if (i5 == 9) {
                            cVar.r = 6;
                            return;
                        } else {
                            if (i5 == 4 || i5 == 5 || i5 == 6 || i5 == 7) {
                                cVar.r = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        this.A.u = (int) j;
                        return;
                    case 21949:
                        this.A.v = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public void a(int i, long j, long j2) {
        if (i == 160) {
            this.ae = false;
            return;
        }
        if (i == 174) {
            this.A = new c(null);
            return;
        }
        if (i == 187) {
            this.K = false;
            return;
        }
        if (i == 19899) {
            this.C = -1;
            this.D = -1L;
            return;
        }
        if (i == 20533) {
            this.A.e = true;
            return;
        }
        if (i == 21968) {
            this.A.q = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.w;
            if (j3 != -1 && j3 != j) {
                throw new o("Multiple Segment elements not supported");
            }
            this.w = j;
            this.v = j2;
            return;
        }
        if (i == 475249515) {
            this.I = new k();
            this.J = new k();
        } else if (i == 524531317 && !this.B) {
            if (this.k && this.F != -1) {
                this.E = true;
            } else {
                this.af.a(new l.b(this.z));
                this.B = true;
            }
        }
    }

    public void a(int i, String str) {
        if (i == 134) {
            this.A.f7615a = str;
            return;
        }
        if (i != 17026) {
            if (i != 2274716) {
                return;
            }
            this.A.Q = str;
        } else {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            throw new o("DocType " + str + " not supported");
        }
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(long j, long j2) {
        this.H = -9223372036854775807L;
        this.L = 0;
        this.h.a();
        this.i.a();
        d();
        for (int i = 0; i < this.j.size(); i++) {
            this.j.valueAt(i).b();
        }
    }

    private void a(c cVar, long j) {
        d dVar = cVar.L;
        if (dVar != null) {
            dVar.a(cVar, j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f7615a)) {
                a(cVar, "%02d:%02d:%02d,%03d", 19, 1000L, c);
            } else if ("S_TEXT/ASS".equals(cVar.f7615a)) {
                a(cVar, "%01d:%02d:%02d:%02d", 21, 10000L, f);
            }
            cVar.O.a(j, this.T, this.ac, 0, cVar.g);
        }
        this.ad = true;
        d();
    }

    private void a(c cVar, String str, int i, long j, byte[] bArr) {
        a(this.r.f7840a, this.N, str, i, j, bArr);
        n nVar = cVar.O;
        p pVar = this.r;
        nVar.a(pVar, pVar.c());
        this.ac += this.r.c();
    }

    private void a(com.opos.exoplayer.core.c.f fVar, int i) {
        if (this.n.c() >= i) {
            return;
        }
        if (this.n.e() < i) {
            p pVar = this.n;
            byte[] bArr = pVar.f7840a;
            pVar.a(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i)), this.n.c());
        }
        p pVar2 = this.n;
        fVar.b(pVar2.f7840a, pVar2.c(), i - this.n.c());
        this.n.b(i);
    }

    private void a(com.opos.exoplayer.core.c.f fVar, c cVar, int i) {
        int i2;
        if ("S_TEXT/UTF8".equals(cVar.f7615a)) {
            a(fVar, b, i);
            return;
        }
        if ("S_TEXT/ASS".equals(cVar.f7615a)) {
            a(fVar, e, i);
            return;
        }
        n nVar = cVar.O;
        if (!this.V) {
            if (cVar.e) {
                this.T &= -1073741825;
                if (!this.W) {
                    fVar.b(this.n.f7840a, 0, 1);
                    this.U++;
                    byte b2 = this.n.f7840a[0];
                    if ((b2 & 128) == 128) {
                        throw new o("Extension bit is set in signal byte");
                    }
                    this.Z = b2;
                    this.W = true;
                }
                byte b3 = this.Z;
                if ((b3 & 1) == 1) {
                    boolean z = (b3 & 2) == 2;
                    this.T |= 1073741824;
                    if (!this.X) {
                        fVar.b(this.s.f7840a, 0, 8);
                        this.U += 8;
                        this.X = true;
                        p pVar = this.n;
                        pVar.f7840a[0] = (byte) ((z ? 128 : 0) | 8);
                        pVar.c(0);
                        nVar.a(this.n, 1);
                        this.ac++;
                        this.s.c(0);
                        nVar.a(this.s, 8);
                        this.ac += 8;
                    }
                    if (z) {
                        if (!this.Y) {
                            fVar.b(this.n.f7840a, 0, 1);
                            this.U++;
                            this.n.c(0);
                            this.aa = this.n.g();
                            this.Y = true;
                        }
                        int i3 = this.aa * 4;
                        this.n.a(i3);
                        fVar.b(this.n.f7840a, 0, i3);
                        this.U += i3;
                        short s = (short) ((this.aa / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.u;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.u = ByteBuffer.allocate(i4);
                        }
                        this.u.position(0);
                        this.u.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.aa;
                            if (i5 >= i2) {
                                break;
                            }
                            int u = this.n.u();
                            if (i5 % 2 == 0) {
                                this.u.putShort((short) (u - i6));
                            } else {
                                this.u.putInt(u - i6);
                            }
                            i5++;
                            i6 = u;
                        }
                        int i7 = (i - this.U) - i6;
                        int i8 = i2 % 2;
                        ByteBuffer byteBuffer2 = this.u;
                        if (i8 == 1) {
                            byteBuffer2.putInt(i7);
                        } else {
                            byteBuffer2.putShort((short) i7);
                            this.u.putInt(0);
                        }
                        this.t.a(this.u.array(), i4);
                        nVar.a(this.t, i4);
                        this.ac += i4;
                    }
                }
            } else {
                byte[] bArr = cVar.f;
                if (bArr != null) {
                    this.q.a(bArr, bArr.length);
                }
            }
            this.V = true;
        }
        int c2 = i + this.q.c();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f7615a) && !"V_MPEGH/ISO/HEVC".equals(cVar.f7615a)) {
            if (cVar.L != null) {
                com.opos.exoplayer.core.i.a.b(this.q.c() == 0);
                cVar.L.a(fVar, this.T, c2);
            }
            while (true) {
                int i9 = this.U;
                if (i9 >= c2) {
                    break;
                } else {
                    a(fVar, nVar, c2 - i9);
                }
            }
        } else {
            byte[] bArr2 = this.m.f7840a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i10 = cVar.P;
            int i11 = 4 - i10;
            while (this.U < c2) {
                int i12 = this.ab;
                if (i12 == 0) {
                    a(fVar, bArr2, i11, i10);
                    this.m.c(0);
                    this.ab = this.m.u();
                    this.l.c(0);
                    nVar.a(this.l, 4);
                    this.ac += 4;
                } else {
                    this.ab = i12 - a(fVar, nVar, i12);
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f7615a)) {
            this.o.c(0);
            nVar.a(this.o, 4);
            this.ac += 4;
        }
    }

    private void a(com.opos.exoplayer.core.c.f fVar, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.r.e() < length) {
            this.r.f7840a = Arrays.copyOf(bArr, length + i);
        } else {
            System.arraycopy(bArr, 0, this.r.f7840a, 0, bArr.length);
        }
        fVar.b(this.r.f7840a, bArr.length, i);
        this.r.a(length);
    }

    private void a(com.opos.exoplayer.core.c.f fVar, byte[] bArr, int i, int i2) {
        int min = Math.min(i2, this.q.b());
        fVar.b(bArr, i + min, i2 - min);
        if (min > 0) {
            this.q.a(bArr, i, min);
        }
        this.U += i2;
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(g gVar) {
        this.af = gVar;
    }

    private static void a(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] c2;
        if (j == -9223372036854775807L) {
            c2 = bArr2;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - ((i2 * 3600) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int i4 = (int) (j4 / 1000000);
            c2 = y.c(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (i4 * 1000000)) / j2))));
        }
        System.arraycopy(c2, 0, bArr, i, bArr2.length);
    }

    @Override // com.opos.exoplayer.core.c.e
    public boolean a(com.opos.exoplayer.core.c.f fVar) {
        return new e().a(fVar);
    }

    private boolean a(com.opos.exoplayer.core.c.k kVar, long j) {
        if (this.E) {
            this.G = j;
            kVar.f7699a = this.F;
            this.E = false;
            return true;
        }
        if (this.B) {
            long j2 = this.G;
            if (j2 != -1) {
                kVar.f7699a = j2;
                this.G = -1L;
                return true;
            }
        }
        return false;
    }

    private static boolean a(String str) {
        return "V_VP8".equals(str) || "V_VP9".equals(str) || "V_MPEG2".equals(str) || "V_MPEG4/ISO/SP".equals(str) || "V_MPEG4/ISO/ASP".equals(str) || "V_MPEG4/ISO/AP".equals(str) || "V_MPEG4/ISO/AVC".equals(str) || "V_MPEGH/ISO/HEVC".equals(str) || "V_MS/VFW/FOURCC".equals(str) || "V_THEORA".equals(str) || "A_OPUS".equals(str) || "A_VORBIS".equals(str) || "A_AAC".equals(str) || "A_MPEG/L2".equals(str) || "A_MPEG/L3".equals(str) || "A_AC3".equals(str) || "A_EAC3".equals(str) || "A_TRUEHD".equals(str) || "A_DTS".equals(str) || "A_DTS/EXPRESS".equals(str) || "A_DTS/LOSSLESS".equals(str) || "A_FLAC".equals(str) || "A_MS/ACM".equals(str) || "A_PCM/INT/LIT".equals(str) || "S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_VOBSUB".equals(str) || "S_HDMV/PGS".equals(str) || "S_DVBSUB".equals(str);
    }

    private static int[] a(int[] iArr, int i) {
        return iArr == null ? new int[i] : iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }
}
