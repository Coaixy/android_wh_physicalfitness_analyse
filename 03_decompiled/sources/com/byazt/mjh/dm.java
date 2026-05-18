package com.byazt.mjh;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.amap.api.services.core.AMapException;
import com.byazt.brl.lg;
import com.byazt.dn.v;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1139, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends ix implements lg.st {
    public Handler sl;
    public int v;

    public dm(Context context) {
        super(context);
        this.v = 500;
        this.sl = new lg(Looper.getMainLooper(), this);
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
        int action = motionEvent.getAction();
        if (action == 0) {
            this.sl.sendEmptyMessageDelayed(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR, this.v);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.sl.removeMessages(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR);
        return false;
    }

    @Override // com.byazt.brl.lg.st
    public void st(Message message) {
        if (message.what != 1101) {
            return;
        }
        v vVar = this.st;
        if (vVar != null) {
            vVar.st(this.ix, this.re, this.l.ix());
        }
        Handler handler = this.sl;
        if (handler != null) {
            handler.removeMessages(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR);
        }
    }
}
