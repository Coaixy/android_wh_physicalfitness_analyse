package com.byazt.vr;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.yyx.sl;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 188, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public void ix(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        com.byazt.zx.k.st(sl.getContext(), str, 0).edit().putString(str2, "").apply();
    }

    @NonNull
    public CopyOnWriteArrayList<com.byazt.bgu.st> st(String str, String str2) {
        CopyOnWriteArrayList<com.byazt.bgu.st> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = com.byazt.zx.k.st(sl.getContext(), str, 0).getString(str2, "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    com.byazt.bgu.st st = com.byazt.bgu.st.st(jSONObject.optJSONObject(keys.next()));
                    if (st != null) {
                        copyOnWriteArrayList.add(st);
                    }
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return copyOnWriteArrayList;
    }

    public void st(String str, String str2, CopyOnWriteArrayList<com.byazt.bgu.st> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator<com.byazt.bgu.st> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                com.byazt.bgu.st next = it.next();
                if (next != null) {
                    jSONObject.put(String.valueOf(next.ix), next.st());
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.zx.k.st(sl.getContext(), str, 0).edit().putString(str2, jSONObject.toString()).apply();
    }
}
