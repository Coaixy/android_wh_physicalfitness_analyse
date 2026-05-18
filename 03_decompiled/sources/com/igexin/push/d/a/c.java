package com.igexin.push.d.a;

import com.igexin.c.a.b.a.a.h;
import com.igexin.c.a.b.d;
import com.igexin.c.a.b.g;
import com.igexin.push.d.c.e;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c extends d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6238a = "com.igexin.push.d.a.c";
    public static int b = -1;
    private byte[] g;

    private c(String str) {
        super(str, (byte) 0);
    }

    private static byte a(h hVar) throws IOException {
        return (byte) b(hVar, 1);
    }

    private static int b(h hVar, int i) throws IOException {
        byte[] a2 = a(hVar, i);
        if (i == 1) {
            return a2[0] & 255;
        }
        if (i == 2) {
            return g.a(a2, 0);
        }
        if (i == 4) {
            return g.c(a2, 0);
        }
        return 0;
    }

    private static int c(h hVar) throws IOException {
        return b(hVar, 4);
    }

    public static d a() {
        c cVar = new c("socketProtocol");
        new a("command", cVar);
        return cVar;
    }

    private Object b(h hVar, e eVar) throws Exception {
        byte b2;
        if (eVar.i == 48 && (b2 = (byte) b(hVar, 1)) > 0) {
            this.g = a(hVar, b2);
        }
        if (eVar.f == 0) {
            com.igexin.push.d.c.a aVar = new com.igexin.push.d.c.a();
            aVar.f = eVar.d;
            aVar.b = (byte) 0;
            return aVar;
        }
        byte[] a2 = a(hVar, 3);
        short a3 = g.a(a2, 0);
        int i = a2[2] & 255;
        com.igexin.push.d.c.a aVar2 = new com.igexin.push.d.c.a();
        aVar2.f6242a = a3;
        aVar2.b = (byte) i;
        aVar2.f = eVar.d;
        if (i != 26) {
            com.igexin.c.a.c.a.a(f6238a, "decodeRC4, cmd != MsgFormatedReceive.COMMAND, return");
            return null;
        }
        if (a3 > 0) {
            byte[] a4 = a(hVar, a3);
            if (eVar.i == 48) {
                byte[] bArr = this.g;
                a4 = com.igexin.c.a.a.a.a(a4, bArr == null ? com.igexin.c.a.b.e.a().f : com.igexin.c.b.a.a(bArr));
            }
            byte b3 = eVar.h;
            if (b3 == Byte.MIN_VALUE) {
                a4 = g.b(a4);
            } else if (b3 != 0) {
                return null;
            }
            aVar2.a(a4);
        }
        return aVar2;
    }

    private static e a(com.igexin.push.d.c.a aVar) {
        e eVar = new e();
        eVar.b = e.f6247a;
        eVar.a(aVar.c);
        eVar.f = aVar.b > 0 ? 1 : 0;
        eVar.d = 7;
        eVar.c = 11;
        eVar.g = aVar.d;
        int length = 11 + com.igexin.push.g.g.c().length;
        eVar.c = length;
        if (aVar.f6242a <= 0) {
            if (eVar.i == 0) {
                eVar.p = 0;
            }
            com.igexin.c.a.b.e.c();
            return eVar;
        }
        eVar.q = com.igexin.push.g.g.e();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        eVar.r = currentTimeMillis;
        byte[] a2 = com.igexin.push.g.g.a(aVar, eVar.q, currentTimeMillis);
        eVar.o = a2;
        int length2 = a2.length;
        eVar.p = length2;
        length = eVar.c + length2;
        eVar.c = length;
        com.igexin.c.a.b.e.c();
        return eVar;
    }

    @Override // com.igexin.c.a.b.d
    public final Object b(Object obj) throws Exception {
        com.igexin.push.d.c.a aVar;
        byte b2;
        h hVar = obj instanceof h ? (h) obj : null;
        if (hVar == null) {
            String str = f6238a;
            com.igexin.c.a.c.a.a(str, "syncIns is null");
            com.igexin.c.a.c.a.a(str + "|syncIns is null", new Object[0]);
            return null;
        }
        byte[] a2 = a(hVar, 8);
        if (g.c(a2, 0) != 1944742139) {
            return null;
        }
        e eVar = new e();
        eVar.c = a2[4] & 255;
        eVar.d = a2[5] & 255;
        eVar.a(a2[6]);
        eVar.f = a2[7] & 255;
        int i = eVar.d;
        if (i == 7) {
            if (eVar.i == 48) {
                com.igexin.c.a.c.a.a(f6238a, "decodeAes, encryptType = 0x30, return");
                return null;
            }
            byte b3 = (byte) b(hVar, 1);
            if (b3 > 0) {
                a(hVar, b3);
            }
            eVar.g = (byte) b(hVar, 1);
            byte b4 = (byte) b(hVar, 1);
            eVar.p = b4;
            if (b4 > 0) {
                eVar.o = a(hVar, b4);
            }
            if (eVar.f != 0) {
                byte[] a3 = a(hVar, 11);
                int c = g.c(a3, 0);
                if (c <= b) {
                    b = -1;
                    throw new Exception("server packetId can't be less than previous");
                }
                b = c;
                int c2 = g.c(a3, 4);
                short a4 = g.a(a3, 8);
                int i2 = a3[10] & 255;
                com.igexin.push.d.c.a aVar2 = new com.igexin.push.d.c.a();
                aVar2.f6242a = a4;
                aVar2.b = (byte) i2;
                aVar2.f = eVar.d;
                aVar2.g = eVar.i;
                if (a4 > 0) {
                    byte[] a5 = a(hVar, a4);
                    byte b5 = eVar.i;
                    if (b5 == 16) {
                        a5 = com.igexin.push.g.g.d(a5, com.igexin.push.g.g.b(g.b(c2)));
                    } else if (b5 == 32) {
                        if (i2 != 26) {
                            return null;
                        }
                        com.igexin.c.a.c.a.a(f6238a, "decodeAes, encryptType = 0x20, special");
                        a5 = com.igexin.push.g.g.e(a5, g.b(c2));
                    } else if (b5 != 0) {
                        return null;
                    }
                    byte b6 = eVar.h;
                    if (b6 == Byte.MIN_VALUE) {
                        a5 = g.b(a5);
                    } else if (b6 != 0) {
                        return null;
                    }
                    aVar2.a(a5);
                    if (!Arrays.equals(eVar.o, com.igexin.push.g.g.a(aVar2, c, c2))) {
                        String str2 = f6238a;
                        com.igexin.c.a.c.a.a(str2, "decode signature error!!!!");
                        com.igexin.c.a.c.a.a(str2 + "|decode signature error!!!!", new Object[0]);
                        return null;
                    }
                } else if (a4 < 0) {
                    String str3 = f6238a;
                    com.igexin.c.a.c.a.a(str3, "data len < 0, error");
                    com.igexin.c.a.c.a.a(str3 + "|data len < 0, error", new Object[0]);
                    return null;
                }
                return aVar2;
            }
            aVar = new com.igexin.push.d.c.a();
        } else {
            if (i != 1) {
                String str4 = f6238a;
                com.igexin.c.a.c.a.a(str4, "server socket resp version = " + eVar.d + ", not support!!!");
                com.igexin.c.a.c.a.a(str4 + "|server socket resp version = " + eVar.d + ", not support !!!", new Object[0]);
                return null;
            }
            if (eVar.i == 48 && (b2 = (byte) b(hVar, 1)) > 0) {
                this.g = a(hVar, b2);
            }
            if (eVar.f != 0) {
                byte[] a6 = a(hVar, 3);
                short a7 = g.a(a6, 0);
                int i3 = a6[2] & 255;
                com.igexin.push.d.c.a aVar3 = new com.igexin.push.d.c.a();
                aVar3.f6242a = a7;
                aVar3.b = (byte) i3;
                aVar3.f = eVar.d;
                if (i3 != 26) {
                    com.igexin.c.a.c.a.a(f6238a, "decodeRC4, cmd != MsgFormatedReceive.COMMAND, return");
                    return null;
                }
                if (a7 > 0) {
                    byte[] a8 = a(hVar, a7);
                    if (eVar.i == 48) {
                        byte[] bArr = this.g;
                        a8 = com.igexin.c.a.a.a.a(a8, bArr == null ? com.igexin.c.a.b.e.a().f : com.igexin.c.b.a.a(bArr));
                    }
                    byte b7 = eVar.h;
                    if (b7 == Byte.MIN_VALUE) {
                        a8 = g.b(a8);
                    } else if (b7 != 0) {
                        return null;
                    }
                    aVar3.a(a8);
                }
                return aVar3;
            }
            aVar = new com.igexin.push.d.c.a();
        }
        aVar.f = eVar.d;
        aVar.b = (byte) 0;
        return aVar;
    }

    private static Object a(h hVar, e eVar) throws Exception {
        if (eVar.i == 48) {
            com.igexin.c.a.c.a.a(f6238a, "decodeAes, encryptType = 0x30, return");
            return null;
        }
        byte b2 = (byte) b(hVar, 1);
        if (b2 > 0) {
            a(hVar, b2);
        }
        eVar.g = (byte) b(hVar, 1);
        byte b3 = (byte) b(hVar, 1);
        eVar.p = b3;
        if (b3 > 0) {
            eVar.o = a(hVar, b3);
        }
        if (eVar.f == 0) {
            com.igexin.push.d.c.a aVar = new com.igexin.push.d.c.a();
            aVar.f = eVar.d;
            aVar.b = (byte) 0;
            return aVar;
        }
        byte[] a2 = a(hVar, 11);
        int c = g.c(a2, 0);
        if (c <= b) {
            b = -1;
            throw new Exception("server packetId can't be less than previous");
        }
        b = c;
        int c2 = g.c(a2, 4);
        short a3 = g.a(a2, 8);
        int i = a2[10] & 255;
        com.igexin.push.d.c.a aVar2 = new com.igexin.push.d.c.a();
        aVar2.f6242a = a3;
        aVar2.b = (byte) i;
        aVar2.f = eVar.d;
        aVar2.g = eVar.i;
        if (a3 > 0) {
            byte[] a4 = a(hVar, a3);
            byte b4 = eVar.i;
            if (b4 == 16) {
                a4 = com.igexin.push.g.g.d(a4, com.igexin.push.g.g.b(g.b(c2)));
            } else if (b4 == 32) {
                if (i != 26) {
                    return null;
                }
                com.igexin.c.a.c.a.a(f6238a, "decodeAes, encryptType = 0x20, special");
                a4 = com.igexin.push.g.g.e(a4, g.b(c2));
            } else if (b4 != 0) {
                return null;
            }
            byte b5 = eVar.h;
            if (b5 == Byte.MIN_VALUE) {
                a4 = g.b(a4);
            } else if (b5 != 0) {
                return null;
            }
            aVar2.a(a4);
            if (!Arrays.equals(eVar.o, com.igexin.push.g.g.a(aVar2, c, c2))) {
                String str = f6238a;
                com.igexin.c.a.c.a.a(str, "decode signature error!!!!");
                com.igexin.c.a.c.a.a(str + "|decode signature error!!!!", new Object[0]);
                return null;
            }
        } else if (a3 < 0) {
            String str2 = f6238a;
            com.igexin.c.a.c.a.a(str2, "data len < 0, error");
            com.igexin.c.a.c.a.a(str2 + "|data len < 0, error", new Object[0]);
            return null;
        }
        return aVar2;
    }

    private static short b(h hVar) throws IOException {
        return (short) b(hVar, 2);
    }

    @Override // com.igexin.c.a.b.d
    public final Object a(Object obj) throws Exception {
        int i;
        byte[] bArr = null;
        if (obj instanceof com.igexin.push.d.c.a) {
            com.igexin.push.d.c.a aVar = (com.igexin.push.d.c.a) obj;
            e eVar = new e();
            eVar.b = e.f6247a;
            eVar.a(aVar.c);
            eVar.f = aVar.b > 0 ? 1 : 0;
            eVar.d = 7;
            eVar.c = 11;
            eVar.g = aVar.d;
            int length = com.igexin.push.g.g.c().length + 11;
            eVar.c = length;
            if (aVar.f6242a > 0) {
                eVar.q = com.igexin.push.g.g.e();
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                eVar.r = currentTimeMillis;
                byte[] a2 = com.igexin.push.g.g.a(aVar, eVar.q, currentTimeMillis);
                eVar.o = a2;
                int length2 = a2.length;
                eVar.p = length2;
                eVar.c += length2;
            } else if (eVar.i == 0) {
                eVar.p = 0;
                eVar.c = length;
            }
            com.igexin.c.a.b.e.c();
            if (aVar.b > 0 && aVar.f6242a > 0) {
                if ((eVar.h & 192) == 128) {
                    aVar.a(g.a(aVar.e));
                }
                byte b2 = eVar.i;
                if ((b2 & 48) == 16) {
                    byte[] b3 = com.igexin.push.g.g.b(g.b(eVar.r));
                    if ((eVar.g & 16) != 16) {
                        aVar.a(com.igexin.push.g.g.c(aVar.e, b3));
                    }
                } else if ((b2 & 48) != 0) {
                    if ((b2 & 48) == 48) {
                        String str = f6238a;
                        com.igexin.c.a.c.a.a(str, "encry type = 0x30 not support");
                        com.igexin.c.a.c.a.a(str + "|encry type = 0x30 not support", new Object[0]);
                        return null;
                    }
                    if ((b2 & 48) != 32) {
                        String str2 = f6238a;
                        com.igexin.c.a.c.a.a(str2, "encry type = " + (eVar.i & 48) + " not support");
                        com.igexin.c.a.c.a.a(str2 + "|encry type = " + (eVar.i & 48) + " not support", new Object[0]);
                        return null;
                    }
                    String str3 = f6238a;
                    com.igexin.c.a.c.a.a(str3, "encry type = 0x20 reserved");
                    com.igexin.c.a.c.a.a(str3 + "|encry type = 0x20 reserved", new Object[0]);
                }
            }
            bArr = new byte[eVar.c + (aVar.b > 0 ? aVar.f6242a + 11 : 0)];
            g.a(e.f6247a, bArr, 0);
            bArr[4] = (byte) eVar.c;
            bArr[5] = (byte) eVar.d;
            int i2 = eVar.e | eVar.h | eVar.i | eVar.j;
            eVar.e = i2;
            bArr[6] = (byte) i2;
            bArr[7] = (byte) eVar.f;
            byte[] c = com.igexin.push.g.g.c();
            bArr[8] = (byte) c.length;
            int a3 = g.a(c, bArr, 9, c.length);
            int i3 = eVar.g | eVar.k | eVar.l | eVar.m | eVar.n;
            eVar.g = i3;
            bArr[a3 + 9] = (byte) i3;
            int i4 = a3 + 10;
            if (aVar.f6242a > 0) {
                int i5 = eVar.p;
                bArr[i4] = (byte) i5;
                int i6 = a3 + 11;
                i = i6 + g.a(eVar.o, bArr, i6, i5);
            } else {
                bArr[i4] = 0;
                i = a3 + 11;
            }
            if (aVar.b > 0) {
                int a4 = i + g.a(eVar.q, bArr, i);
                int a5 = a4 + g.a(eVar.r, bArr, a4);
                int b4 = a5 + g.b(aVar.f6242a, bArr, a5);
                bArr[b4] = aVar.b;
                int i7 = b4 + 1;
                int i8 = aVar.f6242a;
                if (i8 > 0) {
                    g.a(aVar.e, bArr, i7, i8);
                }
            }
        }
        return bArr;
    }

    private static byte[] a(h hVar, int i) throws IOException {
        byte[] bArr = new byte[i];
        hVar.a(bArr);
        return bArr;
    }
}
