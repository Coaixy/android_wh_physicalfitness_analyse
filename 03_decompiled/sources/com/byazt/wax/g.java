package com.byazt.wax;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.hihonor.adsdk.base.g.j.e.a;

@com.byazt.od.st(st = {0, 1, 201, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class g {
    public final SharedPreferences st;

    @WorkerThread
    public g(Context context) {
        this.st = com.byazt.nt.ix.ix(context, "device_register_oaid_refine", 0);
    }

    @WorkerThread
    public void st(@Nullable q qVar) {
        if (qVar == null) {
            return;
        }
        this.st.edit().putString(a.hnadsw, qVar.ix().toString()).apply();
    }

    @Nullable
    @WorkerThread
    public q st() {
        return q.st(this.st.getString(a.hnadsw, ""));
    }
}
