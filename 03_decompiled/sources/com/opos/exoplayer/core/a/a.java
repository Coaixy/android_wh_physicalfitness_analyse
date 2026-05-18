package com.opos.exoplayer.core.a;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.p;
import com.uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f7564a = {1, 2, 3, 6};
    private static final int[] b = {OpusUtil.SAMPLE_RATE, 44100, LogType.UNEXP_KNOWN_REASON};
    private static final int[] c = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500, 448, 512, 576, 640};
    private static final int[] f = {69, 87, 104, 121, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 174, 208, 243, 278, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 417, 487, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: com.opos.exoplayer.core.a.a$a, reason: collision with other inner class name */
    public static final class C0874a {

        /* renamed from: a, reason: collision with root package name */
        public final String f7565a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        private C0874a(String str, int i, int i2, int i3, int i4, int i5) {
            this.f7565a = str;
            this.b = i;
            this.d = i2;
            this.c = i3;
            this.e = i4;
            this.f = i5;
        }
    }

    public static int a() {
        return 1536;
    }

    public static int b(ByteBuffer byteBuffer) {
        if (byteBuffer.getInt(byteBuffer.position() + 4) != -1167101192) {
            return 0;
        }
        return 40 << (byteBuffer.get(byteBuffer.position() + 8) & 7);
    }

    private static int a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    public static int b(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && bArr[7] == -70) {
            return 40 << (bArr[8] & 7);
        }
        return 0;
    }

    public static int a(ByteBuffer byteBuffer) {
        return (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? f7564a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
    }

    public static Format b(p pVar, String str, String str2, DrmInitData drmInitData) {
        pVar.d(2);
        int i = b[(pVar.g() & 192) >> 6];
        int g = pVar.g();
        int i2 = d[(g & 14) >> 1];
        if ((g & 1) != 0) {
            i2++;
        }
        if (((pVar.g() & 30) >> 1) > 0 && (2 & pVar.g()) != 0) {
            i2 += 2;
        }
        return Format.a(str, (pVar.b() <= 0 || (pVar.g() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC, null, -1, -1, i2, i, null, drmInitData, 0, str2);
    }

    public static int a(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        byte b2 = bArr[4];
        return a((b2 & 192) >> 6, b2 & Utf8.REPLACEMENT_BYTE);
    }

    public static Format a(p pVar, String str, String str2, DrmInitData drmInitData) {
        int i = b[(pVar.g() & 192) >> 6];
        int g = pVar.g();
        int i2 = d[(g & 56) >> 3];
        if ((g & 4) != 0) {
            i2++;
        }
        return Format.a(str, MimeTypes.AUDIO_AC3, null, -1, -1, i2, i, null, drmInitData, 0, str2);
    }

    public static C0874a a(com.opos.exoplayer.core.i.o oVar) {
        int a2;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int c2;
        int i5;
        int i6;
        int b2 = oVar.b();
        oVar.b(40);
        boolean z = oVar.c(5) == 16;
        oVar.a(b2);
        if (z) {
            oVar.b(16);
            i3 = oVar.c(2);
            oVar.b(3);
            a2 = (oVar.c(11) + 1) * 2;
            int c3 = oVar.c(2);
            if (c3 == 3) {
                i5 = 6;
                i = c[oVar.c(2)];
                c2 = 3;
            } else {
                c2 = oVar.c(2);
                i5 = f7564a[c2];
                i = b[c3];
            }
            i4 = i5 * 256;
            int c4 = oVar.c(3);
            boolean e2 = oVar.e();
            i2 = d[c4] + (e2 ? 1 : 0);
            oVar.b(10);
            if (oVar.e()) {
                oVar.b(8);
            }
            if (c4 == 0) {
                oVar.b(5);
                if (oVar.e()) {
                    oVar.b(8);
                }
            }
            if (i3 == 1 && oVar.e()) {
                oVar.b(16);
            }
            if (oVar.e()) {
                if (c4 > 2) {
                    oVar.b(2);
                }
                if ((c4 & 1) != 0 && c4 > 2) {
                    oVar.b(6);
                }
                if ((c4 & 4) != 0) {
                    oVar.b(6);
                }
                if (e2 && oVar.e()) {
                    oVar.b(5);
                }
                if (i3 == 0) {
                    if (oVar.e()) {
                        oVar.b(6);
                    }
                    if (c4 == 0 && oVar.e()) {
                        oVar.b(6);
                    }
                    if (oVar.e()) {
                        oVar.b(6);
                    }
                    int c5 = oVar.c(2);
                    if (c5 == 1) {
                        oVar.b(5);
                    } else if (c5 == 2) {
                        oVar.b(12);
                    } else if (c5 == 3) {
                        int c6 = oVar.c(5);
                        if (oVar.e()) {
                            oVar.b(5);
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                oVar.b(4);
                            }
                            if (oVar.e()) {
                                if (oVar.e()) {
                                    oVar.b(4);
                                }
                                if (oVar.e()) {
                                    oVar.b(4);
                                }
                            }
                        }
                        if (oVar.e()) {
                            oVar.b(5);
                            if (oVar.e()) {
                                oVar.b(7);
                                if (oVar.e()) {
                                    oVar.b(8);
                                }
                            }
                        }
                        oVar.b((c6 + 2) * 8);
                        oVar.f();
                    }
                    if (c4 < 2) {
                        if (oVar.e()) {
                            oVar.b(14);
                        }
                        if (c4 == 0 && oVar.e()) {
                            oVar.b(14);
                        }
                    }
                    if (oVar.e()) {
                        if (c2 == 0) {
                            oVar.b(5);
                        } else {
                            for (int i7 = 0; i7 < i5; i7++) {
                                if (oVar.e()) {
                                    oVar.b(5);
                                }
                            }
                        }
                    }
                }
            }
            if (oVar.e()) {
                oVar.b(5);
                if (c4 == 2) {
                    oVar.b(4);
                }
                if (c4 >= 6) {
                    oVar.b(2);
                }
                if (oVar.e()) {
                    oVar.b(8);
                }
                if (c4 == 0 && oVar.e()) {
                    oVar.b(8);
                }
                i6 = 3;
                if (c3 < 3) {
                    oVar.d();
                }
            } else {
                i6 = 3;
            }
            if (i3 == 0 && c2 != i6) {
                oVar.d();
            }
            if (i3 == 2 && (c2 == i6 || oVar.e())) {
                oVar.b(6);
            }
            str = (oVar.e() && oVar.c(6) == 1 && oVar.c(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
        } else {
            oVar.b(32);
            int c7 = oVar.c(2);
            a2 = a(c7, oVar.c(6));
            oVar.b(8);
            int c8 = oVar.c(3);
            if ((c8 & 1) != 0 && c8 != 1) {
                oVar.b(2);
            }
            if ((c8 & 4) != 0) {
                oVar.b(2);
            }
            if (c8 == 2) {
                oVar.b(2);
            }
            i = b[c7];
            i2 = d[c8] + (oVar.e() ? 1 : 0);
            i3 = -1;
            str = MimeTypes.AUDIO_AC3;
            i4 = 1536;
        }
        return new C0874a(str, i3, i2, i, a2, i4);
    }
}
