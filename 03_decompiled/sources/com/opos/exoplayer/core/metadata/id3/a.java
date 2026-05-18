package com.opos.exoplayer.core.metadata.id3;

import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.metadata.Metadata;
import com.opos.exoplayer.core.metadata.d;
import io.flutter.embedding.android.KeyboardMap;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.apache.commons.codec.CharEncoding;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.opos.exoplayer.core.metadata.a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f7865a = y.f("ID3");
    private final InterfaceC0903a b;

    /* renamed from: com.opos.exoplayer.core.metadata.id3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0903a {
        boolean a(int i, int i2, int i3, int i4, int i5);
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final int f7866a;
        private final boolean b;
        private final int c;

        public b(int i, boolean z, int i2) {
            this.f7866a = i;
            this.b = z;
            this.c = i2;
        }
    }

    public a() {
        this(null);
    }

    private static int a(byte[] bArr, int i, int i2) {
        int b2 = b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b2;
        }
        while (b2 < bArr.length - 1) {
            if (b2 % 2 == 0 && bArr[b2 + 1] == 0) {
                return b2;
            }
            b2 = b(bArr, b2 + 1);
        }
        return bArr.length;
    }

    private static int b(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static BinaryFrame c(p pVar, int i, String str) {
        byte[] bArr = new byte[i];
        pVar.a(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    private static GeobFrame d(p pVar, int i) {
        int g = pVar.g();
        String a2 = a(g);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        pVar.a(bArr, 0, i2);
        int b2 = b(bArr, 0);
        String str = new String(bArr, 0, b2, "ISO-8859-1");
        int i3 = b2 + 1;
        int a3 = a(bArr, i3, g);
        String a4 = a(bArr, i3, a3, a2);
        int b3 = a3 + b(g);
        int a5 = a(bArr, b3, g);
        return new GeobFrame(str, a4, a(bArr, b3, a5, a2), b(bArr, a5 + b(g), i2));
    }

    private static CommentFrame e(p pVar, int i) {
        if (i < 4) {
            return null;
        }
        int g = pVar.g();
        String a2 = a(g);
        byte[] bArr = new byte[3];
        pVar.a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        pVar.a(bArr2, 0, i2);
        int a3 = a(bArr2, 0, g);
        String str2 = new String(bArr2, 0, a3, a2);
        int b2 = a3 + b(g);
        return new CommentFrame(str, str2, a(bArr2, b2, a(bArr2, b2, g), a2));
    }

    private static int f(p pVar, int i) {
        byte[] bArr = pVar.f7840a;
        int d = pVar.d();
        while (true) {
            int i2 = d + 1;
            if (i2 >= i) {
                return i;
            }
            if ((bArr[d] & 255) == 255 && bArr[i2] == 0) {
                System.arraycopy(bArr, d + 2, bArr, i2, (i - d) - 2);
                i--;
            }
            d = i2;
        }
    }

    public a(InterfaceC0903a interfaceC0903a) {
        this.b = interfaceC0903a;
    }

    private static int b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    private static PrivFrame c(p pVar, int i) {
        byte[] bArr = new byte[i];
        pVar.a(bArr, 0, i);
        int b2 = b(bArr, 0);
        return new PrivFrame(new String(bArr, 0, b2, "ISO-8859-1"), b(bArr, b2 + 1, i));
    }

    @Override // com.opos.exoplayer.core.metadata.a
    public Metadata a(d dVar) {
        ByteBuffer byteBuffer = dVar.b;
        return a(byteBuffer.array(), byteBuffer.limit());
    }

    private static ChapterTocFrame b(p pVar, int i, int i2, boolean z, int i3, InterfaceC0903a interfaceC0903a) {
        int d = pVar.d();
        int b2 = b(pVar.f7840a, d);
        String str = new String(pVar.f7840a, d, b2 - d, "ISO-8859-1");
        pVar.c(b2 + 1);
        int g = pVar.g();
        boolean z2 = (g & 2) != 0;
        boolean z3 = (g & 1) != 0;
        int g2 = pVar.g();
        String[] strArr = new String[g2];
        for (int i4 = 0; i4 < g2; i4++) {
            int d2 = pVar.d();
            int b3 = b(pVar.f7840a, d2);
            strArr[i4] = new String(pVar.f7840a, d2, b3 - d2, "ISO-8859-1");
            pVar.c(b3 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = d + i;
        while (pVar.d() < i5) {
            Id3Frame a2 = a(i2, pVar, z, i3, interfaceC0903a);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    public Metadata a(byte[] bArr, int i) {
        ArrayList arrayList = new ArrayList();
        p pVar = new p(bArr, i);
        b a2 = a(pVar);
        if (a2 == null) {
            return null;
        }
        int d = pVar.d();
        int i2 = a2.f7866a == 2 ? 6 : 10;
        int i3 = a2.c;
        if (a2.b) {
            i3 = f(pVar, a2.c);
        }
        pVar.b(d + i3);
        boolean z = false;
        if (!a(pVar, a2.f7866a, i2, false)) {
            if (a2.f7866a != 4 || !a(pVar, 4, i2, true)) {
                com.opos.cmn.an.f.a.c("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + a2.f7866a);
                return null;
            }
            z = true;
        }
        while (pVar.b() >= i2) {
            Id3Frame a3 = a(a2.f7866a, pVar, z, i2, this.b);
            if (a3 != null) {
                arrayList.add(a3);
            }
        }
        return new Metadata(arrayList);
    }

    private static ApicFrame a(p pVar, int i, int i2) {
        int b2;
        String d;
        int g = pVar.g();
        String a2 = a(g);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        pVar.a(bArr, 0, i3);
        if (i2 == 2) {
            d = "image/" + y.d(new String(bArr, 0, 3, "ISO-8859-1"));
            if (d.equals("image/jpg")) {
                d = "image/jpeg";
            }
            b2 = 2;
        } else {
            b2 = b(bArr, 0);
            d = y.d(new String(bArr, 0, b2, "ISO-8859-1"));
            if (d.indexOf(47) == -1) {
                d = "image/" + d;
            }
        }
        int i4 = bArr[b2 + 1] & 255;
        int i5 = b2 + 2;
        int a3 = a(bArr, i5, g);
        return new ApicFrame(d, new String(bArr, i5, a3 - i5, a2), i4, b(bArr, a3 + b(g), i3));
    }

    private static UrlLinkFrame b(p pVar, int i) {
        if (i < 1) {
            return null;
        }
        int g = pVar.g();
        String a2 = a(g);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        pVar.a(bArr, 0, i2);
        int a3 = a(bArr, 0, g);
        String str = new String(bArr, 0, a3, a2);
        int b2 = a3 + b(g);
        return new UrlLinkFrame("WXXX", str, a(bArr, b2, b(bArr, b2), "ISO-8859-1"));
    }

    private static ChapterFrame a(p pVar, int i, int i2, boolean z, int i3, InterfaceC0903a interfaceC0903a) {
        int d = pVar.d();
        int b2 = b(pVar.f7840a, d);
        String str = new String(pVar.f7840a, d, b2 - d, "ISO-8859-1");
        pVar.c(b2 + 1);
        int o = pVar.o();
        int o2 = pVar.o();
        long m = pVar.m();
        long j = m == KeyboardMap.kValueMask ? -1L : m;
        long m2 = pVar.m();
        long j2 = m2 == KeyboardMap.kValueMask ? -1L : m2;
        ArrayList arrayList = new ArrayList();
        int i4 = d + i;
        while (pVar.d() < i4) {
            Id3Frame a2 = a(i2, pVar, z, i3, interfaceC0903a);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, o, o2, j, j2, id3FrameArr);
    }

    private static UrlLinkFrame b(p pVar, int i, String str) {
        byte[] bArr = new byte[i];
        pVar.a(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, b(bArr, 0), "ISO-8859-1"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x018d, code lost:
    
        if (r13 == 67) goto L131;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.opos.exoplayer.core.metadata.id3.Id3Frame a(int r19, com.opos.exoplayer.core.i.p r20, boolean r21, int r22, com.opos.exoplayer.core.metadata.id3.a.InterfaceC0903a r23) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.metadata.id3.a.a(int, com.opos.exoplayer.core.i.p, boolean, int, com.opos.exoplayer.core.metadata.id3.a$a):com.opos.exoplayer.core.metadata.id3.Id3Frame");
    }

    private static byte[] b(byte[] bArr, int i, int i2) {
        return i2 <= i ? new byte[0] : Arrays.copyOfRange(bArr, i, i2);
    }

    private static TextInformationFrame a(p pVar, int i) {
        if (i < 1) {
            return null;
        }
        int g = pVar.g();
        String a2 = a(g);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        pVar.a(bArr, 0, i2);
        int a3 = a(bArr, 0, g);
        String str = new String(bArr, 0, a3, a2);
        int b2 = a3 + b(g);
        return new TextInformationFrame("TXXX", str, a(bArr, b2, a(bArr, b2, g), a2));
    }

    private static TextInformationFrame a(p pVar, int i, String str) {
        if (i < 1) {
            return null;
        }
        int g = pVar.g();
        String a2 = a(g);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        pVar.a(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, a(bArr, 0, g), a2));
    }

    private static b a(p pVar) {
        StringBuilder sb;
        String str;
        String str2;
        if (pVar.b() < 10) {
            str2 = "Data too short to be an ID3 tag";
        } else {
            int k = pVar.k();
            if (k == f7865a) {
                k = pVar.g();
                pVar.d(1);
                int g = pVar.g();
                int t = pVar.t();
                if (k == 2) {
                    if ((g & 64) != 0) {
                        str2 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                    }
                } else if (k == 3) {
                    if ((g & 64) != 0) {
                        int o = pVar.o();
                        pVar.d(o);
                        t -= o + 4;
                    }
                } else if (k == 4) {
                    if ((g & 64) != 0) {
                        int t2 = pVar.t();
                        pVar.d(t2 - 4);
                        t -= t2;
                    }
                    if ((g & 16) != 0) {
                        t -= 10;
                    }
                } else {
                    sb = new StringBuilder();
                    str = "Skipped ID3 tag with unsupported majorVersion=";
                }
                return new b(k, k < 4 && (g & 128) != 0, t);
            }
            sb = new StringBuilder();
            str = "Unexpected first three bytes of ID3 tag header: ";
            sb.append(str);
            sb.append(k);
            str2 = sb.toString();
        }
        com.opos.cmn.an.f.a.c("Id3Decoder", str2);
        return null;
    }

    private static String a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "ISO-8859-1" : "UTF-8" : CharEncoding.UTF_16BE : "UTF-16";
    }

    private static String a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static String a(byte[] bArr, int i, int i2, String str) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0087, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(com.opos.exoplayer.core.i.p r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.d()
        L8:
            int r3 = r18.b()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r18.o()     // Catch: java.lang.Throwable -> L22
            long r8 = r18.m()     // Catch: java.lang.Throwable -> L22
            int r10 = r18.h()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r18.k()     // Catch: java.lang.Throwable -> L22
            int r8 = r18.k()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.c(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.c(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L8a
            goto L8e
        L7c:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L8a
            goto L8e
        L8a:
            r4 = r6
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.c(r2)
            return r6
        L9b:
            int r3 = r18.b()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.c(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.d(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.c(r2)
            return r4
        Lb2:
            r1.c(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.metadata.id3.a.a(com.opos.exoplayer.core.i.p, int, int, boolean):boolean");
    }
}
