package com.geetest.gtc4;

import java.io.ByteArrayInputStream;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class l3 extends t0 {
    public final q5 h;
    public final r6 i;

    public l3(X509Certificate x509Certificate) {
        super(x509Certificate);
        byte[] extensionValue = x509Certificate.getExtensionValue("1.3.6.1.4.1.11129.2.1.25");
        if (extensionValue == null || extensionValue.length == 0) {
            throw new CertificateParsingException("Did not find extension with OID 1.3.6.1.4.1.11129.2.1.25");
        }
        p1 p1Var = new p1(new ByteArrayInputStream(q0.a((f) q0.a(extensionValue))));
        LinkedList linkedList = new LinkedList();
        while (true) {
            f3 a2 = p1Var.a();
            if (a2 == null) {
                break;
            } else {
                linkedList.add(a2);
            }
        }
        int i = 0;
        q5 q5Var = (q5) linkedList.get(0);
        this.h = q5Var;
        Iterator it = q5Var.e.iterator();
        ArrayList arrayList = null;
        boolean z = false;
        boolean z2 = false;
        byte[] bArr = null;
        byte[] bArr2 = null;
        while (true) {
            int i2 = 2;
            if (!it.hasNext()) {
                if (arrayList == null) {
                    i = -1;
                } else {
                    if (arrayList.size() != 5) {
                        throw new RuntimeException("Boot state map has unexpected size: " + arrayList.size());
                    }
                    if (((Boolean) arrayList.get(4)).booleanValue()) {
                        throw new RuntimeException("debug-permanent-disable must never be true: " + arrayList);
                    }
                    boolean booleanValue = ((Boolean) arrayList.get(0)).booleanValue();
                    if (booleanValue != ((Boolean) arrayList.get(1)).booleanValue() && booleanValue != ((Boolean) arrayList.get(2)).booleanValue() && booleanValue != ((Boolean) arrayList.get(3)).booleanValue()) {
                        throw new RuntimeException("Unexpected boot state: " + arrayList);
                    }
                    if (!z2) {
                        i = booleanValue ? 1 : 2;
                    } else if (!booleanValue) {
                        throw new AssertionError("Non-verified official build");
                    }
                }
                this.i = new r6(bArr2, z, i, bArr);
                return;
            }
            f3 f3Var = (f3) it.next();
            int intValue = ((d6) f3Var).c.intValue();
            if (intValue == -76003) {
                q5 q5Var2 = this.h;
                l0 l0Var = (l0) ((f3) q5Var2.d.get(f3Var));
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = l0Var.d.iterator();
                while (it2.hasNext()) {
                    v6 v6Var = ((u6) ((f3) it2.next())).e;
                    if (v6Var == v6.FALSE) {
                        arrayList2.add(Boolean.FALSE);
                    } else {
                        if (v6Var != v6.TRUE) {
                            throw new RuntimeException("Map contains more than booleans: " + q5Var2);
                        }
                        arrayList2.add(Boolean.TRUE);
                    }
                }
                arrayList = arrayList2;
            } else if (intValue == -76002) {
                int d = r1.d(this.h, f3Var);
                if (d == 1) {
                    i2 = 0;
                } else if (d == 3) {
                    i2 = 1;
                } else if (d != 4) {
                    throw new RuntimeException("Invalid EAT security level: " + d);
                }
                this.c = i2;
            } else if (intValue == -76000) {
                q5 q5Var3 = (q5) ((f3) this.h.d.get(f3Var));
                this.f = new a1((q5) ((f3) q5Var3.d.get(new r7("software"))));
                this.g = new a1((q5) ((f3) q5Var3.d.get(new r7("tee"))));
            } else if (intValue == -75008) {
                this.d = r1.b(this.h, f3Var);
            } else if (intValue != 7) {
                switch (intValue) {
                    case -82006:
                        z2 = r1.a(this.h, f3Var).booleanValue();
                        break;
                    case -82005:
                        this.b = r1.d(this.h, f3Var);
                        break;
                    case -82004:
                        this.f4519a = r1.d(this.h, f3Var);
                        break;
                    case -82003:
                        bArr = r1.b(this.h, f3Var);
                        break;
                    case -82002:
                        z = r1.a(this.h, f3Var).booleanValue();
                        break;
                    case -82001:
                        bArr2 = r1.b(this.h, f3Var);
                        break;
                    default:
                        throw new CertificateParsingException("Unknown EAT tag: " + f3Var + "\n in EAT extension:\n" + this);
                }
            } else {
                this.e = r1.b(this.h, f3Var);
            }
        }
    }

    @Override // com.geetest.gtc4.t0
    public final int a() {
        a1 a1Var = this.g;
        if (a1Var != null && a1Var.b != null) {
            return a1Var.f4426a.intValue();
        }
        a1 a1Var2 = this.f;
        if (a1Var2 == null || a1Var2.b == null) {
            return -1;
        }
        return a1Var2.f4426a.intValue();
    }

    @Override // com.geetest.gtc4.t0
    public final r6 b() {
        return this.i;
    }

    @Override // com.geetest.gtc4.t0
    public final String toString() {
        return super.toString() + "\nEncoded CBOR: " + this.h;
    }
}
