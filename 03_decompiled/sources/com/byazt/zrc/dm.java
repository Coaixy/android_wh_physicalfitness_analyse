package com.byazt.zrc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 52, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends Handler {
    public final WeakReference<st> st;

    public interface st {
        void st(Message message);
    }

    public dm(Looper looper, st stVar) {
        super(looper);
        this.st = new WeakReference<>(stVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        st stVar = this.st.get();
        if (stVar == null || message == null) {
            return;
        }
        stVar.st(message);
    }
}
