package com.opos.exoplayer.core.d;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.b.e;
import com.opos.exoplayer.core.d.d;
import com.opos.exoplayer.core.h;
import com.opos.exoplayer.core.i.n;
import com.opos.exoplayer.core.i.x;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b extends com.opos.exoplayer.core.a {
    private static final byte[] b = y.g("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private long A;
    private int B;
    private int C;
    private ByteBuffer D;
    private boolean E;
    private boolean F;
    private int G;
    private int H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;

    /* renamed from: a, reason: collision with root package name */
    protected com.opos.exoplayer.core.b.d f7705a;
    private final c c;

    @Nullable
    private final com.opos.exoplayer.core.drm.b<com.opos.exoplayer.core.drm.d> d;
    private final boolean e;
    private final e f;
    private final e g;
    private final l h;
    private final List<Long> i;
    private final MediaCodec.BufferInfo j;
    private Format k;
    private com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> l;
    private com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> m;
    private MediaCodec n;
    private com.opos.exoplayer.core.d.a o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private ByteBuffer[] y;
    private ByteBuffer[] z;

    public static class a extends com.opos.exoplayer.core.i.b {

        /* renamed from: a, reason: collision with root package name */
        public final String f7706a;
        public final boolean b;
        public final String c;
        public final String d;

        public a(Format format, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + format, th);
            this.f7706a = format.f;
            this.b = z;
            this.c = null;
            this.d = a(i);
        }

        @Override // com.opos.exoplayer.core.i.b
        public String a() {
            return "DecoderInitializationException";
        }

        public a(Format format, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + format, th);
            this.f7706a = format.f;
            this.b = z;
            this.c = str;
            this.d = y.f7847a >= 21 ? a(th) : null;
        }

        private static String a(int i) {
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        @TargetApi(21)
        private static String a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    public b(int i, c cVar, @Nullable com.opos.exoplayer.core.drm.b<com.opos.exoplayer.core.drm.d> bVar, boolean z) {
        super(i);
        com.opos.exoplayer.core.i.a.b(y.f7847a >= 16);
        this.c = (c) com.opos.exoplayer.core.i.a.a(cVar);
        this.d = bVar;
        this.e = z;
        this.f = new e(0);
        this.g = e.e();
        this.h = new l();
        this.i = new ArrayList();
        this.j = new MediaCodec.BufferInfo();
        this.G = 0;
        this.H = 0;
    }

    private void D() {
        if (y.f7847a < 21) {
            this.y = this.n.getInputBuffers();
            this.z = this.n.getOutputBuffers();
        }
    }

    private void E() {
        if (y.f7847a < 21) {
            this.y = null;
            this.z = null;
        }
    }

    private boolean F() {
        return this.C >= 0;
    }

    private void G() {
        this.B = -1;
        this.f.b = null;
    }

    private void H() {
        this.C = -1;
        this.D = null;
    }

    private void I() {
        MediaFormat outputFormat = this.n.getOutputFormat();
        if (this.p != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.x = true;
            return;
        }
        if (this.v) {
            outputFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT, 1);
        }
        a(this.n, outputFormat);
    }

    private void J() {
        if (y.f7847a < 21) {
            this.z = this.n.getOutputBuffers();
        }
    }

    private void K() {
        if (this.H == 2) {
            A();
            x();
        } else {
            this.L = true;
            w();
        }
    }

    private int b(String str) {
        int i = y.f7847a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = y.d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = y.b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private boolean d(long j) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            if (this.i.get(i).longValue() == j) {
                this.i.remove(i);
                return true;
            }
        }
        return false;
    }

    private static boolean e(String str) {
        return y.f7847a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private boolean v() {
        int position;
        int a2;
        MediaCodec mediaCodec = this.n;
        if (mediaCodec == null || this.H == 2 || this.K) {
            return false;
        }
        if (this.B < 0) {
            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            this.B = dequeueInputBuffer;
            if (dequeueInputBuffer < 0) {
                return false;
            }
            this.f.b = b(dequeueInputBuffer);
            this.f.a();
        }
        if (this.H == 1) {
            if (!this.s) {
                this.J = true;
                this.n.queueInputBuffer(this.B, 0, 0, 0L, 4);
                G();
            }
            this.H = 2;
            return false;
        }
        if (this.w) {
            this.w = false;
            ByteBuffer byteBuffer = this.f.b;
            byte[] bArr = b;
            byteBuffer.put(bArr);
            this.n.queueInputBuffer(this.B, 0, bArr.length, 0L, 0);
            G();
            this.I = true;
            return true;
        }
        if (this.M) {
            a2 = -4;
            position = 0;
        } else {
            if (this.G == 1) {
                for (int i = 0; i < this.k.h.size(); i++) {
                    this.f.b.put(this.k.h.get(i));
                }
                this.G = 2;
            }
            position = this.f.b.position();
            a2 = a(this.h, this.f, false);
        }
        if (a2 == -3) {
            return false;
        }
        if (a2 == -5) {
            if (this.G == 2) {
                this.f.a();
                this.G = 1;
            }
            b(this.h.f7850a);
            return true;
        }
        if (this.f.c()) {
            if (this.G == 2) {
                this.f.a();
                this.G = 1;
            }
            this.K = true;
            if (!this.I) {
                K();
                return false;
            }
            try {
                if (!this.s) {
                    this.J = true;
                    this.n.queueInputBuffer(this.B, 0, 0, 0L, 4);
                    G();
                }
                return false;
            } catch (MediaCodec.CryptoException e) {
                String a3 = y.a(e);
                h a4 = h.a(e, r());
                a4.a(a3);
                throw a4;
            }
        }
        if (this.N && !this.f.d()) {
            this.f.a();
            if (this.G == 2) {
                this.G = 1;
            }
            return true;
        }
        this.N = false;
        boolean g = this.f.g();
        boolean b2 = b(g);
        this.M = b2;
        if (b2) {
            return false;
        }
        if (this.q && !g) {
            n.a(this.f.b);
            if (this.f.b.position() == 0) {
                return true;
            }
            this.q = false;
        }
        try {
            e eVar = this.f;
            long j = eVar.c;
            if (eVar.d_()) {
                this.i.add(Long.valueOf(j));
            }
            this.f.h();
            a(this.f);
            if (g) {
                this.n.queueSecureInputBuffer(this.B, 0, a(this.f, position), j, 0);
            } else {
                this.n.queueInputBuffer(this.B, 0, this.f.b.limit(), j, 0);
            }
            G();
            this.I = true;
            this.G = 0;
            this.f7705a.c++;
            return true;
        } catch (MediaCodec.CryptoException e2) {
            String a5 = y.a(e2);
            h a6 = h.a(e2, r());
            a6.a(a5);
            throw a6;
        }
    }

    public void A() {
        this.A = -9223372036854775807L;
        G();
        H();
        this.M = false;
        this.E = false;
        this.i.clear();
        E();
        this.o = null;
        this.F = false;
        this.I = false;
        this.q = false;
        this.r = false;
        this.p = 0;
        this.s = false;
        this.t = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.J = false;
        this.G = 0;
        this.H = 0;
        MediaCodec mediaCodec = this.n;
        if (mediaCodec != null) {
            this.f7705a.b++;
            try {
                mediaCodec.stop();
                try {
                    this.n.release();
                    this.n = null;
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar = this.l;
                    if (aVar == null || this.m == aVar) {
                        return;
                    }
                    try {
                        this.d.a(aVar);
                    } finally {
                    }
                } catch (Throwable th) {
                    this.n = null;
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar2 = this.l;
                    if (aVar2 != null && this.m != aVar2) {
                        try {
                            this.d.a(aVar2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.n.release();
                    this.n = null;
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar3 = this.l;
                    if (aVar3 != null && this.m != aVar3) {
                        try {
                            this.d.a(aVar3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.n = null;
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar4 = this.l;
                    if (aVar4 != null && this.m != aVar4) {
                        try {
                            this.d.a(aVar4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    public void B() {
        this.A = -9223372036854775807L;
        G();
        H();
        this.N = true;
        this.M = false;
        this.E = false;
        this.i.clear();
        this.w = false;
        this.x = false;
        if (this.r || ((this.t && this.J) || this.H != 0)) {
            A();
            x();
        } else {
            this.n.flush();
            this.I = false;
        }
        if (!this.F || this.k == null) {
            return;
        }
        this.G = 1;
    }

    public long C() {
        return 0L;
    }

    @Override // com.opos.exoplayer.core.u
    public final int a(Format format) {
        try {
            return a(this.c, this.d, format);
        } catch (d.a e) {
            String a2 = y.a(e);
            h a3 = h.a(e, r());
            a3.a(a2);
            throw a3;
        }
    }

    public abstract int a(c cVar, com.opos.exoplayer.core.drm.b<com.opos.exoplayer.core.drm.d> bVar, Format format);

    public abstract void a(com.opos.exoplayer.core.d.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto);

    public abstract boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z);

    public final MediaFormat c(Format format) {
        MediaFormat b2 = format.b();
        if (y.f7847a >= 23) {
            a(b2);
        }
        return b2;
    }

    @Override // com.opos.exoplayer.core.a, com.opos.exoplayer.core.u
    public final int m() {
        return 8;
    }

    @Override // com.opos.exoplayer.core.a
    public void n() {
    }

    @Override // com.opos.exoplayer.core.a
    public void o() {
    }

    @Override // com.opos.exoplayer.core.a
    public void p() {
        this.k = null;
        try {
            A();
            try {
                com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar = this.l;
                if (aVar != null) {
                    this.d.a(aVar);
                }
                try {
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar2 = this.m;
                    if (aVar2 != null && aVar2 != this.l) {
                        this.d.a(aVar2);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar3 = this.m;
                    if (aVar3 != null && aVar3 != this.l) {
                        this.d.a(aVar3);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.l != null) {
                    this.d.a(this.l);
                }
                try {
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar4 = this.m;
                    if (aVar4 != null && aVar4 != this.l) {
                        this.d.a(aVar4);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar5 = this.m;
                    if (aVar5 != null && aVar5 != this.l) {
                        this.d.a(aVar5);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // com.opos.exoplayer.core.t
    public boolean t() {
        return (this.k == null || this.M || (!s() && !F() && (this.A == -9223372036854775807L || SystemClock.elapsedRealtime() >= this.A))) ? false : true;
    }

    @Override // com.opos.exoplayer.core.t
    public boolean u() {
        return this.L;
    }

    public void w() {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x() {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.d.b.x():void");
    }

    public final MediaCodec y() {
        return this.n;
    }

    public final com.opos.exoplayer.core.d.a z() {
        return this.o;
    }

    private static MediaCodec.CryptoInfo a(e eVar, int i) {
        MediaCodec.CryptoInfo a2 = eVar.f7605a.a();
        if (i == 0) {
            return a2;
        }
        if (a2.numBytesOfClearData == null) {
            a2.numBytesOfClearData = new int[1];
        }
        int[] iArr = a2.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return a2;
    }

    private ByteBuffer b(int i) {
        return y.f7847a >= 21 ? this.n.getInputBuffer(i) : this.y[i];
    }

    private ByteBuffer c(int i) {
        return y.f7847a >= 21 ? this.n.getOutputBuffer(i) : this.z[i];
    }

    private static boolean d(String str) {
        int i = y.f7847a;
        return (i <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (i <= 19 && "hb2000".equals(y.b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
    }

    public com.opos.exoplayer.core.d.a a(c cVar, Format format, boolean z) {
        return cVar.a(format.f, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (r5.k == r0.k) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(com.opos.exoplayer.core.Format r5) {
        /*
            r4 = this;
            com.opos.exoplayer.core.Format r0 = r4.k
            r4.k = r5
            com.opos.exoplayer.core.drm.DrmInitData r5 = r5.i
            r1 = 0
            if (r0 != 0) goto Lb
            r2 = r1
            goto Ld
        Lb:
            com.opos.exoplayer.core.drm.DrmInitData r2 = r0.i
        Ld:
            boolean r5 = com.opos.exoplayer.core.i.y.a(r5, r2)
            r2 = 1
            r5 = r5 ^ r2
            if (r5 == 0) goto L50
            com.opos.exoplayer.core.Format r5 = r4.k
            com.opos.exoplayer.core.drm.DrmInitData r5 = r5.i
            if (r5 == 0) goto L4e
            com.opos.exoplayer.core.drm.b<com.opos.exoplayer.core.drm.d> r5 = r4.d
            if (r5 == 0) goto L37
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.opos.exoplayer.core.Format r3 = r4.k
            com.opos.exoplayer.core.drm.DrmInitData r3 = r3.i
            com.opos.exoplayer.core.drm.a r5 = r5.a(r1, r3)
            r4.m = r5
            com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> r1 = r4.l
            if (r5 != r1) goto L50
            com.opos.exoplayer.core.drm.b<com.opos.exoplayer.core.drm.d> r1 = r4.d
            r1.a(r5)
            goto L50
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r5.<init>(r0)
            java.lang.String r0 = com.opos.exoplayer.core.i.y.a(r5)
            int r1 = r4.r()
            com.opos.exoplayer.core.h r5 = com.opos.exoplayer.core.h.a(r5, r1)
            r5.a(r0)
            throw r5
        L4e:
            r4.m = r1
        L50:
            com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> r5 = r4.m
            com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> r1 = r4.l
            if (r5 != r1) goto L84
            android.media.MediaCodec r5 = r4.n
            if (r5 == 0) goto L84
            com.opos.exoplayer.core.d.a r1 = r4.o
            boolean r1 = r1.b
            com.opos.exoplayer.core.Format r3 = r4.k
            boolean r5 = r4.a(r5, r1, r0, r3)
            if (r5 == 0) goto L84
            r4.F = r2
            r4.G = r2
            int r5 = r4.p
            r1 = 2
            if (r5 == r1) goto L81
            if (r5 != r2) goto L80
            com.opos.exoplayer.core.Format r5 = r4.k
            int r1 = r5.j
            int r3 = r0.j
            if (r1 != r3) goto L80
            int r5 = r5.k
            int r0 = r0.k
            if (r5 != r0) goto L80
            goto L81
        L80:
            r2 = 0
        L81:
            r4.w = r2
            goto L91
        L84:
            boolean r5 = r4.I
            if (r5 == 0) goto L8b
            r4.H = r2
            goto L91
        L8b:
            r4.A()
            r4.x()
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.d.b.b(com.opos.exoplayer.core.Format):void");
    }

    public void c(long j) {
    }

    private boolean b(long j, long j2) {
        boolean a2;
        int dequeueOutputBuffer;
        if (!F()) {
            if (!this.u || !this.J) {
                dequeueOutputBuffer = this.n.dequeueOutputBuffer(this.j, C());
            } else {
                try {
                    dequeueOutputBuffer = this.n.dequeueOutputBuffer(this.j, C());
                } catch (IllegalStateException unused) {
                    K();
                    if (this.L) {
                        A();
                    }
                    return false;
                }
            }
            if (dequeueOutputBuffer < 0) {
                if (dequeueOutputBuffer == -2) {
                    I();
                    return true;
                }
                if (dequeueOutputBuffer == -3) {
                    J();
                    return true;
                }
                if (this.s && (this.K || this.H == 2)) {
                    K();
                }
                return false;
            }
            if (this.x) {
                this.x = false;
                this.n.releaseOutputBuffer(dequeueOutputBuffer, false);
                return true;
            }
            if ((this.j.flags & 4) != 0) {
                K();
                return false;
            }
            this.C = dequeueOutputBuffer;
            ByteBuffer c = c(dequeueOutputBuffer);
            this.D = c;
            if (c != null) {
                c.position(this.j.offset);
                ByteBuffer byteBuffer = this.D;
                MediaCodec.BufferInfo bufferInfo = this.j;
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            }
            this.E = d(this.j.presentationTimeUs);
        }
        if (!this.u || !this.J) {
            MediaCodec mediaCodec = this.n;
            ByteBuffer byteBuffer2 = this.D;
            int i = this.C;
            MediaCodec.BufferInfo bufferInfo2 = this.j;
            a2 = a(j, j2, mediaCodec, byteBuffer2, i, bufferInfo2.flags, bufferInfo2.presentationTimeUs, this.E);
        } else {
            try {
                MediaCodec mediaCodec2 = this.n;
                ByteBuffer byteBuffer3 = this.D;
                int i2 = this.C;
                MediaCodec.BufferInfo bufferInfo3 = this.j;
                a2 = a(j, j2, mediaCodec2, byteBuffer3, i2, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.E);
            } catch (IllegalStateException unused2) {
                K();
                if (this.L) {
                    A();
                }
                return false;
            }
        }
        if (!a2) {
            return false;
        }
        c(this.j.presentationTimeUs);
        H();
        return true;
    }

    private static boolean c(String str) {
        return y.f7847a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str));
    }

    @Override // com.opos.exoplayer.core.t
    public void a(long j, long j2) {
        if (this.L) {
            w();
            return;
        }
        if (this.k == null) {
            this.g.a();
            int a2 = a(this.h, this.g, true);
            if (a2 != -5) {
                if (a2 == -4) {
                    com.opos.exoplayer.core.i.a.b(this.g.c());
                    this.K = true;
                    K();
                    return;
                }
                return;
            }
            b(this.h.f7850a);
        }
        x();
        if (this.n != null) {
            x.a("drainAndFeed");
            while (b(j, j2)) {
            }
            while (v()) {
            }
            x.a();
        } else {
            this.f7705a.d += b(j);
            this.g.a();
            int a3 = a(this.h, this.g, false);
            if (a3 == -5) {
                b(this.h.f7850a);
            } else if (a3 == -4) {
                com.opos.exoplayer.core.i.a.b(this.g.c());
                this.K = true;
                K();
            }
        }
        this.f7705a.a();
    }

    private static boolean b(String str, Format format) {
        return y.f7847a <= 18 && format.r == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    @Override // com.opos.exoplayer.core.a
    public void a(long j, boolean z) {
        this.K = false;
        this.L = false;
        if (this.n != null) {
            B();
        }
    }

    private boolean b(boolean z) {
        com.opos.exoplayer.core.drm.a<com.opos.exoplayer.core.drm.d> aVar = this.l;
        if (aVar == null || (!z && this.e)) {
            return false;
        }
        int a2 = aVar.a();
        if (a2 != 1) {
            return a2 != 4;
        }
        String a3 = y.a(this.l.b());
        h a4 = h.a(this.l.b(), r());
        a4.a(a3);
        throw a4;
    }

    public void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
    }

    @TargetApi(23)
    private static void a(MediaFormat mediaFormat) {
        mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
    }

    public void a(e eVar) {
    }

    private void a(a aVar) {
        String a2 = y.a(aVar);
        h a3 = h.a(aVar, r());
        a3.a(a2);
        throw a3;
    }

    public void a(String str, long j, long j2) {
    }

    @Override // com.opos.exoplayer.core.a
    public void a(boolean z) {
        this.f7705a = new com.opos.exoplayer.core.b.d();
    }

    public boolean a(MediaCodec mediaCodec, boolean z, Format format, Format format2) {
        return false;
    }

    public boolean a(com.opos.exoplayer.core.d.a aVar) {
        return true;
    }

    private static boolean a(String str) {
        int i = y.f7847a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && y.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    private static boolean a(String str, Format format) {
        return y.f7847a < 21 && format.h.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }
}
