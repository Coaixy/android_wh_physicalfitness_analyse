package com.byazt.hd;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 874, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ab extends Handler {
    public WeakReference<st> st;

    public interface st {
        void st(Message message);
    }

    public ab(st stVar) {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        if (stVar != null) {
            this.st = new WeakReference<>(stVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        st stVar;
        WeakReference<st> weakReference = this.st;
        if (weakReference == null || (stVar = weakReference.get()) == null || message == null) {
            return;
        }
        stVar.st(message);
    }

    public ab(Looper looper, st stVar) {
        super(looper);
        if (stVar != null) {
            this.st = new WeakReference<>(stVar);
        }
    }
}
