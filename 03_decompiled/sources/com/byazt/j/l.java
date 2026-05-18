package com.byazt.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.xe.m;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 172, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l {
    public Context st;

    public l(Context context) {
        this.st = context;
    }

    private void ix() {
        File[] st = st(com.byazt.xe.dm.st(this.st), ".npth");
        if (st == null) {
            return;
        }
        Arrays.sort(st, Collections.reverseOrder());
        for (int i = 0; i < st.length && i < 50; i++) {
            File file = st[i];
            try {
                if (com.byazt.te.st.st().st(file.getAbsolutePath())) {
                    com.byazt.xe.k.st(file);
                } else {
                    com.byazt.ja.l l = com.byazt.xe.k.l(file.getAbsolutePath());
                    if (l != null && l.ix() != null) {
                        JSONObject ix = l.ix();
                        st(file.getName(), ix);
                        l.ix().put("upload_scene", "launch_scan");
                        if (com.byazt.yz.ix.st(l.st(), ix.toString(), l.l()).st() && !com.byazt.xe.k.st(file)) {
                            com.byazt.te.st.st().st(com.byazt.p.st.st(file.getAbsolutePath()));
                        }
                    }
                }
            } catch (Exception e) {
                m.ix(e);
            }
        }
    }

    public void st(boolean z) {
        st();
        if (z) {
            ix();
        }
    }

    private void st() {
        try {
            SharedPreferences ix = com.byazt.nt.ix.ix(this.st, "npth", 0);
            long j = ix.getLong("history_time", -1L);
            if (j < 0) {
                ix.edit().putLong("history_time", System.currentTimeMillis()).apply();
            } else if (System.currentTimeMillis() - j > 86400000) {
                com.byazt.xe.k.st(com.byazt.xe.dm.ix(this.st));
                ix.edit().putLong("history_time", System.currentTimeMillis()).apply();
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private com.byazt.ku.l st(String str, JSONObject jSONObject) {
        if (jSONObject == null && TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("launch_")) {
            return com.byazt.ku.l.LAUNCH;
        }
        if (str.startsWith("anr_")) {
            return com.byazt.ku.l.ANR;
        }
        if (str.startsWith("java_")) {
            if (jSONObject.optInt("is_dart") == 1) {
                return com.byazt.ku.l.DART;
            }
            if (jSONObject.optInt("isJava") == 1) {
                return com.byazt.ku.l.JAVA;
            }
        }
        return null;
    }

    @Nullable
    private File[] st(File file, String str) {
        if (!file.exists()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return file.listFiles();
        }
        return file.listFiles(new FilenameFilter() { // from class: com.byazt.j.l.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2 != null && str2.endsWith(".npth");
            }
        });
    }
}
