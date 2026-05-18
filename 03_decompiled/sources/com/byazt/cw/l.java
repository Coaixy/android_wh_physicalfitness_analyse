package com.byazt.cw;

import android.content.Context;
import android.os.Handler;
import com.byazt.xe.m;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 855, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l {
    public List<st> st;

    private l(Handler handler, Context context) {
        ArrayList arrayList = new ArrayList(3);
        this.st = arrayList;
        arrayList.add(new ix(handler, 0L, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS));
    }

    public static l st(Handler handler, Context context) {
        return new l(handler, context);
    }

    public void st() {
        m.st("[ScheduleTaskManager] execute, task size=" + this.st.size());
        Iterator<st> it = this.st.iterator();
        while (it.hasNext()) {
            try {
                it.next().st();
            } catch (Throwable unused) {
            }
        }
    }
}
