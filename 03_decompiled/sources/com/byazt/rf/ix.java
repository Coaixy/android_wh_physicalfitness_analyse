package com.byazt.rf;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.sl;
import com.efs.sdk.base.Constants;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 734, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends k {
    public File ix;
    public File st;

    public ix(sl slVar) {
        super(slVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean dm(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), Constants.CP_GZIP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        try {
            this.st.delete();
        } catch (Throwable unused) {
        }
        try {
            this.ix.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long mi(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean re(Map<String, String> map) {
        if (TextUtils.equals(map.get(HttpHeaders.ACCEPT_RANGES), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get(HttpHeaders.CONTENT_RANGE);
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    public ix(sl slVar, String str, String str2, String str3) {
        super(slVar);
        st(str);
        st(str2, str3);
    }

    public void st(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.st = new File(str, str2);
        this.ix = new File(str, str2 + ".temp");
    }

    public void st(final com.byazt.ng.st stVar) {
        File file = this.st;
        if (file == null || this.ix == null) {
            if (stVar != null) {
                stVar.st(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.st.length() != 0 && stVar != null) {
            long currentTimeMillis = System.currentTimeMillis();
            com.byazt.kf.ix ixVar = new com.byazt.kf.ix(true, 200, "Success", null, null, currentTimeMillis, currentTimeMillis);
            ixVar.st(this.st);
            stVar.st(this, ixVar);
            return;
        }
        long length = this.ix.length();
        final long j = length >= 0 ? length : 0L;
        ax.st stVar2 = new ax.st();
        stVar2.st((Object) ix());
        ix("Range", "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.re)) {
            stVar.st(this, new IOException("Url is Empty"));
            return;
        }
        try {
            stVar2.st(this.re);
            st(stVar2);
            this.l.st(stVar2.st().ix()).st(new com.byazt.lx.l() { // from class: com.byazt.rf.ix.1
                @Override // com.byazt.lx.l
                public void onFailure(com.byazt.lx.ix ixVar2, IOException iOException) {
                    com.byazt.ng.st stVar3 = stVar;
                    if (stVar3 != null) {
                        stVar3.st(ix.this, iOException);
                    }
                    ix.this.eb();
                }

                /* JADX WARN: Removed duplicated region for block: B:102:0x018c A[Catch: all -> 0x0174, TryCatch #3 {all -> 0x0174, blocks: (B:59:0x0163, B:61:0x0169, B:67:0x0179, B:102:0x018c, B:105:0x0198, B:107:0x01a2, B:109:0x01ae, B:111:0x01ba, B:122:0x01c9, B:123:0x01d6, B:126:0x01f2), top: B:58:0x0163 }] */
                /* JADX WARN: Removed duplicated region for block: B:125:0x01ef  */
                /* JADX WARN: Removed duplicated region for block: B:127:0x01f1  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x015b  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x0187 A[EDGE_INSN: B:99:0x0187->B:100:0x0187 BREAK  A[LOOP:1: B:55:0x0153->B:66:0x0183], SYNTHETIC] */
                @Override // com.byazt.lx.l
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResponse(com.byazt.lx.ix r19, com.byazt.lx.e r20) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 576
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.byazt.rf.ix.AnonymousClass1.onResponse(com.byazt.lx.ix, com.byazt.lx.e):void");
                }
            });
        } catch (IllegalArgumentException unused) {
            stVar.st(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023d A[EDGE_INSN: B:126:0x023d->B:127:0x023d BREAK  A[LOOP:1: B:75:0x01f5->B:87:0x022b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f A[Catch: all -> 0x0232, TryCatch #11 {all -> 0x0232, blocks: (B:90:0x021f, B:128:0x023f, B:135:0x025a, B:137:0x0262, B:139:0x026c, B:141:0x0276, B:151:0x0282, B:161:0x0299, B:164:0x02ad, B:175:0x0250), top: B:89:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02da A[Catch: all -> 0x02de, TryCatch #18 {all -> 0x02de, blocks: (B:95:0x02d3, B:97:0x02da, B:98:0x02e0), top: B:94:0x02d3, outer: #9 }] */
    @Override // com.byazt.rf.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.kf.ix st() {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.rf.ix.st():com.byazt.kf.ix");
    }
}
