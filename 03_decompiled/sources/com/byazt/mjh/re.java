package com.byazt.mjh;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.brl.lg;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1139, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends ix implements lg.st {
    public int ax;
    public int sl;
    public Handler t;
    public int v;

    public re(Context context) {
        super(context);
        this.sl = 0;
        this.t = new lg(Looper.getMainLooper(), this);
        this.ax = 0;
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        Map<String, String> map = this.eb;
        if (map != null) {
            int st = com.byazt.brl.l.st(map.get("loop"), 1);
            this.v = st;
            if (st <= 0) {
                this.ax = -1;
            } else {
                this.ax = st;
            }
            this.sl = com.byazt.brl.l.st(this.eb.get("duration"), 0);
        }
        this.t.sendEmptyMessageDelayed(1001, this.sl);
        return true;
    }

    @Override // com.byazt.brl.lg.st
    public void st(Message message) {
        int i;
        int i2;
        if (message.what != 1001) {
            return;
        }
        this.st.st(this.ix, this.re, this.l.ix());
        int i3 = this.ax - 1;
        this.ax = i3;
        if (i3 < 0 && (i2 = this.sl) != 0) {
            this.t.sendEmptyMessageDelayed(1001, i2);
        } else if (i3 > 0 && (i = this.sl) != 0) {
            this.t.sendEmptyMessageDelayed(1001, i);
        } else {
            this.t.removeMessages(1001);
        }
    }
}
