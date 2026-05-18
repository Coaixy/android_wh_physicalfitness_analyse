package com.byazt.cw;

import android.os.Handler;
import android.text.TextUtils;
import com.byazt.ku.dm;
import com.byazt.xe.m;

@com.byazt.od.st(st = {0, 1, 855, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public ix(Handler handler, long j, long j2) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String eb = dm.st().eb();
        if (TextUtils.isEmpty(eb) || "0".equals(eb)) {
            st(l());
            m.st("[DeviceIdTask] did is null, continue check.");
        } else {
            dm.l().st(eb);
            m.st("[DeviceIdTask] did is ".concat(String.valueOf(eb)));
        }
    }
}
