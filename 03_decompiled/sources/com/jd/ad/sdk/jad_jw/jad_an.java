package com.jd.ad.sdk.jad_jw;

import android.text.TextUtils;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import com.jd.ad.sdk.jad_uh.jad_an;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    public static String jad_an = "";

    /* renamed from: com.jd.ad.sdk.jad_jw.jad_an$jad_an, reason: collision with other inner class name */
    public class C0605jad_an implements IIdentifierListener {
        public void OnSupport(boolean z, IdSupplier idSupplier) {
            if (z && idSupplier != null && idSupplier.isSupported()) {
                String oaid = idSupplier.getOAID();
                jad_an.jad_an = oaid;
                if (TextUtils.isEmpty(oaid)) {
                    return;
                }
                com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
                jad_anVar.jad_an("refo", jad_an.jad_an);
                jad_anVar.jad_an("refot", Long.valueOf(System.currentTimeMillis()));
            }
        }

        @Override // com.bun.miitmdid.interfaces.IIdentifierListener
        public void onSupport(IdSupplier idSupplier) {
            if (idSupplier == null || !idSupplier.isSupported()) {
                return;
            }
            String oaid = idSupplier.getOAID();
            jad_an.jad_an = oaid;
            if (TextUtils.isEmpty(oaid)) {
                return;
            }
            com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
            jad_anVar.jad_an("refo", jad_an.jad_an);
            jad_anVar.jad_an("refot", Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0063 A[RETURN] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 13 */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void jad_an(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_jw.jad_an.jad_an(android.content.Context):void");
    }

    public class jad_bo implements com.bun.miitmdid.core.IIdentifierListener {
        public void OnSupport(boolean z, com.bun.miitmdid.supplier.IdSupplier idSupplier) {
            if (z && idSupplier != null && idSupplier.isSupported()) {
                String oaid = idSupplier.getOAID();
                jad_an.jad_an = oaid;
                if (TextUtils.isEmpty(oaid)) {
                    return;
                }
                com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
                jad_anVar.jad_an("refo", jad_an.jad_an);
                jad_anVar.jad_an("refot", Long.valueOf(System.currentTimeMillis()));
            }
        }

        public void OnSupport(com.bun.miitmdid.supplier.IdSupplier idSupplier) {
            if (idSupplier == null || !idSupplier.isSupported()) {
                return;
            }
            String oaid = idSupplier.getOAID();
            jad_an.jad_an = oaid;
            if (TextUtils.isEmpty(oaid)) {
                return;
            }
            com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
            jad_anVar.jad_an("refo", jad_an.jad_an);
            jad_anVar.jad_an("refot", Long.valueOf(System.currentTimeMillis()));
        }
    }
}
