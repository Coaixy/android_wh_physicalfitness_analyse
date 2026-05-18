package com.byazt.fj;

import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.kuaishou.weapon.p0.t;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1728, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    private static JSONObject ix(List<st> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        for (st stVar : list) {
            if (stVar != null) {
                arrayList.add(st(stVar.ix()));
                arrayList2.add(String.valueOf(stVar.st()));
            }
        }
        st(jSONObject, "sign", arrayList, false);
        st(jSONObject, "subject", arrayList2, false);
        return jSONObject;
    }

    @DungeonFlag
    private static String st(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static void st(JSONObject jSONObject, String str, List<String> list, boolean z) {
        if (jSONObject == null || list == null || list.isEmpty()) {
            return;
        }
        if (z) {
            try {
                jSONObject.put(str + "Size", list.size());
            } catch (JSONException unused) {
                return;
            }
        }
        jSONObject.put(str, eb.st(list));
    }

    private static JSONObject st(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : list) {
            if (str.endsWith(PictureMimeType.PNG)) {
                arrayList2.add(str.substring(0, str.lastIndexOf(PictureMimeType.PNG)));
            } else if (str.endsWith(".xml")) {
                arrayList.add(str.substring(0, str.lastIndexOf(".xml")));
            } else {
                arrayList3.add(str);
            }
        }
        st(jSONObject, "xml", arrayList, true);
        st(jSONObject, "png", arrayList2, true);
        st(jSONObject, "other", arrayList3, true);
        return jSONObject;
    }

    public static long st(long j, InputStream inputStream) throws IOException {
        if (j != -1) {
            return j;
        }
        byte[] bArr = new byte[8192];
        long j2 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return j2;
            }
            j2 += read;
        }
    }

    private static void st(File file, List<st> list) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, t.k);
            try {
                ix st = l.st(randomAccessFile, 0L, randomAccessFile.length());
                list.addAll(com.byazt.kh.st.st(st, com.byazt.ik.st.st(st)));
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x027b, code lost:
    
        if (r10 != null) goto L137;
     */
    @com.bytedance.component.sdk.annotation.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject st(java.io.File r23) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.fj.re.st(java.io.File):org.json.JSONObject");
    }
}
