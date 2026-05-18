package com.jd.ad.sdk.jad_xk;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.jd.ad.sdk.fdt.utils.JsonUtils;
import com.jd.ad.sdk.jad_zm.jad_ly;
import com.jd.ad.sdk.jad_zm.jad_mz;
import com.jd.ad.sdk.logger.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_iv implements jad_ly.jad_an {
    public ConcurrentLinkedQueue<jad_dq> jad_cp;
    public com.jd.ad.sdk.jad_xk.jad_cp jad_dq;
    public ConcurrentLinkedQueue<jad_dq> jad_er;
    public final AtomicBoolean jad_an = new AtomicBoolean(false);
    public final AtomicInteger jad_bo = new AtomicInteger(1);
    public boolean jad_fs = true;
    public String jad_jt = "";

    public class jad_an implements Runnable {
        public final /* synthetic */ JSONObject jad_an;

        public jad_an(JSONObject jSONObject) {
            this.jad_an = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentResolver jad_an;
            com.jd.ad.sdk.jad_pc.jad_dq jad_dqVar;
            StringBuilder jad_an2 = com.jd.ad.sdk.jad_bo.jad_bo.jad_an("event: ");
            jad_an2.append(this.jad_an);
            Logger.d(jad_an2.toString());
            jad_iv jad_ivVar = jad_iv.this;
            jad_dq jad_an3 = jad_iv.jad_an(this.jad_an);
            jad_iv.this.getClass();
            com.jd.ad.sdk.jad_pc.jad_cp jad_cp = com.jd.ad.sdk.jad_re.jad_an.jad_cp();
            String str = (jad_cp == null || (jad_dqVar = jad_cp.jad_bo) == null) ? "" : jad_dqVar.jad_an;
            if (jad_ivVar.jad_cp == null) {
                jad_ivVar.jad_cp = new ConcurrentLinkedQueue<>();
            }
            if (jad_ivVar.jad_er == null) {
                jad_ivVar.jad_er = new ConcurrentLinkedQueue<>();
            }
            jad_ivVar.jad_cp.add(jad_an3);
            if (jad_ivVar.jad_fs) {
                com.jd.ad.sdk.jad_xk.jad_cp jad_cpVar = jad_ivVar.jad_dq;
                if (jad_cpVar != null) {
                    jad_cpVar.jad_an(jad_an3, jad_ivVar.jad_jt);
                }
            } else {
                String str2 = jad_ivVar.jad_jt;
                synchronized (com.jd.ad.sdk.jad_tg.jad_an.class) {
                    List<String> list = com.jd.ad.sdk.jad_tg.jad_an.jad_an;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            if (!TextUtils.isEmpty(jad_an3.jad_an().toString()) && (jad_an = com.jd.ad.sdk.jad_tg.jad_an.jad_an()) != null) {
                                Uri parse = Uri.parse(com.jd.ad.sdk.jad_tg.jad_an.jad_bo() + "db_event/update");
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("event", jad_an3.jad_an().toString());
                                contentValues.put(ContentProviderManager.PLUGIN_PROCESS_NAME, str2);
                                contentValues.put("key", Integer.valueOf(jad_an3.jad_an));
                                jad_an.update(parse, contentValues, null, null);
                            }
                        } catch (Exception e) {
                            Logger.w("Exception while multi process saving events: ", e.getMessage());
                        }
                    }
                }
            }
            if (jad_ivVar.jad_cp.size() >= jad_ivVar.jad_bo.get()) {
                jad_ivVar.jad_an(str);
            }
        }
    }

    public class jad_bo implements Runnable {
        public final /* synthetic */ String[] jad_an;

        public jad_bo(String[] strArr) {
            this.jad_an = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.jd.ad.sdk.jad_zm.jad_fs jad_an = jad_jt.jad_an();
                for (int i = 0; i < this.jad_an.length; i++) {
                    jad_ly.jad_bo jad_an2 = com.jd.ad.sdk.jad_zm.jad_bo.jad_an();
                    jad_an2.jad_er = this.jad_an[i];
                    jad_an2.jad_bo = jad_an;
                    jad_an2.jad_cp = 50000;
                    jad_an2.jad_dq = 100000;
                    jad_an2.jad_jt = jad_iv.this;
                    jad_an2.jad_an(com.jd.ad.sdk.jad_ep.jad_bo.jad_bo);
                }
            } catch (Exception e) {
                Logger.w("Exception while gw event: ", e.getMessage());
            }
        }
    }

    public static class jad_cp {
        public static final jad_iv jad_an = new jad_iv();
    }

    public void jad_bo(JSONObject jSONObject) {
        jad_er.jad_an.execute(new jad_an(jSONObject));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:116:0x0332
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03e8 A[Catch: Exception -> 0x03ff, TryCatch #11 {Exception -> 0x03ff, blocks: (B:142:0x03e1, B:149:0x03e8, B:151:0x03f0, B:152:0x03f8), top: B:141:0x03e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03c4 A[Catch: Exception -> 0x03db, TryCatch #13 {Exception -> 0x03db, blocks: (B:136:0x03bd, B:155:0x03c4, B:157:0x03cc, B:158:0x03d4), top: B:135:0x03bd }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a0 A[Catch: Exception -> 0x03b7, TryCatch #5 {Exception -> 0x03b7, blocks: (B:130:0x0399, B:161:0x03a0, B:163:0x03a8, B:164:0x03b0), top: B:129:0x0399 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x036d A[Catch: Exception -> 0x0381, TryCatch #14 {Exception -> 0x0381, blocks: (B:124:0x0366, B:167:0x036d, B:169:0x0375, B:170:0x037a), top: B:123:0x0366 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x034b A[Catch: Exception -> 0x0360, TryCatch #9 {Exception -> 0x0360, blocks: (B:118:0x0344, B:173:0x034b, B:175:0x0353, B:176:0x035b), top: B:117:0x0344 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x030c A[Catch: Exception -> 0x0332, TryCatch #8 {Exception -> 0x0332, blocks: (B:109:0x0305, B:179:0x030c, B:181:0x0314, B:182:0x0319, B:188:0x0329), top: B:108:0x0305 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a4  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v56, types: [int] */
    /* JADX WARN: Type inference failed for: r10v57, types: [int] */
    /* JADX WARN: Type inference failed for: r10v58, types: [int] */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v60 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.jd.ad.sdk.jad_xk.jad_dq jad_an(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 1167
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_xk.jad_iv.jad_an(org.json.JSONObject):com.jd.ad.sdk.jad_xk.jad_dq");
    }

    public static jad_dq jad_an(String str, int i) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.put(jSONObject, "tp", 5);
        JsonUtils.put(jSONObject, "extp", 1);
        JsonUtils.put(jSONObject, "ercd", Integer.valueOf(com.jd.ad.sdk.jad_wj.jad_an.CRASH_ERROR.jad_an));
        JsonUtils.put(jSONObject, "erin", str);
        JsonUtils.put(jSONObject, "crt", Integer.valueOf(i));
        return jad_an(jSONObject);
    }

    public final synchronized void jad_an(String str) {
        ConcurrentLinkedQueue<jad_dq> concurrentLinkedQueue;
        try {
            try {
                concurrentLinkedQueue = this.jad_cp;
            } catch (Exception unused) {
                this.jad_an.set(false);
            }
            if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty() && !this.jad_an.get()) {
                if (com.jd.ad.sdk.jad_vi.jad_an.jad_bo) {
                    return;
                }
                this.jad_an.set(true);
                Iterator<jad_dq> it = this.jad_cp.iterator();
                for (int i = 0; i < this.jad_bo.get(); i++) {
                    if (it.hasNext()) {
                        this.jad_er.add(it.next());
                    }
                }
                if (this.jad_er.isEmpty()) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                byte[] jad_an2 = jad_jt.jad_an(this.jad_er);
                if (jad_an2 == null) {
                    return;
                }
                com.jd.ad.sdk.jad_zm.jad_er jad_erVar = new com.jd.ad.sdk.jad_zm.jad_er(jad_an2);
                com.jd.ad.sdk.jad_zm.jad_fs jad_an3 = jad_jt.jad_an();
                jad_ly.jad_bo jad_an4 = com.jd.ad.sdk.jad_zm.jad_bo.jad_an();
                jad_an4.jad_er = str;
                jad_an4.jad_fs = jad_erVar;
                jad_an4.jad_bo = jad_an3;
                jad_an4.jad_cp = 50000;
                jad_an4.jad_dq = 100000;
                jad_an4.jad_jt = this;
                jad_an4.jad_an(com.jd.ad.sdk.jad_ep.jad_bo.jad_bo);
                jad_an();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r1.inTransaction() != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        r0.jad_an.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a9, code lost:
    
        if (r1.inTransaction() != false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jad_an() {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_xk.jad_iv.jad_an():void");
    }

    public void jad_an(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        jad_er.jad_an.execute(new jad_bo(strArr));
    }

    @Override // com.jd.ad.sdk.jad_zm.jad_ly.jad_an
    public void jad_an(jad_mz jad_mzVar) {
        String str;
        com.jd.ad.sdk.jad_pc.jad_dq jad_dqVar;
        this.jad_an.set(false);
        if (this.jad_cp.size() >= this.jad_bo.get()) {
            com.jd.ad.sdk.jad_pc.jad_cp jad_cp2 = com.jd.ad.sdk.jad_re.jad_an.jad_cp();
            if (jad_cp2 != null && (jad_dqVar = jad_cp2.jad_bo) != null) {
                str = jad_dqVar.jad_an;
            } else {
                str = "";
            }
            jad_an(str);
        }
    }

    @Override // com.jd.ad.sdk.jad_zm.jad_ly.jad_an
    public void jad_an(int i, String str) {
        this.jad_an.set(false);
    }
}
