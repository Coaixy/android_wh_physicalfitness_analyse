package com.heytap.msp.ipc.a;

import com.heytap.msp.ipc.annotation.IPCType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class h {

    /* renamed from: com.heytap.msp.ipc.a.h$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4838a;

        static {
            int[] iArr = new int[IPCType.values().length];
            f4838a = iArr;
            try {
                iArr[IPCType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4838a[IPCType.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4838a[IPCType.PROVIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static List<l> a(com.heytap.msp.ipc.annotation.b bVar) {
        ArrayList arrayList = new ArrayList();
        if (bVar != null) {
            int i = AnonymousClass1.f4838a[bVar.a().ordinal()];
            int i2 = 0;
            if (i == 1 || i == 2) {
                String[] d = bVar.d();
                int length = d.length;
                while (i2 < length) {
                    l b = l.b(bVar.e(), null, d[i2], bVar.b());
                    if (b != null) {
                        arrayList.add(b);
                    }
                    i2++;
                }
            } else if (i == 3) {
                String[] d2 = bVar.d();
                int length2 = d2.length;
                while (i2 < length2) {
                    l a2 = l.a(bVar.e(), null, d2[i2], bVar.b());
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }
}
