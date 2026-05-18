package com.byazt.jj;

import com.byazt.gq.ab;
import com.byazt.gq.gi;
import com.byazt.gq.jf;
import com.byazt.iq.eb;
import com.byazt.iq.q;
import com.byazt.iq.re;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.apache.commons.codec.CharEncoding;

@com.byazt.od.st(st = {0, 1, 1578, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l {
    public static final gi k;
    public static final ab l;
    public static final byte[] st;
    public static final String[] ix = new String[0];
    public static final re lg = re.ix("efbbbf");
    public static final re m = re.ix("feff");
    public static final re v = re.ix("fffe");
    public static final re sl = re.ix("0000ffff");
    public static final re t = re.ix("ffff0000");
    public static final Charset eb = Charset.forName("UTF-8");
    public static final Charset re = Charset.forName("ISO-8859-1");
    public static final Charset ax = Charset.forName(CharEncoding.UTF_16BE);
    public static final Charset ek = Charset.forName("UTF-16LE");
    public static final Charset e = Charset.forName("UTF-32BE");
    public static final Charset iy = Charset.forName("UTF-32LE");
    public static final TimeZone mi = TimeZone.getTimeZone("GMT");
    public static final Comparator<String> dm = new Comparator<String>() { // from class: com.byazt.jj.l.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };
    public static final Pattern f = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    static {
        byte[] bArr = new byte[0];
        st = bArr;
        l = ab.st(null, bArr);
        k = gi.st((jf) null, bArr);
    }

    public static boolean ix(q qVar, int i, TimeUnit timeUnit) throws IOException {
        long nanoTime = System.nanoTime();
        long o_ = qVar.st().l() ? qVar.st().o_() - nanoTime : Long.MAX_VALUE;
        qVar.st().st(Math.min(o_, timeUnit.toNanos(i)) + nanoTime);
        try {
            com.byazt.iq.l lVar = new com.byazt.iq.l();
            while (qVar.st(lVar, 8192L) != -1) {
                lVar.f();
            }
            if (o_ == Long.MAX_VALUE) {
                qVar.st().re();
                return true;
            }
            qVar.st().st(nanoTime + o_);
            return true;
        } catch (InterruptedIOException unused) {
            if (o_ == Long.MAX_VALUE) {
                qVar.st().re();
                return false;
            }
            qVar.st().st(nanoTime + o_);
            return false;
        } catch (Throwable th) {
            if (o_ == Long.MAX_VALUE) {
                qVar.st().re();
            } else {
                qVar.st().st(nanoTime + o_);
            }
            throw th;
        }
    }

    private static boolean k(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                return true;
            }
        }
        return false;
    }

    public static String l(String str, int i, int i2) {
        int st2 = st(str, i, i2);
        return str.substring(st2, ix(str, st2, i2));
    }

    public static int st(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public static void st(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static boolean st(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.net.InetAddress k(java.lang.String r12, int r13, int r14) {
        /*
            r0 = 16
            byte[] r1 = new byte[r0]
            r2 = 0
            r3 = -1
            r4 = r2
            r5 = r3
            r6 = r5
        L9:
            r7 = 0
            if (r13 >= r14) goto L78
            if (r4 != r0) goto Lf
            return r7
        Lf:
            int r8 = r13 + 2
            r9 = 2
            if (r8 > r14) goto L27
            java.lang.String r10 = "::"
            boolean r10 = r12.regionMatches(r13, r10, r2, r9)
            if (r10 == 0) goto L27
            if (r5 == r3) goto L1f
            return r7
        L1f:
            int r4 = r4 + 2
            r5 = r4
            if (r8 != r14) goto L25
            goto L78
        L25:
            r6 = r8
            goto L4b
        L27:
            if (r4 == 0) goto L34
            java.lang.String r8 = ":"
            r10 = 1
            boolean r8 = r12.regionMatches(r13, r8, r2, r10)
            if (r8 == 0) goto L36
            int r13 = r13 + 1
        L34:
            r6 = r13
            goto L4b
        L36:
            java.lang.String r8 = "."
            boolean r13 = r12.regionMatches(r13, r8, r2, r10)
            if (r13 == 0) goto L4a
            int r13 = r4 + (-2)
            boolean r12 = st(r12, r6, r14, r1, r13)
            if (r12 != 0) goto L47
            return r7
        L47:
            int r4 = r4 + 2
            goto L78
        L4a:
            return r7
        L4b:
            r8 = r2
            r13 = r6
        L4d:
            if (r13 >= r14) goto L5f
            char r10 = r12.charAt(r13)
            int r10 = st(r10)
            if (r10 == r3) goto L5f
            int r8 = r8 << 4
            int r8 = r8 + r10
            int r13 = r13 + 1
            goto L4d
        L5f:
            int r10 = r13 - r6
            if (r10 == 0) goto L77
            r11 = 4
            if (r10 <= r11) goto L67
            goto L77
        L67:
            int r7 = r4 + 1
            int r10 = r8 >>> 8
            r10 = r10 & 255(0xff, float:3.57E-43)
            byte r10 = (byte) r10
            r1[r4] = r10
            int r4 = r4 + r9
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r1[r7] = r8
            goto L9
        L77:
            return r7
        L78:
            if (r4 == r0) goto L89
            if (r5 != r3) goto L7d
            return r7
        L7d:
            int r12 = r4 - r5
            int r13 = 16 - r12
            java.lang.System.arraycopy(r1, r5, r1, r13, r12)
            int r0 = r0 - r4
            int r0 = r0 + r5
            java.util.Arrays.fill(r1, r5, r0, r2)
        L89:
            java.net.InetAddress r12 = java.net.InetAddress.getByAddress(r1)     // Catch: java.net.UnknownHostException -> L8e
            return r12
        L8e:
            java.lang.AssertionError r12 = new java.lang.AssertionError
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.jj.l.k(java.lang.String, int, int):java.net.InetAddress");
    }

    public static boolean l(String str) {
        return f.matcher(str).matches();
    }

    public static void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static void st(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                if (!st(e2)) {
                    throw e2;
                }
            } catch (RuntimeException unused) {
            } catch (Exception unused2) {
            }
        }
    }

    public static boolean st(q qVar, int i, TimeUnit timeUnit) {
        try {
            return ix(qVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static <T> List<T> st(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> st(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory st(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.byazt.jj.l.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                com.byazt.yo.l lVar = new com.byazt.yo.l(runnable, "csj_" + str);
                lVar.setDaemon(z);
                lVar.setPriority(10);
                return lVar;
            }
        };
    }

    public static String[] st(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean ix(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int ix(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char charAt = str.charAt(i3);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i3 + 1;
            }
        }
        return i;
    }

    public static String st(com.byazt.gq.q qVar, boolean z) {
        String mi2;
        if (qVar.mi().contains(":")) {
            mi2 = "[" + qVar.mi() + "]";
        } else {
            mi2 = qVar.mi();
        }
        if (!z && qVar.dm() == com.byazt.gq.q.st(qVar.l())) {
            return mi2;
        }
        return mi2 + ":" + qVar.dm();
    }

    public static int ix(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    public static boolean st(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int st(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static String[] st(String[] strArr, String str) {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length] = str;
        return strArr2;
    }

    public static int st(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int st(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int st(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static String st(String str) {
        InetAddress k2;
        if (str.contains(":")) {
            if (str.startsWith("[") && str.endsWith("]")) {
                k2 = k(str, 1, str.length() - 1);
            } else {
                k2 = k(str, 0, str.length());
            }
            if (k2 == null) {
                return null;
            }
            byte[] address = k2.getAddress();
            if (address.length == 16) {
                return st(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            if (!str.contains("toutiao") && !str.contains("bytedance")) {
                str = IDN.toASCII(str);
            }
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (k(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String st(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Charset st(eb ebVar, Charset charset) throws IOException {
        if (ebVar.st(0L, lg)) {
            ebVar.dm(r0.mi());
            return eb;
        }
        if (ebVar.st(0L, m)) {
            ebVar.dm(r0.mi());
            return ax;
        }
        if (ebVar.st(0L, v)) {
            ebVar.dm(r0.mi());
            return ek;
        }
        if (ebVar.st(0L, sl)) {
            ebVar.dm(r0.mi());
            return e;
        }
        if (!ebVar.st(0L, t)) {
            return charset;
        }
        ebVar.dm(r0.mi());
        return iy;
    }

    public static AssertionError st(String str, Exception exc) {
        return (AssertionError) new AssertionError(str).initCause(exc);
    }

    private static boolean st(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char charAt = str.charAt(i5);
                if (charAt < '0' || charAt > '9') {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    private static String st(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        com.byazt.iq.l lVar = new com.byazt.iq.l();
        while (i2 < bArr.length) {
            if (i2 == i) {
                lVar.lg(58);
                i2 += i4;
                if (i2 == 16) {
                    lVar.lg(58);
                }
            } else {
                if (i2 > 0) {
                    lVar.lg(58);
                }
                lVar.v(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return lVar.ek();
    }
}
