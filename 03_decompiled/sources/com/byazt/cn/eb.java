package com.byazt.cn;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class eb {
    public static final com.byazt.iq.re st = com.byazt.iq.re.st("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] k = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] ix = new String[64];
    public static final String[] l = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = l;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = com.byazt.jj.l.st("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = ix;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 = 0; i3 <= 0; i3++) {
            int i4 = iArr[i3];
            String[] strArr3 = ix;
            strArr3[i4 | 8] = strArr3[i4] + "|PADDED";
        }
        String[] strArr4 = ix;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 <= 0; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = ix;
                int i9 = i8 | i6;
                strArr5[i9] = strArr5[i8] + '|' + strArr5[i6];
                strArr5[i9 | 8] = strArr5[i8] + '|' + strArr5[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr6 = ix;
            if (i >= strArr6.length) {
                return;
            }
            if (strArr6[i] == null) {
                strArr6[i] = l[i];
            }
            i++;
        }
    }

    private eb() {
    }

    public static IOException ix(String str, Object... objArr) throws IOException {
        throw new IOException(com.byazt.jj.l.st(str, objArr));
    }

    public static IllegalArgumentException st(String str, Object... objArr) {
        throw new IllegalArgumentException(com.byazt.jj.l.st(str, objArr));
    }

    public static String st(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = k;
        return com.byazt.jj.l.st("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), b < strArr.length ? strArr[b] : com.byazt.jj.l.st("0x%02x", Byte.valueOf(b)), st(b, b2));
    }

    public static String st(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (b != 2 && b != 3) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : l[b2];
            }
            if (b != 7 && b != 8) {
                String[] strArr = ix;
                String str = b2 < strArr.length ? strArr[b2] : l[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return l[b2];
    }
}
