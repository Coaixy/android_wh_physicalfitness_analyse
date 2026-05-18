package com.opos.exoplayer.core.f.a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.opos.exoplayer.core.f.h;
import com.opos.exoplayer.core.f.i;
import com.opos.exoplayer.core.i.p;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.q;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends e {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f7743a = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] b = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] c = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int[] d = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 93, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, AdEventType.AD_INIT_FAIL, 116, 117, 118, AdEventType.AD_MINI_APP, 120, 121, 122, 231, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT, 209, 241, 9632};
    private static final int[] e = {174, 176, 189, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 8482, 162, 163, 9834, 224, 32, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, TbsListener.ErrorCode.TPATCH_FAIL, 244, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR};
    private static final int[] f = {193, 201, 211, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 220, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, AVMDLDataLoader.KeyIsLoaderFactoryP2PLevel, 161, 42, 39, q.a.D, 169, 8480, 8226, 8220, 8221, 192, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 199, 200, 202, 203, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 206, 207, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 212, TbsListener.ErrorCode.INCR_UPDATE_FAIL, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, TbsListener.ErrorCode.RENAME_EXCEPTION, 171, 187};
    private static final int[] g = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 205, 204, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 210, 242, 213, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, TbsListener.ErrorCode.DOWNLOAD_THROWABLE, 92, 94, 95, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 126, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 214, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, 223, 165, 164, 9474, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 216, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 9484, 9488, 9492, 9496};
    private final int i;
    private final int j;
    private List<com.opos.exoplayer.core.f.b> m;
    private List<com.opos.exoplayer.core.f.b> n;
    private int o;
    private int p;
    private boolean q;
    private byte r;
    private byte s;
    private final p h = new p();
    private final ArrayList<C0894a> k = new ArrayList<>();
    private C0894a l = new C0894a(0, 4);

    /* renamed from: com.opos.exoplayer.core.f.a.a$a, reason: collision with other inner class name */
    public static class C0894a {

        /* renamed from: a, reason: collision with root package name */
        private final List<CharacterStyle> f7744a = new ArrayList();
        private final List<C0895a> b = new ArrayList();
        private final List<SpannableString> c = new ArrayList();
        private final SpannableStringBuilder d = new SpannableStringBuilder();
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;

        /* renamed from: com.opos.exoplayer.core.f.a.a$a$a, reason: collision with other inner class name */
        public static class C0895a {

            /* renamed from: a, reason: collision with root package name */
            public final CharacterStyle f7745a;
            public final int b;
            public final int c;

            public C0895a(CharacterStyle characterStyle, int i, int i2) {
                this.f7745a = characterStyle;
                this.b = i;
                this.c = i2;
            }
        }

        public C0894a(int i, int i2) {
            a(i);
            b(i2);
        }

        public void a(char c) {
            this.d.append(c);
        }

        public void b() {
            int length = this.d.length();
            if (length > 0) {
                this.d.delete(length - 1, length);
            }
        }

        public int c() {
            return this.e;
        }

        public void d() {
            this.c.add(e());
            this.d.clear();
            this.f7744a.clear();
            this.b.clear();
            this.j = -1;
            int min = Math.min(this.i, this.e);
            while (this.c.size() >= min) {
                this.c.remove(0);
            }
        }

        public SpannableString e() {
            int length = this.d.length();
            int i = 0;
            for (int i2 = 0; i2 < this.f7744a.size(); i2++) {
                this.d.setSpan(this.f7744a.get(i2), 0, length, 33);
            }
            while (i < this.b.size()) {
                C0895a c0895a = this.b.get(i);
                int size = this.b.size();
                int i3 = c0895a.c;
                this.d.setSpan(c0895a.f7745a, c0895a.b, i < size - i3 ? this.b.get(i3 + i).b : length, 33);
                i++;
            }
            if (this.j != -1) {
                this.d.setSpan(new UnderlineSpan(), this.j, length, 33);
            }
            return new SpannableString(this.d);
        }

        public com.opos.exoplayer.core.f.b f() {
            int i;
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.c.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.c.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) e());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f + this.g;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (this.h == 2 && (Math.abs(i6) < 3 || length < 0)) {
                f = 0.5f;
                i = 1;
            } else if (this.h != 2 || i6 <= 0) {
                i = 0;
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i = 2;
            }
            if (this.h == 1 || (i2 = this.e) > 7) {
                i2 = this.e - 17;
                i3 = 2;
            } else {
                i3 = 0;
            }
            return new com.opos.exoplayer.core.f.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i2, 1, i3, f, i, Float.MIN_VALUE);
        }

        public String toString() {
            return this.d.toString();
        }

        public void a(int i) {
            this.h = i;
            this.f7744a.clear();
            this.b.clear();
            this.c.clear();
            this.d.clear();
            this.e = 15;
            this.f = 0;
            this.g = 0;
            this.j = -1;
        }

        public void b(int i) {
            this.i = i;
        }

        public void c(int i) {
            this.e = i;
        }

        public void d(int i) {
            this.f = i;
        }

        public void e(int i) {
            this.g = i;
        }

        public void a(CharacterStyle characterStyle) {
            this.f7744a.add(characterStyle);
        }

        public void a(CharacterStyle characterStyle, int i) {
            this.b.add(new C0895a(characterStyle, this.d.length(), i));
        }

        public void a(boolean z) {
            if (z) {
                this.j = this.d.length();
            } else if (this.j != -1) {
                this.d.setSpan(new UnderlineSpan(), this.j, this.d.length(), 33);
                this.j = -1;
            }
        }

        public boolean a() {
            return this.f7744a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.length() == 0;
        }
    }

    public a(String str, int i) {
        this.i = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i == 3 || i == 4) {
            this.j = 2;
        } else {
            this.j = 1;
        }
        a(0);
        j();
    }

    private void a(byte b2) {
        this.l.a((b2 & 1) == 1);
        int i = (b2 >> 1) & 15;
        if (i != 7) {
            this.l.a(new ForegroundColorSpan(c[i]), 1);
        } else {
            this.l.a(new StyleSpan(2), 2);
            this.l.a(new ForegroundColorSpan(-1), 1);
        }
    }

    private void b(byte b2) {
        if (b2 == 32) {
            a(2);
            return;
        }
        if (b2 == 41) {
            a(3);
            return;
        }
        switch (b2) {
            case 37:
                a(1);
                b(2);
                break;
            case 38:
                a(1);
                b(3);
                break;
            case 39:
                a(1);
                b(4);
                break;
            default:
                int i = this.o;
                if (i != 0) {
                    if (b2 == 33) {
                        this.l.b();
                        break;
                    } else if (b2 != 36) {
                        switch (b2) {
                            case 44:
                                this.m = null;
                                if (i != 1 && i != 3) {
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.l.a()) {
                                    this.l.d();
                                    break;
                                }
                                break;
                            case 47:
                                this.m = i();
                                break;
                        }
                        j();
                        break;
                    }
                }
                break;
        }
    }

    private static char c(byte b2) {
        return (char) d[(b2 & Byte.MAX_VALUE) - 32];
    }

    private static char d(byte b2) {
        return (char) e[b2 & 15];
    }

    private static char e(byte b2) {
        return (char) f[b2 & Ascii.US];
    }

    private static char f(byte b2) {
        return (char) g[b2 & Ascii.US];
    }

    private List<com.opos.exoplayer.core.f.b> i() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.k.size(); i++) {
            com.opos.exoplayer.core.f.b f2 = this.k.get(i).f();
            if (f2 != null) {
                arrayList.add(f2);
            }
        }
        return arrayList;
    }

    private void j() {
        this.l.a(this.o);
        this.k.clear();
        this.k.add(this.l);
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

    private void a(int i) {
        int i2 = this.o;
        if (i2 == i) {
            return;
        }
        this.o = i;
        j();
        if (i2 == 3 || i == 1 || i == 0) {
            this.m = null;
        }
    }

    private void b(byte b2, byte b3) {
        int i = f7743a[b2 & 7];
        if ((b3 & 32) != 0) {
            i++;
        }
        if (i != this.l.c()) {
            if (this.o != 1 && !this.l.a()) {
                C0894a c0894a = new C0894a(this.o, this.p);
                this.l = c0894a;
                this.k.add(c0894a);
            }
            this.l.c(i);
        }
        if ((b3 & 1) == 1) {
            this.l.a(new UnderlineSpan());
        }
        int i2 = b3 >> 1;
        int i3 = i2 & 15;
        if (i3 > 7) {
            this.l.d(b[i2 & 7]);
            return;
        }
        C0894a c0894a2 = this.l;
        if (i3 != 7) {
            c0894a2.a(new ForegroundColorSpan(c[i3]));
        } else {
            c0894a2.a(new StyleSpan(2));
            this.l.a(new ForegroundColorSpan(-1));
        }
    }

    private static boolean g(byte b2) {
        return (b2 & 240) == 16;
    }

    @Override // com.opos.exoplayer.core.f.a.e, com.opos.exoplayer.core.b.c
    public void c() {
        super.c();
        this.m = null;
        this.n = null;
        a(0);
        b(4);
        j();
        this.q = false;
        this.r = (byte) 0;
        this.s = (byte) 0;
    }

    @Override // com.opos.exoplayer.core.f.a.e, com.opos.exoplayer.core.b.c
    public void d() {
    }

    @Override // com.opos.exoplayer.core.f.a.e
    public boolean e() {
        return this.m != this.n;
    }

    @Override // com.opos.exoplayer.core.f.a.e
    public com.opos.exoplayer.core.f.d f() {
        List<com.opos.exoplayer.core.f.b> list = this.m;
        this.n = list;
        return new f(list);
    }

    private void b(int i) {
        this.p = i;
        this.l.b(i);
    }

    private static boolean c(byte b2, byte b3) {
        return (b2 & 247) == 17 && (b3 & 240) == 32;
    }

    private static boolean d(byte b2, byte b3) {
        return (b2 & 240) == 16 && (b3 & 192) == 64;
    }

    private static boolean e(byte b2, byte b3) {
        return (b2 & 247) == 23 && b3 >= 33 && b3 <= 35;
    }

    private static boolean f(byte b2, byte b3) {
        return (b2 & 247) == 20 && (b3 & 240) == 32;
    }

    @Override // com.opos.exoplayer.core.f.a.e, com.opos.exoplayer.core.f.e
    public /* bridge */ /* synthetic */ void a(long j) {
        super.a(j);
    }

    @Override // com.opos.exoplayer.core.f.a.e
    public void a(h hVar) {
        int i;
        C0894a c0894a;
        char c2;
        this.h.a(hVar.b.array(), hVar.b.limit());
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int b2 = this.h.b();
            int i2 = this.i;
            if (b2 < i2) {
                break;
            }
            byte g2 = i2 == 2 ? (byte) -4 : (byte) this.h.g();
            byte g3 = (byte) (this.h.g() & 127);
            byte g4 = (byte) (this.h.g() & 127);
            if ((g2 & 6) == 4 && ((i = this.j) != 1 || (g2 & 1) == 0)) {
                if (i != 2 || (g2 & 1) == 1) {
                    if (g3 != 0 || g4 != 0) {
                        if ((g3 & 247) == 17 && (g4 & 240) == 48) {
                            c0894a = this.l;
                            c2 = d(g4);
                        } else if ((g3 & 246) == 18 && (g4 & 224) == 32) {
                            this.l.b();
                            if ((g3 & 1) == 0) {
                                c0894a = this.l;
                                c2 = e(g4);
                            } else {
                                c0894a = this.l;
                                c2 = f(g4);
                            }
                        } else {
                            if ((g3 & 224) == 0) {
                                z2 = a(g3, g4);
                            } else {
                                this.l.a(c(g3));
                                if ((g4 & 224) != 0) {
                                    c0894a = this.l;
                                    c2 = c(g4);
                                }
                            }
                            z = true;
                        }
                        c0894a.a(c2);
                        z = true;
                    }
                }
            }
        }
        if (z) {
            if (!z2) {
                this.q = false;
            }
            int i3 = this.o;
            if (i3 == 1 || i3 == 3) {
                this.m = i();
            }
        }
    }

    @Override // com.opos.exoplayer.core.f.a.e
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void a(h hVar) {
        super.a(hVar);
    }

    private boolean a(byte b2, byte b3) {
        boolean g2 = g(b2);
        if (g2) {
            if (this.q && this.r == b2 && this.s == b3) {
                this.q = false;
                return true;
            }
            this.q = true;
            this.r = b2;
            this.s = b3;
        }
        if (c(b2, b3)) {
            a(b3);
        } else if (d(b2, b3)) {
            b(b2, b3);
        } else if (e(b2, b3)) {
            this.l.e(b3 - 32);
        } else if (f(b2, b3)) {
            b(b3);
        }
        return g2;
    }
}
