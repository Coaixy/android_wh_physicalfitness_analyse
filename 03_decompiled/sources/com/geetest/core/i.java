package com.geetest.core;

import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class i implements Comparable<i> {

    /* renamed from: a, reason: collision with root package name */
    public final List<l> f4317a;
    public final List<byte[]> b;

    public static class b implements Comparator<byte[]> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            int compare = Integer.compare(bArr.length, bArr2.length);
            if (compare != 0) {
                return compare;
            }
            for (int i = 0; i < bArr.length; i++) {
                compare = Byte.compare(bArr[i], bArr2[i]);
                if (compare != 0) {
                    return compare;
                }
            }
            return compare;
        }
    }

    public i(u uVar) throws CertificateParsingException {
        if (!(uVar instanceof r0)) {
            throw new CertificateParsingException("Expected sequence for AttestationApplicationId, found " + uVar.getClass().getName());
        }
        r0 r0Var = (r0) uVar;
        List<l> a2 = a(r0Var.a(0));
        this.f4317a = a2;
        Collections.sort(a2);
        List<byte[]> b2 = b(r0Var.a(1));
        this.b = b2;
        Collections.sort(b2, new b());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        int compare = Integer.compare(this.f4317a.size(), iVar.f4317a.size());
        if (compare != 0) {
            return compare;
        }
        for (int i = 0; i < this.f4317a.size(); i++) {
            int compareTo = this.f4317a.get(i).compareTo(iVar.f4317a.get(i));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        int compare2 = Integer.compare(this.b.size(), iVar.b.size());
        if (compare2 != 0) {
            return compare2;
        }
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            byte[] bArr = this.b.get(i2);
            byte[] bArr2 = iVar.b.get(i2);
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

    public final List<byte[]> b(u uVar) throws CertificateParsingException {
        if (!(uVar instanceof v0)) {
            throw new CertificateParsingException("Expected set for Signature digests, found " + uVar.getClass().getName());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<u> it = ((v0) uVar).iterator();
        while (true) {
            e3 e3Var = (e3) it;
            if (!e3Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(c.b((u) e3Var.next()));
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof i) && compareTo((i) obj) == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = this.f4317a.size();
        int i = 1;
        int i2 = 1;
        for (l lVar : this.f4317a) {
            sb.append("Package info ");
            sb.append(i2);
            sb.append("/");
            sb.append(size);
            sb.append(":\n");
            sb.append(lVar);
            i2++;
        }
        sb.append('\n');
        int size2 = this.b.size();
        for (byte[] bArr : this.b) {
            sb.append("Signature digest ");
            int i3 = i + 1;
            sb.append(i);
            sb.append("/");
            sb.append(size2);
            sb.append(":\n");
            for (byte b2 : bArr) {
                sb.append(String.format("%02X ", Byte.valueOf(b2)));
            }
            sb.append('\n');
            i = i3;
        }
        return sb.toString();
    }

    public final List<l> a(u uVar) throws CertificateParsingException {
        if (uVar instanceof v0) {
            ArrayList arrayList = new ArrayList();
            Iterator<u> it = ((v0) uVar).iterator();
            while (true) {
                e3 e3Var = (e3) it;
                if (!e3Var.hasNext()) {
                    return arrayList;
                }
                arrayList.add(new l((u) e3Var.next()));
            }
        } else {
            throw new CertificateParsingException("Expected set for AttestationApplicationsInfos, found " + uVar.getClass().getName());
        }
    }
}
