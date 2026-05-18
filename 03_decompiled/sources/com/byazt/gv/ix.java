package com.byazt.gv;

import android.util.Pair;
import com.alibaba.idst.nui.FileUtil;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 729, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements com.byazt.xs.ix, com.byazt.xs.st {
    public final com.byazt.yk.st ix;
    public final boolean l;
    public com.byazt.yk.st st;

    public ix(com.byazt.yk.st stVar, boolean z) {
        this.st = stVar;
        this.ix = stVar;
        this.l = z;
    }

    private Pair<String, String> getType(String str) {
        if (str.contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
            String[] split = str.split("\\.");
            if (split.length >= 2) {
                return new Pair<>(split[0], split[1]);
            }
        }
        return new Pair<>("s", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(java.lang.String r2) {
        /*
            r1 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lb
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> Lb
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L12
            r2 = 0
            r1.st = r2
            return
        L12:
            com.byazt.yk.st r0 = r1.st
            if (r0 == 0) goto L1c
            int r0 = r0.type()
            if (r0 == r2) goto L2e
        L1c:
            java.lang.String r0 = "kv_store_factory"
            java.lang.Object r0 = com.byazt.zx.l.st(r0)
            com.byazt.ze.v r0 = (com.byazt.ze.v) r0
            if (r0 == 0) goto L2e
            com.byazt.yk.st r2 = r0.getEncrypt(r2)
            if (r2 == 0) goto L2e
            r1.st = r2
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gv.ix.st(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0147 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:14:0x0032, B:16:0x003b, B:17:0x0046, B:18:0x0053, B:20:0x0059, B:23:0x0065, B:26:0x006b, B:28:0x006f, B:29:0x0075, B:31:0x0079, B:32:0x007d, B:52:0x00f4, B:56:0x00fa, B:57:0x010f, B:59:0x0115, B:61:0x011f, B:62:0x0123, B:63:0x012f, B:64:0x013b, B:65:0x0147, B:66:0x00ab, B:69:0x00b5, B:72:0x00bf, B:75:0x00c9, B:78:0x00d4, B:81:0x00de), top: B:13:0x0032 }] */
    @Override // com.byazt.xs.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> st(java.io.File r18) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.gv.ix.st(java.io.File):java.util.Map");
    }

    @Override // com.byazt.xs.ix
    public void st(Map<String, Object> map, File file) throws IOException {
        FileWriter fileWriter;
        Throwable th;
        String str;
        String concat;
        if (file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        Properties properties = new Properties();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    concat = "ss.".concat(key);
                    value = jSONArray.toString();
                } else if (entry.getValue() instanceof Boolean) {
                    concat = "b.".concat(key);
                } else if (entry.getValue() instanceof Integer) {
                    concat = "i.".concat(key);
                } else if (entry.getValue() instanceof Long) {
                    concat = "l.".concat(key);
                } else if (entry.getValue() instanceof Float) {
                    concat = "f.".concat(key);
                } else if (entry.getValue() instanceof Double) {
                    concat = "f.".concat(key);
                } else {
                    concat = "s.".concat(key);
                }
                String valueOf = String.valueOf(value);
                if (this.l) {
                    concat = this.ix.encrypt(concat);
                }
                com.byazt.yk.st stVar = this.ix;
                if (stVar != null) {
                    valueOf = stVar.encrypt(valueOf);
                }
                properties.put(concat, valueOf);
            }
        }
        try {
            fileWriter = new FileWriter(file);
            try {
                com.byazt.yk.st stVar2 = this.ix;
                if (stVar2 != null) {
                    str = String.valueOf(stVar2.type());
                } else {
                    str = "0";
                }
                properties.put(".i.tt_ect", str);
                properties.store(fileWriter, (String) null);
                fileWriter.flush();
                try {
                    fileWriter.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                        throw th;
                    } catch (Exception unused3) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            fileWriter = null;
            th = th3;
        }
    }
}
