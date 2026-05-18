package com.geetest.core;

import java.io.ByteArrayInputStream;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class o extends h {
    public final m4 h;
    public final p i;

    public o(X509Certificate x509Certificate) throws CertificateParsingException, p3 {
        super(x509Certificate);
        m4 c = c(x509Certificate);
        this.h = c;
        List<Boolean> list = null;
        byte[] bArr = null;
        boolean z = false;
        boolean z2 = false;
        byte[] bArr2 = null;
        for (h4 h4Var : c.a()) {
            int intValue = ((o4) h4Var).a().intValue();
            if (intValue == -76003) {
                list = c.b(this.h, h4Var);
            } else if (intValue == -76002) {
                this.c = b(c.e(this.h, h4Var));
            } else if (intValue == -76000) {
                m4 m4Var = (m4) this.h.a(h4Var);
                this.f = new n((m4) m4Var.a(new w4("software")));
                this.g = new n((m4) m4Var.a(new w4("tee")));
            } else if (intValue == -75008) {
                this.d = c.c(this.h, h4Var);
            } else if (intValue != 7) {
                switch (intValue) {
                    case -82006:
                        z = c.a(this.h, h4Var).booleanValue();
                        break;
                    case -82005:
                        this.b = c.e(this.h, h4Var);
                        break;
                    case -82004:
                        this.f4310a = c.e(this.h, h4Var);
                        break;
                    case -82003:
                        bArr2 = c.c(this.h, h4Var);
                        break;
                    case -82002:
                        z2 = c.a(this.h, h4Var).booleanValue();
                        break;
                    case -82001:
                        bArr = c.c(this.h, h4Var);
                        break;
                    default:
                        throw new CertificateParsingException("Unknown EAT tag: " + h4Var + "\n in EAT extension:\n" + this);
                }
            } else {
                this.e = c.c(this.h, h4Var);
            }
        }
        this.i = new p(bArr, z2, list != null ? a(list, Boolean.valueOf(z)) : -1, bArr2);
    }

    @Override // com.geetest.core.h
    public int a() {
        n nVar = this.g;
        if (nVar != null && nVar.b != null) {
            return nVar.f4347a.intValue();
        }
        n nVar2 = this.f;
        if (nVar2 == null || nVar2.b == null) {
            return -1;
        }
        return nVar2.f4347a.intValue();
    }

    @Override // com.geetest.core.h
    public p b() {
        return this.i;
    }

    public m4 c(X509Certificate x509Certificate) throws CertificateParsingException, p3 {
        byte[] extensionValue = x509Certificate.getExtensionValue("1.3.6.1.4.1.11129.2.1.25");
        if (extensionValue == null || extensionValue.length == 0) {
            throw new CertificateParsingException("Did not find extension with OID 1.3.6.1.4.1.11129.2.1.25");
        }
        o3 o3Var = new o3(new ByteArrayInputStream(c.b(c.b(extensionValue))));
        LinkedList linkedList = new LinkedList();
        while (true) {
            h4 a2 = o3Var.a();
            if (a2 == null) {
                return (m4) linkedList.get(0);
            }
            linkedList.add(a2);
        }
    }

    @Override // com.geetest.core.h
    public String toString() {
        return super.toString() + "\nEncoded CBOR: " + this.h;
    }

    public static int b(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 3) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        throw new RuntimeException("Invalid EAT security level: " + i);
    }

    public static int a(List<Boolean> list, Boolean bool) {
        if (list.size() == 5) {
            if (!list.get(4).booleanValue()) {
                boolean booleanValue = list.get(0).booleanValue();
                if (booleanValue != list.get(1).booleanValue() && booleanValue != list.get(2).booleanValue() && booleanValue != list.get(3).booleanValue()) {
                    throw new RuntimeException("Unexpected boot state: " + list);
                }
                if (!bool.booleanValue()) {
                    return booleanValue ? 1 : 2;
                }
                if (booleanValue) {
                    return 0;
                }
                throw new AssertionError("Non-verified official build");
            }
            throw new RuntimeException("debug-permanent-disable must never be true: " + list);
        }
        throw new RuntimeException("Boot state map has unexpected size: " + list.size());
    }
}
