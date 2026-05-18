package com.geetest.gtc4;

import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class v0 implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4528a;
    public final ArrayList b;

    public v0(w wVar) {
        if (!(wVar instanceof z)) {
            throw new CertificateParsingException("Expected sequence for AttestationApplicationId, found ".concat(wVar.getClass().getName()));
        }
        z zVar = (z) wVar;
        f a2 = zVar.a(0);
        if (!(a2 instanceof b0)) {
            throw new CertificateParsingException("Expected set for AttestationApplicationsInfos, found ".concat(a2.getClass().getName()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((b0) a2).iterator();
        while (true) {
            n0 n0Var = (n0) it;
            if (!n0Var.hasNext()) {
                break;
            } else {
                arrayList.add(new y0((f) n0Var.next()));
            }
        }
        this.f4528a = arrayList;
        Collections.sort(arrayList);
        f a3 = zVar.a(1);
        if (!(a3 instanceof b0)) {
            throw new CertificateParsingException("Expected set for Signature digests, found ".concat(a3.getClass().getName()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((b0) a3).iterator();
        while (true) {
            n0 n0Var2 = (n0) it2;
            if (!n0Var2.hasNext()) {
                this.b = arrayList2;
                Collections.sort(arrayList2, new u0());
                return;
            }
            arrayList2.add(q0.a((f) n0Var2.next()));
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(v0 v0Var) {
        int compare = Integer.compare(this.f4528a.size(), v0Var.f4528a.size());
        if (compare != 0) {
            return compare;
        }
        for (int i = 0; i < this.f4528a.size(); i++) {
            y0 y0Var = (y0) this.f4528a.get(i);
            y0 y0Var2 = (y0) v0Var.f4528a.get(i);
            int compareTo = y0Var.f4544a.compareTo(y0Var2.f4544a);
            if (compareTo == 0) {
                compareTo = Long.compare(y0Var.b, y0Var2.b);
            }
            if (compareTo != 0) {
                return compareTo;
            }
        }
        int compare2 = Integer.compare(this.b.size(), v0Var.b.size());
        if (compare2 != 0) {
            return compare2;
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            byte[] bArr = (byte[]) this.b.get(i2);
            byte[] bArr2 = (byte[]) v0Var.b.get(i2);
            int compare3 = Integer.compare(bArr.length, bArr2.length);
            if (compare3 == 0) {
                for (int i3 = 0; i3 < bArr.length && (compare3 = Byte.compare(bArr[i3], bArr2[i3])) == 0; i3++) {
                }
            }
            compare2 = compare3;
            if (compare2 != 0) {
                return compare2;
            }
        }
        return compare2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v0) && compareTo((v0) obj) == 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = this.f4528a.size();
        Iterator it = this.f4528a.iterator();
        int i = 1;
        int i2 = 1;
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            sb.append("Package info ");
            sb.append(i2);
            sb.append("/");
            sb.append(size);
            sb.append(":\n");
            sb.append(y0Var);
            i2++;
        }
        sb.append('\n');
        int size2 = this.b.size();
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            sb.append("Signature digest ");
            int i3 = i + 1;
            sb.append(i);
            sb.append("/");
            sb.append(size2);
            sb.append(":\n");
            for (byte b : bArr) {
                sb.append(String.format("%02X ", Byte.valueOf(b)));
            }
            sb.append('\n');
            i = i3;
        }
        return sb.toString();
    }
}
