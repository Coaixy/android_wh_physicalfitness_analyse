package com.byazt.iv;

import android.content.Intent;
import com.cdo.oaps.ad.OapsKey;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {
    public static volatile e st;
    public com.byazt.yk.l ix;

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yk.l ix() {
        if (this.ix == null) {
            this.ix = vr.st("hide_recent_activity_recorder");
        }
        return this.ix;
    }

    public static e st() {
        if (st == null) {
            synchronized (e.class) {
                try {
                    if (st == null) {
                        st = new e();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(Intent intent) {
        final boolean z = (intent.getFlags() & 8388608) == 8388608;
        com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.e.1
            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                int i2 = e.this.ix().get("all_activity_count", 0) + 1;
                if (z) {
                    int i3 = e.this.ix().get("hide_activity_count", 0) + 1;
                    if (i3 >= 10) {
                        e.this.st(i2);
                        i2 = 0;
                    } else {
                        i = i3;
                    }
                    e.this.ix().put("hide_activity_count", i);
                }
                e.this.ix().put("all_activity_count", i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final int i) {
        try {
            com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.iv.e.2
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(OapsKey.KEY_ACTIVE_CODE, i);
                    return com.byazt.ir.ix.ix().st("hide_activity_record").ix(jSONObject.toString());
                }
            }, "hide_activity_record");
        } catch (Throwable unused) {
        }
    }
}
