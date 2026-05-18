package com.opos.mobad.k;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {

    /* renamed from: com.opos.mobad.k.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8443a;

        static {
            int[] iArr = new int[com.opos.mobad.cmn.func.b.a.values().length];
            f8443a = iArr;
            try {
                iArr[com.opos.mobad.cmn.func.b.a.NON_CLICK_BT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8443a[com.opos.mobad.cmn.func.b.a.SHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8443a[com.opos.mobad.cmn.func.b.a.CLICK_BT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8443a[com.opos.mobad.cmn.func.b.a.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8443a[com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_CLICK_BT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8443a[com.opos.mobad.cmn.func.b.a.FLOAT_LAYER_NON_CLICK_BT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static boolean a(View view, View view2) {
        if (view != null && view2 != null) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                if (viewGroup.indexOfChild(view2) >= 0) {
                    return true;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (viewGroup.getChildAt(i) != null && (viewGroup.getChildAt(i) instanceof ViewGroup) && a(viewGroup.getChildAt(i), view2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r2.S() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r2.H() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r2.d() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r2.G() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r2.T() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.opos.mobad.model.data.AdItemData r2, com.opos.mobad.cmn.func.b.a r3) {
        /*
            r0 = 0
            if (r2 == 0) goto L40
            java.util.List r2 = r2.i()
            java.lang.Object r2 = r2.get(r0)
            com.opos.mobad.model.data.MaterialData r2 = (com.opos.mobad.model.data.MaterialData) r2
            if (r2 == 0) goto L40
            int[] r1 = com.opos.mobad.k.f.AnonymousClass1.f8443a
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 1
            switch(r3) {
                case 1: goto L39;
                case 2: goto L32;
                case 3: goto L32;
                case 4: goto L2b;
                case 5: goto L24;
                case 6: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L40
        L1c:
            int r2 = r2.T()
            if (r2 == 0) goto L40
        L22:
            r0 = r1
            goto L40
        L24:
            int r2 = r2.S()
            if (r2 == 0) goto L40
            goto L22
        L2b:
            int r2 = r2.H()
            if (r2 == 0) goto L40
            goto L22
        L32:
            int r2 = r2.d()
            if (r2 == 0) goto L40
            goto L22
        L39:
            int r2 = r2.G()
            if (r2 == 0) goto L40
            goto L22
        L40:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "isValidClickWithInteraction result ="
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "Utils"
            com.opos.cmn.an.f.a.b(r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.k.f.a(com.opos.mobad.model.data.AdItemData, com.opos.mobad.cmn.func.b.a):boolean");
    }
}
