package com.byazt.iy;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.mi;
import com.byazt.hv.dm;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.iv.v;
import com.byazt.yk.l;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kuaishou.weapon.p0.t;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.RENAME_EXCEPTION, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    private boolean eb(String str) {
        File[] listFiles;
        long lastModified;
        File file = new File(str);
        boolean z = true;
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                String name = file2.getName();
                if (name.startsWith("._tt_")) {
                    try {
                        lastModified = Long.parseLong(name.substring(5));
                    } catch (Throwable unused) {
                        lastModified = file2.lastModified();
                    }
                    if (uh.st(lastModified, System.currentTimeMillis())) {
                        z = false;
                    } else {
                        file2.delete();
                    }
                }
            }
        }
        if (z) {
            new File(file, "._tt_" + System.currentTimeMillis()).mkdirs();
        }
        return z;
    }

    private void ix(JSONObject jSONObject, String str) {
        FileOutputStream fileOutputStream;
        byte[] k = k(jSONObject.toString());
        if (k == null || k.length <= 0) {
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(new File(com.byazt.nt.ix.st(jf.getContext()), new File(str).getName()));
            try {
                fileOutputStream.write(k);
                com.byazt.mo.ix.st(fileOutputStream);
            } catch (Throwable unused) {
                com.byazt.mo.ix.st(fileOutputStream);
            }
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
    }

    private byte[] k(String str) {
        byte[] bytes = com.byazt.hd.st.ix(str).getBytes(StandardCharsets.UTF_8);
        if (bytes == null || bytes.length <= 0) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(bytes.length + 1);
        allocate.put((byte) 3);
        allocate.put(bytes);
        return allocate.array();
    }

    private JSONObject l(String str) {
        byte[] k = mi.k(new File(com.byazt.nt.ix.st(jf.getContext()), new File(str).getName()));
        if (k == null) {
            return null;
        }
        try {
            String st = st(k);
            if (st != null) {
                return new JSONObject(st);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return null;
    }

    private boolean st(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return j2 == 0 ? !uh.st(j, currentTimeMillis) : currentTimeMillis - j >= j2;
    }

    public void st(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject st;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("id_conf")) == null) {
            return;
        }
        try {
            l st2 = com.byazt.hv.ix.st();
            long j = st2.getLong("last_gather_id_time", 0L);
            long optLong = optJSONObject.optLong("delt", 0L);
            if (j <= 0 || st(j, optLong)) {
                String optString = optJSONObject.optString("store");
                int optInt = optJSONObject.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL, 0);
                if (optInt != 1) {
                    if (optInt != 2) {
                        if (optInt != 4) {
                            return;
                        }
                        File file = new File(optString);
                        File file2 = new File(com.byazt.nt.ix.st(jf.getContext()), file.getName());
                        if (file2.exists()) {
                            file2.delete();
                        }
                        st(file);
                    }
                    st = null;
                } else {
                    st = st(optString);
                }
                int optInt2 = optJSONObject.optInt("upload", 0);
                if (optInt2 > 0) {
                    st2.put("last_gather_id_time", System.currentTimeMillis());
                    File file3 = new File(optString);
                    st.put("c_r", file3.canRead());
                    st.put("c_w", file3.canWrite());
                    st.put(t.t, optString);
                    st(optString, st, optInt2 == 2);
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @DungeonFlag
    private JSONObject ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        JSONObject l = l(str);
        if (file.exists() && file.isDirectory() && file.canRead()) {
            HashMap hashMap = new HashMap();
            st(file, str, hashMap);
            if (hashMap.size() == 0) {
                return l;
            }
            if (l == null) {
                l = new JSONObject();
            }
            JSONObject optJSONObject = l.optJSONObject("aid");
            try {
                if (optJSONObject == null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        l.put("aid", jSONObject);
                    } catch (JSONException unused) {
                    }
                    optJSONObject = jSONObject;
                } else {
                    for (Map.Entry<String, Set<String>> entry : hashMap.entrySet()) {
                        JSONArray optJSONArray = optJSONObject.optJSONArray(entry.getKey());
                        if (optJSONArray != null) {
                            Set<String> value = entry.getValue();
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                String optString = optJSONArray.optString(i);
                                if (!TextUtils.isEmpty(optString)) {
                                    value.add(optString);
                                }
                            }
                        }
                    }
                }
            } catch (JSONException unused2) {
            }
            for (Map.Entry<String, Set<String>> entry2 : hashMap.entrySet()) {
                String key = entry2.getKey();
                Set<String> value2 = entry2.getValue();
                if (!TextUtils.isEmpty(key) && value2 != null && value2.size() != 0) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> it = value2.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        optJSONObject.put(key, jSONArray);
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            }
        }
        return l;
    }

    private void st(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        st(file2);
                    }
                }
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    private JSONObject st(String str) throws JSONException {
        String st = v.st();
        if (TextUtils.isEmpty(st)) {
            return null;
        }
        String str2 = (!f.eb() ? 1 : 0) + st;
        JSONObject ix = ix(str);
        if (ix == null) {
            ix = new JSONObject();
        }
        JSONObject optJSONObject = ix.optJSONObject("aid");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            ix.putOpt("aid", optJSONObject);
        }
        String packageName = jf.getContext().getPackageName();
        if (packageName == null) {
            packageName = dm.iy().i();
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray(packageName);
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
            optJSONObject.put(packageName, optJSONArray);
        }
        int i = 0;
        while (true) {
            if (i >= optJSONArray.length()) {
                i = -1;
                break;
            }
            if (TextUtils.equals(optJSONArray.optString(i), str2)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            optJSONArray.put(str2);
        }
        ix(ix, str);
        st(optJSONObject, str);
        return ix;
    }

    @DungeonFlag
    private void st(JSONObject jSONObject, String str) {
        File file = new File(str);
        if (file.exists()) {
            if (!file.canWrite()) {
                return;
            }
        } else if (!file.mkdirs()) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONArray optJSONArray = jSONObject.optJSONArray(next);
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (!TextUtils.isEmpty(optString)) {
                        byte[] k = k(next + "/" + optString);
                        if (k != null) {
                            File file2 = new File(str, st.st(k, 20));
                            if (file2.isFile()) {
                                file2.delete();
                            }
                            file2.mkdirs();
                            file2.getAbsolutePath();
                        }
                    }
                }
            }
        }
    }

    private void st(File file, String str, Map<String, Set<String>> map) {
        if (file == null || !file.exists() || !file.canRead() || file.getName().startsWith("._tt_")) {
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length != 0) {
                for (File file2 : listFiles) {
                    if (!file2.getName().startsWith("._tt_") && file2.isDirectory()) {
                        st(file2, str, map);
                        file2.delete();
                    }
                }
                return;
            }
            file.delete();
            String absolutePath = file.getAbsolutePath();
            if (absolutePath.length() <= str.length()) {
                return;
            }
            try {
                String st = st(st.st(absolutePath.substring(str.length() + 1)));
                if (st == null) {
                    return;
                }
                String[] split = st.split("/");
                if (split.length != 2) {
                    return;
                }
                String str2 = split[0];
                String str3 = split[1];
                Set<String> set = map.get(str2);
                if (set == null) {
                    set = new HashSet<>();
                    map.put(str2, set);
                }
                set.add(str3);
                return;
            } catch (JSONException unused) {
                return;
            }
        }
        try {
            file.delete();
        } catch (Throwable unused2) {
        }
    }

    private String st(byte[] bArr) throws JSONException {
        byte b = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        if (b == 3) {
            return com.byazt.hd.st.l(new String(bArr2));
        }
        return null;
    }

    private void st(String str, JSONObject jSONObject, boolean z) {
        if (z || eb(str)) {
            st(str, jSONObject);
        }
    }

    private void st(String str, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            jSONObject = ix(str);
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("aid");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            HashSet hashSet = new HashSet();
            int i = 0;
            while (keys.hasNext()) {
                i++;
                JSONArray optJSONArray = optJSONObject.optJSONArray(keys.next());
                if (optJSONArray != null) {
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        String optString = optJSONArray.optString(i2);
                        if (!TextUtils.isEmpty(optString)) {
                            hashSet.add(optString);
                        }
                    }
                }
            }
            try {
                jSONObject.put(OapsKey.KEY_SIZE, i);
                if (!hashSet.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    jSONObject.put("all", jSONArray);
                }
            } catch (JSONException unused) {
            }
        }
        com.byazt.vl.ax.st().st("s_d_i_c", jSONObject);
    }
}
