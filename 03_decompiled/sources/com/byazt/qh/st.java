package com.byazt.qh;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final byte[] st = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] ix = {97, 99, 84, 76};

    public static boolean st(byte[] bArr) {
        try {
        } catch (Throwable th) {
            ax.st(th);
        }
        if (!st(bArr, st)) {
            return false;
        }
        int i = 8;
        while (i >= 0) {
            if (i + 12 > bArr.length) {
                break;
            }
            int st2 = st(bArr, i);
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i + 4, bArr2, 0, 4);
            int i2 = i + 8;
            if (Arrays.equals(bArr2, ix)) {
                return true;
            }
            i = i2 + st2 + 4;
        }
        return false;
    }

    private static boolean st(byte[] bArr, byte[] bArr2) {
        if (bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private static int st(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
