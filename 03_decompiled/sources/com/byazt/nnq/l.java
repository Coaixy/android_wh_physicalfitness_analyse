package com.byazt.nnq;

import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static final char[] st = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public String eb;
        public int ix;
        public long k;
        public int l;
        public int st;

        private st() {
        }
    }

    private static String ix(File file, int i, long j) throws Exception {
        return st(new com.byazt.nnq.st(file), i, j);
    }

    public static String st(File file) {
        return st(file, 9, 8192L);
    }

    private static long ix(String str) throws RuntimeException {
        return (Long.parseLong(str, 16) - 31) >> 4;
    }

    public static String st(File file, int i, long j) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return ix(file, i, j);
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return "";
    }

    public static int st(String str, File file) {
        return st(str, file, (ix) null);
    }

    public static int st(String str, File file, ix ixVar) {
        int i;
        long j;
        String str2;
        if (str == null || str.length() == 0) {
            return 2;
        }
        try {
            if (ixVar != null) {
                if (ixVar.st() <= 0) {
                    try {
                        ixVar.ix();
                    } catch (Throwable unused) {
                    }
                    return 5;
                }
            } else if (file == null || !file.exists()) {
                return 5;
            }
            try {
                st st2 = st(str);
                if (st2 == null) {
                    i = -1;
                    j = -1;
                } else {
                    if (st2.st > 1) {
                        return 3;
                    }
                    i = st2.l;
                    j = st2.k;
                }
                st stVar = null;
                try {
                    if (ixVar != null) {
                        str2 = st(ixVar, i, j);
                    } else {
                        str2 = ix(file, i, j);
                    }
                } catch (Throwable th) {
                    ax.st(th);
                    str2 = null;
                }
                if (str2 != null && str2.length() != 0) {
                    if (st2 != null && (st2.st != 1 || st2.ix != 1)) {
                        if (st2.eb != null) {
                            try {
                                stVar = st(str2);
                            } catch (Throwable unused2) {
                            }
                            if (stVar != null && st2.l == stVar.l && st2.k == stVar.k && st2.eb.equals(stVar.eb)) {
                                return 0;
                            }
                        }
                    }
                    return str2.equals(str) ? 0 : 1;
                }
                return 6;
            } catch (Throwable unused3) {
                return 4;
            }
        } catch (Throwable unused4) {
            return 99;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:5|6|(6:13|14|(3:16|(1:18)|19)|(1:21)|22|(4:31|33|34|35)(3:26|27|28))|38|14|(0)|(0)|22|(1:24)|31|33|34|35) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:6:0x000d, B:10:0x001a, B:14:0x0030, B:16:0x0043, B:18:0x004f, B:21:0x0067, B:22:0x0072, B:31:0x0084), top: B:5:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:6:0x000d, B:10:0x001a, B:14:0x0030, B:16:0x0043, B:18:0x004f, B:21:0x0067, B:22:0x0072, B:31:0x0084), top: B:5:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String st(com.byazt.nnq.ix r21, int r22, long r23) throws java.lang.Exception {
        /*
            r0 = r22
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)
            if (r1 != 0) goto Ld
            java.lang.String r0 = ""
            return r0
        Ld:
            long r9 = r21.st()     // Catch: java.lang.Throwable -> L2b
            r11 = 0
            r13 = 1
            if (r0 <= 0) goto L2e
            int r2 = (r23 > r11 ? 1 : (r23 == r11 ? 0 : -1))
            if (r2 <= 0) goto L2e
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L2b
            long r2 = r2 * r23
            r4 = 8
            long r4 = r4 * r9
            r6 = 10
            long r4 = r4 / r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L28
            goto L2e
        L28:
            r14 = r23
            goto L30
        L2b:
            r0 = move-exception
            goto La0
        L2e:
            r14 = r9
            r0 = r13
        L30:
            r2 = 8192(0x2000, float:1.148E-41)
            byte[] r7 = new byte[r2]     // Catch: java.lang.Throwable -> L2b
            r5 = 0
            r2 = r21
            r3 = r1
            r4 = r7
            r16 = r7
            r7 = r14
            st(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L2b
            r2 = 2
            if (r0 <= r2) goto L65
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L2b
            long r2 = r2 * r14
            long r2 = r9 - r2
            int r7 = r0 + (-1)
            long r4 = (long) r7     // Catch: java.lang.Throwable -> L2b
            long r17 = r2 / r4
            r8 = r13
        L4d:
            if (r8 >= r7) goto L65
            long r2 = r14 + r17
            long r11 = r11 + r2
            r2 = r21
            r3 = r1
            r4 = r16
            r5 = r11
            r19 = r7
            r20 = r8
            r7 = r14
            st(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L2b
            int r8 = r20 + 1
            r7 = r19
            goto L4d
        L65:
            if (r0 <= r13) goto L72
            long r5 = r9 - r14
            r2 = r21
            r3 = r1
            r4 = r16
            r7 = r14
            st(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L2b
        L72:
            byte[] r1 = r1.digest()     // Catch: java.lang.Throwable -> L2b
            java.lang.String r1 = st(r1)     // Catch: java.lang.Throwable -> L2b
            if (r0 != r13) goto L84
            int r2 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r2 != 0) goto L84
            r21.ix()     // Catch: java.lang.Throwable -> L83
        L83:
            return r1
        L84:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b
            r2.<init>()     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = st(r0, r14)     // Catch: java.lang.Throwable -> L2b
            r2.append(r0)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = ";"
            r2.append(r0)     // Catch: java.lang.Throwable -> L2b
            r2.append(r1)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L2b
            r21.ix()     // Catch: java.lang.Throwable -> L9f
        L9f:
            return r0
        La0:
            r21.ix()     // Catch: java.lang.Throwable -> La3
        La3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.nnq.l.st(com.byazt.nnq.ix, int, long):java.lang.String");
    }

    private static void st(ix ixVar, MessageDigest messageDigest, byte[] bArr, long j, long j2) throws IOException {
        ixVar.st(j, j2);
        long j3 = 0;
        while (j3 < j2) {
            int st2 = ixVar.st(bArr, 0, (int) Math.min(j2 - j3, bArr.length));
            if (st2 > 0) {
                messageDigest.update(bArr, 0, st2);
                j3 += st2;
            } else {
                throw new IOException("updateSample unexpected readCount <= 0, readCount = " + st2 + ", readTotalCount = " + j3 + ", sampleSize = " + j2);
            }
        }
    }

    private static String st(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length * 2;
            char[] cArr = new char[length];
            int i = 0;
            for (byte b : bArr) {
                int i2 = i + 1;
                char[] cArr2 = st;
                cArr[i] = cArr2[(b & 255) >> 4];
                i += 2;
                cArr[i2] = cArr2[b & 15];
            }
            return new String(cArr, 0, length);
        }
        throw new NullPointerException("bytes is null");
    }

    private static String st(int i, long j) {
        return "ttmd5:1:1:" + st(i) + "g" + st(j);
    }

    private static st st(String str) throws Exception {
        if (!str.startsWith("ttmd5:")) {
            return null;
        }
        String[] split = str.split(";");
        String[] split2 = split[0].split(":");
        st stVar = new st();
        stVar.st = Integer.parseInt(split2[1]);
        if (stVar.st > 1) {
            return stVar;
        }
        stVar.ix = Integer.parseInt(split2[2]);
        String[] split3 = split2[3].split("g");
        stVar.l = (int) ix(split3[0]);
        stVar.k = ix(split3[1]);
        stVar.eb = split[1];
        return stVar;
    }

    private static String st(long j) {
        return Long.toHexString((j << 4) + 31);
    }
}
