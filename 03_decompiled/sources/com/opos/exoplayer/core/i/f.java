package com.opos.exoplayer.core.i;

import android.util.Pair;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.uc.crashsdk.export.LogType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7831a = {0, 0, 0, 1};
    private static final int[] b = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, LogType.UNEXP_KNOWN_REASON, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};
    private static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    private static int a(o oVar) {
        int c2 = oVar.c(5);
        return c2 == 31 ? oVar.c(6) + 32 : c2;
    }

    private static int b(o oVar) {
        int c2 = oVar.c(4);
        if (c2 == 15) {
            return oVar.c(24);
        }
        a.a(c2 < 13);
        return b[c2];
    }

    public static Pair<Integer, Integer> a(o oVar, boolean z) {
        int a2 = a(oVar);
        int b2 = b(oVar);
        int c2 = oVar.c(4);
        if (a2 == 5 || a2 == 29) {
            b2 = b(oVar);
            a2 = a(oVar);
            if (a2 == 22) {
                c2 = oVar.c(4);
            }
        }
        if (z) {
            if (a2 != 6 && a2 != 7 && a2 != 17 && a2 != 1 && a2 != 2 && a2 != 3 && a2 != 4) {
                switch (a2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw new com.opos.exoplayer.core.o("Unsupported audio object type: " + a2);
                }
            }
            a(oVar, a2, c2);
            switch (a2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int c3 = oVar.c(2);
                    if (c3 == 2 || c3 == 3) {
                        throw new com.opos.exoplayer.core.o("Unsupported epConfig: " + c3);
                    }
            }
        }
        int i = c[c2];
        a.a(i != -1);
        return Pair.create(Integer.valueOf(b2), Integer.valueOf(i));
    }

    public static Pair<Integer, Integer> a(byte[] bArr) {
        return a(new o(bArr), false);
    }

    private static void a(o oVar, int i, int i2) {
        oVar.b(1);
        if (oVar.e()) {
            oVar.b(14);
        }
        boolean e = oVar.e();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            oVar.b(3);
        }
        if (e) {
            if (i == 22) {
                oVar.b(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                oVar.b(3);
            }
            oVar.b(1);
        }
    }

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f7831a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }
}
