package com.byazt.jc;

import com.byazt.iq.m;
import com.byazt.iq.sl;
import com.byazt.jj.l;
import com.byazt.wt.eb;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

@com.byazt.od.st(st = {0, 1, 935, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {
    public byte[] dm;
    public byte[] mi;
    public static final byte[] st = {42};
    public static final String[] ix = new String[0];
    public static final String[] l = {"*"};
    public static final st k = new st();
    public final AtomicBoolean eb = new AtomicBoolean(false);
    public final CountDownLatch re = new CountDownLatch(1);

    private void ix() {
        boolean z = false;
        while (true) {
            try {
                try {
                    l();
                    break;
                } catch (InterruptedIOException unused) {
                    z = true;
                } catch (IOException e) {
                    eb.ix().st(5, "Failed to read public suffix list", e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private void l() throws IOException {
        InputStream resourceAsStream = st.class.getResourceAsStream(PublicSuffixDatabase.PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream == null) {
            return;
        }
        com.byazt.iq.eb st2 = sl.st(new m(sl.st(resourceAsStream)));
        try {
            byte[] bArr = new byte[st2.m()];
            st2.st(bArr);
            byte[] bArr2 = new byte[st2.m()];
            st2.st(bArr2);
            synchronized (this) {
                this.mi = bArr;
                this.dm = bArr2;
            }
            this.re.countDown();
        } finally {
            l.st(st2);
        }
    }

    public static st st() {
        return k;
    }

    public String st(String str) {
        int length;
        int length2;
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] split = IDN.toUnicode(str).split("\\.");
        String[] st2 = st(split);
        if (split.length == st2.length && st2[0].charAt(0) != '!') {
            return null;
        }
        if (st2[0].charAt(0) == '!') {
            length = split.length;
            length2 = st2.length;
        } else {
            length = split.length;
            length2 = st2.length + 1;
        }
        StringBuilder sb = new StringBuilder();
        String[] split2 = str.split("\\.");
        for (int i = length - length2; i < split2.length; i++) {
            sb.append(split2[i]);
            sb.append('.');
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    private String[] st(String[] strArr) {
        String str;
        String str2;
        String str3;
        int i = 0;
        if (!this.eb.get() && this.eb.compareAndSet(false, true)) {
            ix();
        } else {
            try {
                this.re.await();
            } catch (InterruptedException unused) {
            }
        }
        synchronized (this) {
            if (this.mi == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(l.eb);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                str2 = null;
                break;
            }
            str2 = st(this.mi, bArr, i3);
            if (str2 != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = st;
                str3 = st(this.mi, bArr2, i4);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String st2 = st(this.dm, bArr, i);
                if (st2 != null) {
                    str = st2;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return ("!" + str).split("\\.");
        }
        if (str2 == null && str3 == null) {
            return l;
        }
        String[] split = str2 != null ? str2.split("\\.") : ix;
        String[] split2 = str3 != null ? str3.split("\\.") : ix;
        return split.length > split2.length ? split : split2;
    }

    private static String st(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 >= 0 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    z = z2;
                    i3 = bArr2[i10][i11] & 255;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i13 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    while (true) {
                        i10++;
                        if (i10 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i10].length;
                    }
                    if (length2 >= i13) {
                        if (length2 <= i13) {
                            return new String(bArr, i7, i9, l.eb);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }
}
