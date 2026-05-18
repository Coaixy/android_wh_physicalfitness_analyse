package com.opos.exoplayer.core.f.a;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.opos.exoplayer.core.f.h;
import com.opos.exoplayer.core.f.i;
import com.opos.exoplayer.core.i.o;
import com.opos.exoplayer.core.i.p;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.text.Typography;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends e {

    /* renamed from: a, reason: collision with root package name */
    private final p f7746a = new p();
    private final o b = new o();
    private final int c;
    private final a[] d;
    private a e;
    private List<com.opos.exoplayer.core.f.b> f;
    private List<com.opos.exoplayer.core.f.b> g;
    private C0896b h;
    private int i;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f7747a = a(2, 2, 2, 0);
        public static final int b;
        public static final int c;
        private static final int[] d;
        private static final int[] e;
        private static final int[] f;
        private static final boolean[] g;
        private static final int[] h;
        private static final int[] i;
        private static final int[] j;
        private static final int[] k;
        private int A;
        private int B;
        private int C;
        private int D;
        private int E;
        private int F;
        private int G;
        private final List<SpannableString> l = new LinkedList();
        private final SpannableStringBuilder m = new SpannableStringBuilder();
        private boolean n;
        private boolean o;
        private int p;
        private boolean q;
        private int r;
        private int s;
        private int t;
        private int u;
        private boolean v;
        private int w;
        private int x;
        private int y;
        private int z;

        static {
            int a2 = a(0, 0, 0, 0);
            b = a2;
            int a3 = a(0, 0, 0, 3);
            c = a3;
            d = new int[]{0, 0, 0, 0, 0, 2, 0};
            e = new int[]{0, 0, 0, 0, 0, 0, 2};
            f = new int[]{3, 3, 3, 3, 3, 3, 1};
            g = new boolean[]{false, false, false, true, true, true, false};
            h = new int[]{a2, a3, a2, a2, a3, a2, a2};
            i = new int[]{0, 1, 2, 3, 4, 3, 4};
            j = new int[]{0, 0, 0, 0, 0, 3, 3};
            k = new int[]{a2, a2, a2, a2, a2, a3, a3};
        }

        public a() {
            b();
        }

        public static int a(int i2, int i3, int i4) {
            return a(i2, i3, i4, 0);
        }

        public void b() {
            c();
            this.n = false;
            this.o = false;
            this.p = 4;
            this.q = false;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 15;
            this.v = true;
            this.w = 0;
            this.x = 0;
            this.y = 0;
            int i2 = b;
            this.z = i2;
            this.D = f7747a;
            this.F = i2;
        }

        public void c() {
            this.l.clear();
            this.m.clear();
            this.A = -1;
            this.B = -1;
            this.C = -1;
            this.E = -1;
            this.G = 0;
        }

        public boolean d() {
            return this.n;
        }

        public boolean e() {
            return this.o;
        }

        public void f() {
            int length = this.m.length();
            if (length > 0) {
                this.m.delete(length - 1, length);
            }
        }

        public SpannableString g() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.m);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.A != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.A, length, 33);
                }
                if (this.B != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.B, length, 33);
                }
                if (this.C != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.D), this.C, length, 33);
                }
                if (this.E != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.F), this.E, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.opos.exoplayer.core.f.a.d h() {
            /*
                Method dump skipped, instructions count: 186
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.f.a.b.a.h():com.opos.exoplayer.core.f.a.d");
        }

        public static int a(int i2, int i3, int i4, int i5) {
            com.opos.exoplayer.core.i.a.a(i2, 0, 4);
            com.opos.exoplayer.core.i.a.a(i3, 0, 4);
            com.opos.exoplayer.core.i.a.a(i4, 0, 4);
            com.opos.exoplayer.core.i.a.a(i5, 0, 4);
            return Color.argb(i5 != 2 ? i5 != 3 ? 255 : 0 : 127, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0, i4 > 1 ? 255 : 0);
        }

        public void b(int i2, int i3, int i4) {
            int i5;
            int i6;
            if (this.C != -1 && (i6 = this.D) != i2) {
                this.m.setSpan(new ForegroundColorSpan(i6), this.C, this.m.length(), 33);
            }
            if (i2 != f7747a) {
                this.C = this.m.length();
                this.D = i2;
            }
            if (this.E != -1 && (i5 = this.F) != i3) {
                this.m.setSpan(new BackgroundColorSpan(i5), this.E, this.m.length(), 33);
            }
            if (i3 != b) {
                this.E = this.m.length();
                this.F = i3;
            }
        }

        public void a(char c2) {
            if (c2 != '\n') {
                this.m.append(c2);
                return;
            }
            this.l.add(g());
            this.m.clear();
            if (this.A != -1) {
                this.A = 0;
            }
            if (this.B != -1) {
                this.B = 0;
            }
            if (this.C != -1) {
                this.C = 0;
            }
            if (this.E != -1) {
                this.E = 0;
            }
            while (true) {
                if ((!this.v || this.l.size() < this.u) && this.l.size() < 15) {
                    return;
                } else {
                    this.l.remove(0);
                }
            }
        }

        public void a(int i2, int i3) {
            if (this.G != i2) {
                a('\n');
            }
            this.G = i2;
        }

        public void a(int i2, int i3, int i4, boolean z, boolean z2, int i5, int i6) {
            if (this.A != -1) {
                if (!z) {
                    this.m.setSpan(new StyleSpan(2), this.A, this.m.length(), 33);
                    this.A = -1;
                }
            } else if (z) {
                this.A = this.m.length();
            }
            if (this.B == -1) {
                if (z2) {
                    this.B = this.m.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.m.setSpan(new UnderlineSpan(), this.B, this.m.length(), 33);
                this.B = -1;
            }
        }

        public void a(int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
            this.z = i2;
            this.w = i7;
        }

        public void a(boolean z) {
            this.o = z;
        }

        public void a(boolean z, boolean z2, boolean z3, int i2, boolean z4, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.n = true;
            this.o = z;
            this.v = z2;
            this.p = i2;
            this.q = z4;
            this.r = i3;
            this.s = i4;
            this.t = i7;
            int i10 = i5 + 1;
            if (this.u != i10) {
                this.u = i10;
                while (true) {
                    if ((!z2 || this.l.size() < this.u) && this.l.size() < 15) {
                        break;
                    } else {
                        this.l.remove(0);
                    }
                }
            }
            if (i8 != 0 && this.x != i8) {
                this.x = i8;
                int i11 = i8 - 1;
                a(h[i11], c, g[i11], 0, e[i11], f[i11], d[i11]);
            }
            if (i9 == 0 || this.y == i9) {
                return;
            }
            this.y = i9;
            int i12 = i9 - 1;
            a(0, 1, 1, false, false, j[i12], i[i12]);
            b(f7747a, k[i12], b);
        }

        public boolean a() {
            return !d() || (this.l.isEmpty() && this.m.length() == 0);
        }
    }

    /* renamed from: com.opos.exoplayer.core.f.a.b$b, reason: collision with other inner class name */
    public static final class C0896b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7748a;
        public final int b;
        public final byte[] c;
        int d = 0;

        public C0896b(int i, int i2) {
            this.f7748a = i;
            this.b = i2;
            this.c = new byte[(i2 * 2) - 1];
        }
    }

    public b(int i) {
        this.c = i == -1 ? 1 : i;
        this.d = new a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.d[i2] = new a();
        }
        this.e = this.d[0];
        p();
    }

    private void a(int i) {
        o oVar;
        if (i != 0) {
            if (i == 3) {
                this.f = o();
            }
            int i2 = 8;
            if (i == 8) {
                this.e.f();
                return;
            }
            switch (i) {
                case 12:
                    p();
                    break;
                case 13:
                    this.e.a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        com.opos.cmn.an.f.a.c("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        oVar = this.b;
                    } else if (i < 24 || i > 31) {
                        com.opos.cmn.an.f.a.c("Cea708Decoder", "Invalid C0 command: " + i);
                        break;
                    } else {
                        com.opos.cmn.an.f.a.c("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        oVar = this.b;
                        i2 = 16;
                    }
                    oVar.b(i2);
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void b(int i) {
        a aVar;
        o oVar;
        int i2 = 16;
        int i3 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
            case 134:
            case 135:
                int i4 = i - 128;
                if (this.i != i4) {
                    this.i = i4;
                    aVar = this.d[i4];
                    this.e = aVar;
                    break;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                while (i3 <= 8) {
                    if (this.b.e()) {
                        this.d[8 - i3].c();
                    }
                    i3++;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.b.e()) {
                        this.d[8 - i5].a(true);
                    }
                }
                break;
            case 138:
                while (i3 <= 8) {
                    if (this.b.e()) {
                        this.d[8 - i3].a(false);
                    }
                    i3++;
                }
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.b.e()) {
                        this.d[8 - i6].a(!r0.e());
                    }
                }
                break;
            case 140:
                while (i3 <= 8) {
                    if (this.b.e()) {
                        this.d[8 - i3].b();
                    }
                    i3++;
                }
                break;
            case 141:
                this.b.b(8);
                break;
            case 142:
                break;
            case 143:
                p();
                break;
            case 144:
                if (this.e.d()) {
                    k();
                    break;
                }
                oVar = this.b;
                oVar.b(i2);
                break;
            case 145:
                if (this.e.d()) {
                    l();
                    break;
                } else {
                    oVar = this.b;
                    i2 = 24;
                    oVar.b(i2);
                    break;
                }
            case 146:
                if (this.e.d()) {
                    m();
                    break;
                }
                oVar = this.b;
                oVar.b(i2);
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                com.opos.cmn.an.f.a.c("Cea708Decoder", "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.e.d()) {
                    n();
                    break;
                } else {
                    oVar = this.b;
                    i2 = 32;
                    oVar.b(i2);
                    break;
                }
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i7 = i - 152;
                i(i7);
                if (this.i != i7) {
                    this.i = i7;
                    aVar = this.d[i7];
                    this.e = aVar;
                    break;
                }
                break;
        }
    }

    private void e(int i) {
        if (i == 127) {
            this.e.a((char) 9835);
        } else {
            this.e.a((char) (i & 255));
        }
    }

    private void i() {
        if (this.h == null) {
            return;
        }
        j();
        this.h = null;
    }

    private void j() {
        StringBuilder sb;
        String str;
        C0896b c0896b = this.h;
        int i = c0896b.d;
        if (i != (c0896b.b * 2) - 1) {
            com.opos.cmn.an.f.a.c("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.h.b * 2) - 1) + ", but current index is " + this.h.d + " (sequence number " + this.h.f7748a + "); ignoring packet");
            return;
        }
        this.b.a(c0896b.c, i);
        int c = this.b.c(3);
        int c2 = this.b.c(5);
        if (c == 7) {
            this.b.b(2);
            c += this.b.c(6);
        }
        if (c2 == 0) {
            if (c != 0) {
                com.opos.cmn.an.f.a.c("Cea708Decoder", "serviceNumber is non-zero (" + c + ") when blockSize is 0");
                return;
            }
            return;
        }
        if (c != this.c) {
            return;
        }
        boolean z = false;
        while (this.b.a() > 0) {
            int c3 = this.b.c(8);
            if (c3 == 16) {
                c3 = this.b.c(8);
                if (c3 <= 31) {
                    c(c3);
                } else {
                    if (c3 <= 127) {
                        g(c3);
                    } else if (c3 <= 159) {
                        d(c3);
                    } else if (c3 <= 255) {
                        h(c3);
                    } else {
                        sb = new StringBuilder();
                        str = "Invalid extended command: ";
                        sb.append(str);
                        sb.append(c3);
                        com.opos.cmn.an.f.a.c("Cea708Decoder", sb.toString());
                    }
                    z = true;
                }
            } else if (c3 <= 31) {
                a(c3);
            } else {
                if (c3 <= 127) {
                    e(c3);
                } else if (c3 <= 159) {
                    b(c3);
                } else if (c3 <= 255) {
                    f(c3);
                } else {
                    sb = new StringBuilder();
                    str = "Invalid base command: ";
                    sb.append(str);
                    sb.append(c3);
                    com.opos.cmn.an.f.a.c("Cea708Decoder", sb.toString());
                }
                z = true;
            }
        }
        if (z) {
            this.f = o();
        }
    }

    private void k() {
        this.e.a(this.b.c(4), this.b.c(2), this.b.c(2), this.b.e(), this.b.e(), this.b.c(3), this.b.c(3));
    }

    private void l() {
        int a2 = a.a(this.b.c(2), this.b.c(2), this.b.c(2), this.b.c(2));
        int a3 = a.a(this.b.c(2), this.b.c(2), this.b.c(2), this.b.c(2));
        this.b.b(2);
        this.e.b(a2, a3, a.a(this.b.c(2), this.b.c(2), this.b.c(2)));
    }

    private void m() {
        this.b.b(4);
        int c = this.b.c(4);
        this.b.b(2);
        this.e.a(c, this.b.c(6));
    }

    private void n() {
        int a2 = a.a(this.b.c(2), this.b.c(2), this.b.c(2), this.b.c(2));
        int c = this.b.c(2);
        int a3 = a.a(this.b.c(2), this.b.c(2), this.b.c(2));
        if (this.b.e()) {
            c |= 4;
        }
        boolean e = this.b.e();
        int c2 = this.b.c(2);
        int c3 = this.b.c(2);
        int c4 = this.b.c(2);
        this.b.b(8);
        this.e.a(a2, a3, e, c, c2, c3, c4);
    }

    private List<com.opos.exoplayer.core.f.b> o() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.d[i].a() && this.d[i].e()) {
                arrayList.add(this.d[i].h());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    private void p() {
        for (int i = 0; i < 8; i++) {
            this.d[i].b();
        }
    }

    @Override // com.opos.exoplayer.core.f.a.e, com.opos.exoplayer.core.b.c
    public void c() {
        super.c();
        this.f = null;
        this.g = null;
        this.i = 0;
        this.e = this.d[0];
        p();
        this.h = null;
    }

    @Override // com.opos.exoplayer.core.f.a.e, com.opos.exoplayer.core.b.c
    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.opos.exoplayer.core.f.a.e
    public com.opos.exoplayer.core.f.d f() {
        List<com.opos.exoplayer.core.f.b> list = this.f;
        this.g = list;
        return new f(list);
    }

    @Override // com.opos.exoplayer.core.f.a.e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ i b() {
        return super.b();
    }

    @Override // com.opos.exoplayer.core.f.a.e
    /* renamed from: h */
    public /* bridge */ /* synthetic */ h a() {
        return super.a();
    }

    private void c(int i) {
        o oVar;
        int i2;
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            oVar = this.b;
            i2 = 8;
        } else if (i <= 23) {
            oVar = this.b;
            i2 = 16;
        } else {
            if (i > 31) {
                return;
            }
            oVar = this.b;
            i2 = 24;
        }
        oVar.b(i2);
    }

    private void d(int i) {
        o oVar;
        int i2;
        if (i <= 135) {
            oVar = this.b;
            i2 = 32;
        } else {
            if (i > 143) {
                if (i <= 159) {
                    this.b.b(2);
                    this.b.b(this.b.c(6) * 8);
                    return;
                }
                return;
            }
            oVar = this.b;
            i2 = 40;
        }
        oVar.b(i2);
    }

    private void f(int i) {
        this.e.a((char) (i & 255));
    }

    private void g(int i) {
        a aVar;
        char c = ' ';
        if (i == 32) {
            aVar = this.e;
        } else if (i == 33) {
            aVar = this.e;
            c = Typography.nbsp;
        } else if (i == 37) {
            aVar = this.e;
            c = Typography.ellipsis;
        } else if (i == 42) {
            aVar = this.e;
            c = 352;
        } else if (i == 44) {
            aVar = this.e;
            c = 338;
        } else if (i == 63) {
            aVar = this.e;
            c = 376;
        } else if (i == 57) {
            aVar = this.e;
            c = Typography.tm;
        } else if (i == 58) {
            aVar = this.e;
            c = 353;
        } else if (i == 60) {
            aVar = this.e;
            c = 339;
        } else if (i != 61) {
            switch (i) {
                case 48:
                    aVar = this.e;
                    c = 9608;
                    break;
                case 49:
                    aVar = this.e;
                    c = Typography.leftSingleQuote;
                    break;
                case 50:
                    aVar = this.e;
                    c = Typography.rightSingleQuote;
                    break;
                case 51:
                    aVar = this.e;
                    c = Typography.leftDoubleQuote;
                    break;
                case 52:
                    aVar = this.e;
                    c = Typography.rightDoubleQuote;
                    break;
                case 53:
                    aVar = this.e;
                    c = Typography.bullet;
                    break;
                default:
                    switch (i) {
                        case 118:
                            aVar = this.e;
                            c = 8539;
                            break;
                        case AdEventType.AD_MINI_APP /* 119 */:
                            aVar = this.e;
                            c = 8540;
                            break;
                        case 120:
                            aVar = this.e;
                            c = 8541;
                            break;
                        case 121:
                            aVar = this.e;
                            c = 8542;
                            break;
                        case 122:
                            aVar = this.e;
                            c = 9474;
                            break;
                        case TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED /* 123 */:
                            aVar = this.e;
                            c = 9488;
                            break;
                        case TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY /* 124 */:
                            aVar = this.e;
                            c = 9492;
                            break;
                        case TbsListener.ErrorCode.DOWNLOAD_THROWABLE /* 125 */:
                            aVar = this.e;
                            c = 9472;
                            break;
                        case 126:
                            aVar = this.e;
                            c = 9496;
                            break;
                        case 127:
                            aVar = this.e;
                            c = 9484;
                            break;
                        default:
                            com.opos.cmn.an.f.a.c("Cea708Decoder", "Invalid G2 character: " + i);
                            return;
                    }
            }
        } else {
            aVar = this.e;
            c = 8480;
        }
        aVar.a(c);
    }

    private void h(int i) {
        a aVar;
        char c;
        if (i == 160) {
            aVar = this.e;
            c = 13252;
        } else {
            com.opos.cmn.an.f.a.c("Cea708Decoder", "Invalid G3 character: " + i);
            aVar = this.e;
            c = '_';
        }
        aVar.a(c);
    }

    private void i(int i) {
        a aVar = this.d[i];
        this.b.b(2);
        boolean e = this.b.e();
        boolean e2 = this.b.e();
        boolean e3 = this.b.e();
        int c = this.b.c(3);
        boolean e4 = this.b.e();
        int c2 = this.b.c(7);
        int c3 = this.b.c(8);
        int c4 = this.b.c(4);
        int c5 = this.b.c(4);
        this.b.b(2);
        int c6 = this.b.c(6);
        this.b.b(2);
        aVar.a(e, e2, e3, c, e4, c2, c3, c5, c6, c4, this.b.c(3), this.b.c(3));
    }

    @Override // com.opos.exoplayer.core.f.a.e, com.opos.exoplayer.core.f.e
    public /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // com.opos.exoplayer.core.f.a.e
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void a(h hVar) {
        super.a(hVar);
    }

    @Override // com.opos.exoplayer.core.f.a.e
    public boolean e() {
        return this.f != this.g;
    }

    @Override // com.opos.exoplayer.core.f.a.e
    public void a(h hVar) {
        this.f7746a.a(hVar.b.array(), hVar.b.limit());
        while (this.f7746a.b() >= 3) {
            int g = this.f7746a.g();
            int i = g & 3;
            boolean z = (g & 4) == 4;
            byte g2 = (byte) this.f7746a.g();
            byte g3 = (byte) this.f7746a.g();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        i();
                        int i2 = (g2 & 192) >> 6;
                        int i3 = g2 & Utf8.REPLACEMENT_BYTE;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        C0896b c0896b = new C0896b(i2, i3);
                        this.h = c0896b;
                        byte[] bArr = c0896b.c;
                        int i4 = c0896b.d;
                        c0896b.d = i4 + 1;
                        bArr[i4] = g3;
                    } else {
                        com.opos.exoplayer.core.i.a.a(i == 2);
                        C0896b c0896b2 = this.h;
                        if (c0896b2 == null) {
                            com.opos.cmn.an.f.a.d("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0896b2.c;
                            int i5 = c0896b2.d;
                            bArr2[i5] = g2;
                            c0896b2.d = i5 + 2;
                            bArr2[i5 + 1] = g3;
                        }
                    }
                    C0896b c0896b3 = this.h;
                    if (c0896b3.d == (c0896b3.b * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }
}
