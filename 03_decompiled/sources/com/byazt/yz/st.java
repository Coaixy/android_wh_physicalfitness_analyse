package com.byazt.yz;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.ku.dm;
import com.byazt.xe.e;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1783, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile st st;
    public volatile Context ix;

    private st(@NonNull Context context) {
        this.ix = context;
    }

    public static st st() {
        if (st == null) {
            st = new st(dm.k());
        }
        return st;
    }

    public void ix(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String st2 = ix.st(dm.st().st());
            String st3 = com.byazt.xe.k.st(com.byazt.xe.dm.st(this.ix), com.byazt.xe.dm.ix(), st2, jSONObject, ix.ix());
            jSONObject.put("upload_scene", "direct");
            if (ix.st(st2, jSONObject.toString()).st()) {
                com.byazt.xe.k.st(st3);
            }
        } catch (Throwable unused) {
        }
    }

    public void l(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        e.st(new Runnable() { // from class: com.byazt.yz.st.1
            @Override // java.lang.Runnable
            public void run() {
                String st2 = ix.st(dm.st().st());
                try {
                    jSONObject.put("upload_scene", "direct");
                } catch (JSONException e) {
                    ax.st(e);
                }
                ix.st(st2, jSONObject.toString());
            }
        });
    }

    @Nullable
    public String st(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                return com.byazt.xe.k.st(com.byazt.xe.dm.st(this.ix), com.byazt.xe.dm.st(), ix.st(dm.st().st()), jSONObject, ix.st());
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
