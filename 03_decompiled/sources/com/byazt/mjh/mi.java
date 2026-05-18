package com.byazt.mjh;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.amap.api.services.core.AMapException;
import com.byazt.brl.lg;
import com.byazt.dn.v;

@com.byazt.od.st(st = {0, 1, 1139, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends ix implements lg.st {
    public boolean sl;
    public Handler t;
    public int v;

    public mi(Context context) {
        super(context);
        this.v = 500;
        this.t = new lg(Looper.getMainLooper(), this);
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        this.v = com.byazt.brl.l.st(this.eb.get("delay"), 500);
        return st(this.ix, motionEvent);
    }

    private boolean st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        v vVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.t.sendEmptyMessageDelayed(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, this.v);
        } else {
            if (action == 1) {
                if (this.sl && (vVar = this.st) != null) {
                    vVar.st(this.ix, this.re, this.l.ix());
                    this.sl = false;
                    Handler handler = this.t;
                    if (handler != null) {
                        handler.removeMessages(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT);
                    }
                    return true;
                }
                Handler handler2 = this.t;
                if (handler2 != null) {
                    handler2.removeMessages(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT);
                }
                this.sl = false;
                return false;
            }
            if (action == 3) {
                Handler handler3 = this.t;
                if (handler3 != null) {
                    handler3.removeMessages(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT);
                }
                this.sl = false;
            }
        }
        return true;
    }

    @Override // com.byazt.brl.lg.st
    public void st(Message message) {
        if (message.what != 1102) {
            return;
        }
        this.sl = true;
        Handler handler = this.t;
        if (handler != null) {
            handler.removeMessages(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT);
        }
    }
}
