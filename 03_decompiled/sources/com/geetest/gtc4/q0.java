package com.geetest.gtc4;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateParsingException;
import java.util.HashSet;
import java.util.NoSuchElementException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class q0 {
    public static byte[] a(f fVar) {
        if (fVar == null || !(fVar instanceof i2)) {
            throw new CertificateParsingException("Expected DEROctetString");
        }
        return ((s) fVar).f4509a;
    }

    public static int b(f fVar) {
        if (fVar instanceof n) {
            n nVar = (n) fVar;
            nVar.getClass();
            BigInteger bigInteger = new BigInteger(nVar.f4487a);
            if (bigInteger.compareTo(BigInteger.valueOf(2147483647L)) > 0 || bigInteger.compareTo(BigInteger.ZERO) < 0) {
                throw new CertificateParsingException("INTEGER out of bounds");
            }
            return bigInteger.intValue();
        }
        if (!(fVar instanceof h)) {
            throw new CertificateParsingException("Integer value expected, " + fVar.getClass().getName() + " found.");
        }
        h hVar = (h) fVar;
        hVar.getClass();
        BigInteger bigInteger2 = new BigInteger(hVar.f4462a);
        if (bigInteger2.compareTo(BigInteger.valueOf(2147483647L)) > 0 || bigInteger2.compareTo(BigInteger.ZERO) < 0) {
            throw new CertificateParsingException("INTEGER out of bounds");
        }
        return bigInteger2.intValue();
    }

    public static Long c(f fVar) {
        if (!(fVar instanceof n)) {
            throw new CertificateParsingException("Integer value expected, " + fVar.getClass().getName() + " found.");
        }
        n nVar = (n) fVar;
        nVar.getClass();
        BigInteger bigInteger = new BigInteger(nVar.f4487a);
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0 || bigInteger.compareTo(BigInteger.ZERO) < 0) {
            throw new CertificateParsingException("INTEGER out of bounds");
        }
        return Long.valueOf(bigInteger.longValue());
    }

    public static String d(f fVar) {
        if (fVar instanceof s) {
            return new String(((s) fVar).f4509a, StandardCharsets.UTF_8);
        }
        throw new CertificateParsingException("Expected octet string, found ".concat(fVar.getClass().getName()));
    }

    public static w a(byte[] bArr) {
        try {
            m mVar = new m(bArr);
            try {
                w a2 = mVar.a();
                mVar.close();
                return a2;
            } finally {
            }
        } catch (IOException e) {
            throw new CertificateParsingException("Failed to parse Encodable", e);
        }
    }

    public static z a(m mVar) {
        w a2 = mVar.a();
        if (a2 instanceof s) {
            m mVar2 = new m(((s) a2).f4509a);
            try {
                w a3 = mVar2.a();
                if (a3 instanceof z) {
                    z zVar = (z) a3;
                    mVar2.close();
                    return zVar;
                }
                throw new CertificateParsingException("Expected sequence, found ".concat(a3.getClass().getName()));
            } catch (Throwable th) {
                try {
                    mVar2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new CertificateParsingException("Expected octet stream, found ".concat(a2.getClass().getName()));
    }

    public static z b(byte[] bArr) {
        try {
            m mVar = new m(bArr);
            try {
                z a2 = a(mVar);
                mVar.close();
                return a2;
            } finally {
            }
        } catch (IOException e) {
            throw new CertificateParsingException("Failed to parse SEQUENCE", e);
        }
    }

    public static void a(w wVar) {
        if (wVar instanceof b0) {
            HashSet hashSet = new HashSet();
            b0 b0Var = (b0) wVar;
            int i = 0;
            while (true) {
                f[] fVarArr = b0Var.f4431a;
                if (i >= fVarArr.length) {
                    return;
                }
                if (i < fVarArr.length) {
                    hashSet.add(Integer.valueOf(b((n) fVarArr[i])));
                    i++;
                } else {
                    throw new NoSuchElementException();
                }
            }
        } else {
            throw new CertificateParsingException("Expected set, found ".concat(wVar.getClass().getName()));
        }
    }
}
