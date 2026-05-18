package com.opos.mobad.l.a;

import android.content.Context;
import com.google.common.net.HttpHeaders;
import com.opos.mobad.l.b;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements com.opos.mobad.l.d {
    private int a(long j) {
        long j2 = (j / 1048576) + (j % 1048576 == 0 ? 0 : 1);
        if (j2 > 5) {
            j2 = 5;
        }
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "getBlockNum=" + j2);
        return (int) j2;
    }

    private boolean b(Context context, com.opos.mobad.l.a aVar, com.opos.cmn.func.a.a.e eVar) {
        boolean z = false;
        if (context != null && aVar != null && eVar != null) {
            try {
                try {
                    if (200 != eVar.f7407a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("downloadNormalFile httpResponseEntity.getResponseCode()=");
                        sb.append(eVar.f7407a);
                    } else if (c(context, aVar, eVar)) {
                        z = true;
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.a("DownloadEngineImpl", "", (Throwable) e);
                }
                eVar.a();
            } catch (Throwable th) {
                eVar.a();
                throw th;
            }
        }
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "downloadNormalFile downloadRequest=", aVar, "netResponse=", eVar, "result=", Boolean.valueOf(z));
        return z;
    }

    private boolean c(Context context, com.opos.mobad.l.a aVar, com.opos.cmn.func.a.a.e eVar) {
        boolean a2 = (context == null || aVar == null || eVar == null) ? false : a(d.a(context, aVar), d.b(context, aVar), eVar.c, eVar.d, aVar.b);
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "saveNormalFile downloadRequest=", aVar, "netResponse=", eVar, "result=", Boolean.valueOf(a2));
        return a2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:6|7|8|(3:130|131|(33:133|134|135|136|137|139|140|141|142|143|144|145|146|147|148|(12:150|151|152|153|154|155|156|157|158|159|160|161)|207|208|209|210|211|212|213|11|(6:13|(1:15)|16|(1:18)|19|(3:21|(3:23|(2:25|26)(2:28|29)|27)|30))|31|32|(2:34|(1:36)(17:37|38|(2:40|41)|56|57|(2:59|60)|61|62|63|(4:65|66|(2:68|69)(2:71|72)|70)|73|74|(7:76|77|78|79|80|81|(6:97|98|99|100|(1:102)(1:104)|103)(5:83|84|85|(1:87)(2:92|(1:94)(2:95|96))|88))(2:118|(2:120|88)(2:121|96))|(1:90)|53|54|55))|127|(0)|53|54|55))|10|11|(0)|31|32|(0)|127|(0)|53|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0386, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0387, code lost:
    
        r12 = r12;
        r13 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0189 A[Catch: all -> 0x00e5, Exception -> 0x015f, TryCatch #2 {all -> 0x00e5, blocks: (B:7:0x0012, B:131:0x002c, B:133:0x0032, B:135:0x003c, B:194:0x014b, B:193:0x0148, B:197:0x015b, B:11:0x0173, B:13:0x0189, B:15:0x0194, B:16:0x0197, B:18:0x019d, B:19:0x01a0, B:21:0x01c3, B:23:0x01d1, B:25:0x01f8, B:27:0x0205, B:28:0x01fd, B:36:0x022f, B:37:0x0242, B:212:0x00db), top: B:6:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03e1 A[Catch: all -> 0x0383, Exception -> 0x0386, TRY_LEAVE, TryCatch #17 {all -> 0x0383, blocks: (B:90:0x03e1, B:52:0x03ed, B:85:0x0374, B:87:0x037a, B:92:0x0389, B:94:0x039f, B:95:0x03a3, B:96:0x03a6, B:118:0x03b2, B:120:0x03d1, B:121:0x03db), top: B:4:0x0010 }] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v26, types: [long] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [int] */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.opos.mobad.l.a.a] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d(android.content.Context r29, com.opos.mobad.l.a r30, com.opos.cmn.func.a.a.e r31) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.l.a.a.d(android.content.Context, com.opos.mobad.l.a, com.opos.cmn.func.a.a.e):boolean");
    }

    private int a(long j, int i) {
        long j2 = 5 == i ? j / 5 : 1048576L;
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "getBlockSize=" + j2);
        return (int) j2;
    }

    @Override // com.opos.mobad.l.d
    public com.opos.mobad.l.b a(Context context, com.opos.mobad.l.a aVar) {
        b.a aVar2 = new b.a();
        boolean z = false;
        if (context == null || aVar == null) {
            com.opos.cmn.an.f.a.b("DownloadEngineImpl", "context or downloadRequest  is null.");
        } else {
            com.opos.cmn.func.a.a.e a2 = com.opos.cmn.func.a.a.b.a().a(context, aVar.f8444a);
            long j = a2 != null ? a2.d : 0L;
            com.opos.cmn.an.f.a.b("DownloadEngineImpl", "download contentLength=" + j);
            aVar2.a(j);
            if (a(context, aVar, j)) {
                com.opos.cmn.an.f.a.b("DownloadEngineImpl", "target file exists!don't need download again.fileInfo=" + a(aVar));
                z = true;
            } else {
                com.opos.cmn.an.f.a.b("DownloadEngineImpl", "target not exists,start download it now.fileInfo=" + a(aVar));
                if (a(aVar.c)) {
                    String str = aVar.d + ".lk";
                    a(str);
                    e eVar = new e(str);
                    try {
                        try {
                            if (eVar.a()) {
                                if (a(context, aVar, j)) {
                                    com.opos.cmn.an.f.a.b("DownloadEngineImpl", "target file exists!don't need download again.fileInfo=" + a(aVar));
                                    z = true;
                                } else {
                                    z = a(context, aVar, a2);
                                }
                            }
                        } catch (Exception e) {
                            com.opos.cmn.an.f.a.a("DownloadEngineImpl", "", (Throwable) e);
                        }
                        eVar.b();
                        com.opos.cmn.an.e.b.a.d(str);
                    } catch (Throwable th) {
                        eVar.b();
                        com.opos.cmn.an.e.b.a.d(str);
                        throw th;
                    }
                } else {
                    z = a(context, aVar, a2);
                }
            }
        }
        aVar2.a(z);
        com.opos.mobad.l.b a3 = aVar2.a();
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "download downloadRequest=", aVar, "downloadResponse=", a3);
        return a3;
    }

    private String a(com.opos.mobad.l.a aVar) {
        if (aVar != null) {
            int i = aVar.c;
            if (i == 0) {
                return aVar.d;
            }
            if (i == 1) {
                return aVar.g;
            }
            if (i == 2) {
                return aVar.f + File.separator + aVar.g;
            }
        }
        return "";
    }

    private void a(File file) {
        if (file == null || com.opos.cmn.an.e.b.a.a(file)) {
            return;
        }
        if (!com.opos.cmn.an.e.b.a.b(com.opos.cmn.an.e.b.a.d(file))) {
            com.opos.cmn.an.e.b.a.c(file);
        }
        com.opos.cmn.an.e.b.a.f(file);
    }

    private void a(String str) {
        if (com.opos.cmn.an.d.a.a(str)) {
            return;
        }
        a(new File(str));
    }

    private boolean a(int i) {
        boolean z = i == 0;
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "needLockFile result=" + z);
        return z;
    }

    private boolean a(Context context, com.opos.mobad.l.a aVar, long j) {
        boolean z;
        if (context != null && aVar != null) {
            try {
                z = a(d.a(context, aVar), aVar.b, j);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("DownloadEngineImpl", "verifyFileIntegrity", (Throwable) e);
            }
            com.opos.cmn.an.f.a.b("DownloadEngineImpl", "verifyFileIntegrity downloadRequest=", aVar, "contentLength=", Long.valueOf(j), "result=", Boolean.valueOf(z));
            return z;
        }
        z = false;
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "verifyFileIntegrity downloadRequest=", aVar, "contentLength=", Long.valueOf(j), "result=", Boolean.valueOf(z));
        return z;
    }

    private boolean a(Context context, com.opos.mobad.l.a aVar, com.opos.cmn.func.a.a.e eVar) {
        if (context != null && aVar != null && eVar != null) {
            try {
                if (eVar.d >= 1048576) {
                    com.opos.cmn.func.a.a.a aVar2 = eVar.f;
                    String a2 = aVar2 != null ? aVar2.a(HttpHeaders.ACCEPT_RANGES) : "";
                    StringBuilder sb = new StringBuilder();
                    sb.append("download acceptRange=");
                    sb.append(a2 != null ? a2 : "");
                    com.opos.cmn.an.f.a.b("DownloadEngineImpl", sb.toString());
                    if (!com.opos.cmn.an.d.a.a(a2)) {
                        com.opos.cmn.an.f.a.b("DownloadEngineImpl", "server support multi thread download ");
                        return d(context, aVar, eVar);
                    }
                    com.opos.cmn.an.f.a.b("DownloadEngineImpl", "server don't support multi thread download,download as normal file.");
                } else {
                    com.opos.cmn.an.f.a.b("DownloadEngineImpl", "download normal file=" + aVar.d);
                }
                return b(context, aVar, eVar);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("DownloadEngineImpl", "download", (Throwable) e);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        r1 = a(r9, r10, r14, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
    
        if (com.opos.cmn.an.e.b.a.a(r11, r10) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (com.opos.cmn.an.e.b.a.a(r11, r10) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.io.File r9, java.io.File r10, java.io.InputStream r11, long r12, java.lang.String r14) {
        /*
            r8 = this;
            java.lang.String r0 = "DownloadEngineImpl"
            r1 = 0
            if (r9 == 0) goto L8f
            if (r10 == 0) goto L8f
            if (r11 == 0) goto L8f
            boolean r2 = com.opos.cmn.an.e.b.a.a(r9)     // Catch: java.lang.Throwable -> L37
            if (r2 != 0) goto L39
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r2.<init>()     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "target file not exists."
            r2.append(r3)     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> L37
            r2.append(r3)     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L37
            com.opos.cmn.an.f.a.b(r0, r2)     // Catch: java.lang.Throwable -> L37
            boolean r11 = com.opos.cmn.an.e.b.a.a(r11, r10)     // Catch: java.lang.Throwable -> L37
            if (r11 == 0) goto L80
        L2d:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r14
            r6 = r12
            boolean r1 = r2.a(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L37
            goto L80
        L37:
            r9 = move-exception
            goto L84
        L39:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r2.<init>()     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "target file exists."
            r2.append(r3)     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> L37
            r2.append(r3)     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L37
            com.opos.cmn.an.f.a.b(r0, r2)     // Catch: java.lang.Throwable -> L37
            boolean r2 = r8.a(r9, r14, r12)     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L71
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L37
            r11.<init>()     // Catch: java.lang.Throwable -> L37
            java.lang.String r12 = "targetFile exists and valid, don't need rename!"
            r11.append(r12)     // Catch: java.lang.Throwable -> L37
            java.lang.String r9 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> L37
            r11.append(r9)     // Catch: java.lang.Throwable -> L37
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Throwable -> L37
            com.opos.cmn.an.f.a.b(r0, r9)     // Catch: java.lang.Throwable -> L37
            r1 = 1
            goto L80
        L71:
            java.lang.String r2 = "targetFile exists but not valid, rename tmp file!"
            com.opos.cmn.an.f.a.b(r0, r2)     // Catch: java.lang.Throwable -> L37
            com.opos.cmn.an.e.b.a.e(r9)     // Catch: java.lang.Throwable -> L37
            boolean r11 = com.opos.cmn.an.e.b.a.a(r11, r10)     // Catch: java.lang.Throwable -> L37
            if (r11 == 0) goto L80
            goto L2d
        L80:
            com.opos.cmn.an.e.b.a.e(r10)
            goto L8f
        L84:
            java.lang.String r11 = "saveSdFile"
            com.opos.cmn.an.f.a.a(r0, r11, r9)     // Catch: java.lang.Throwable -> L8a
            goto L80
        L8a:
            r9 = move-exception
            com.opos.cmn.an.e.b.a.e(r10)
            throw r9
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.l.a.a.a(java.io.File, java.io.File, java.io.InputStream, long, java.lang.String):boolean");
    }

    private boolean a(File file, File file2, String str, long j) {
        boolean z = file != null && file2 != null && a(file2, str, j) && com.opos.cmn.an.e.b.a.a(file2, file);
        StringBuilder sb = new StringBuilder();
        sb.append("verifyTmpFileAndRename destFile=");
        sb.append(file != null ? file.getAbsolutePath() : com.igexin.push.core.b.m);
        sb.append(",tmpFile=");
        sb.append(file2 != null ? file2.getAbsolutePath() : com.igexin.push.core.b.m);
        sb.append(",md5=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append("contentLength=");
        sb.append(j);
        sb.append(",result=");
        sb.append(z);
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", sb.toString());
        return z;
    }

    private boolean a(File file, String str) {
        boolean equals = !com.opos.cmn.an.d.a.a(str) ? com.opos.cmn.an.b.c.a(file).equals(str) : true;
        StringBuilder sb = new StringBuilder();
        sb.append("verifyFileIntegrity filePath=");
        sb.append(file != null ? file.getAbsolutePath() : com.igexin.push.core.b.m);
        sb.append(",md5=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",result=");
        sb.append(equals);
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", sb.toString());
        return equals;
    }

    private boolean a(File file, String str, long j) {
        boolean z = true;
        if (j <= 0 ? !com.opos.cmn.an.e.b.a.a(file) || !a(file, str) : j != com.opos.cmn.an.e.b.a.g(file) || !a(file, str)) {
            z = false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("verifyFileIntegrity filePath=");
        sb.append(file != null ? file.getAbsolutePath() : com.igexin.push.core.b.m);
        sb.append(",md5=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",contentLength=");
        sb.append(j);
        sb.append(",result=");
        sb.append(z);
        com.opos.cmn.an.f.a.b("DownloadEngineImpl", sb.toString());
        return z;
    }
}
