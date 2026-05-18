package com.kwad.components.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.cc;
import java.util.concurrent.atomic.AtomicBoolean;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends View implements cc.a {
    private boolean auF;
    private boolean auG;
    private a auZ;
    private boolean ava;
    private final int avb;
    private View bU;
    private final cc bV;
    private final AtomicBoolean bW;

    public interface a {
        void fu();
    }

    public c(Context context, View view) {
        super(context);
        this.bV = new cc(this);
        this.bW = new AtomicBoolean(true);
        this.avb = (int) (com.kwad.sdk.core.config.e.JY() * 100.0f);
        this.bU = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    private void zJ() {
        if (this.auG) {
            this.bV.removeCallbacksAndMessages(null);
            this.auG = false;
        }
    }

    private void zK() {
        if (!this.ava || this.auG) {
            return;
        }
        this.auG = true;
        this.bV.sendEmptyMessage(1);
    }

    private void zO() {
        this.bW.getAndSet(false);
    }

    private void zP() {
        this.bW.getAndSet(true);
    }

    @Override // com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        a aVar;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (!cb.a(this.bU, this.avb, false)) {
                if (this.auF) {
                    return;
                }
                setNeedCheckingShow(true);
                return;
            } else {
                if (message.arg1 == 1000 && (aVar = this.auZ) != null) {
                    aVar.fu();
                }
                this.bV.sendEmptyMessageDelayed(2, 500L);
                return;
            }
        }
        com.kwad.sdk.core.d.c.d("EmptyView", "handleMsg MSG_CHECKING");
        if (this.auG) {
            if (!cb.a(this.bU, this.avb, false)) {
                this.bV.sendEmptyMessageDelayed(1, 500L);
                return;
            }
            zJ();
            Message obtainMessage = this.bV.obtainMessage();
            obtainMessage.what = 2;
            obtainMessage.arg1 = 1000;
            this.bV.sendMessageDelayed(obtainMessage, 1000L);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.kwad.sdk.core.d.c.d("EmptyView", "onAttachedToWindow:" + this);
        zK();
        this.auF = false;
        zO();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.kwad.sdk.core.d.c.d("EmptyView", "onDetachedFromWindow" + this);
        zJ();
        this.auF = true;
        zP();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.kwad.sdk.core.d.c.d("EmptyView", "onFinishTemporaryDetach:" + this.bU.getParent());
        zO();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.kwad.sdk.core.d.c.d("EmptyView", "onStartTemporaryDetach:" + this.bU.getParent());
        zP();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.kwad.sdk.core.d.c.d("EmptyView", "onWindowFocusChanged hasWindowFocus:" + z);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        com.kwad.sdk.core.d.c.d("EmptyView", "onWindowVisibilityChanged visibility:" + i);
    }

    public final void setNeedCheckingShow(boolean z) {
        this.ava = z;
        if (!z && this.auG) {
            zJ();
        } else {
            if (!z || this.auG) {
                return;
            }
            zK();
        }
    }

    public final void setViewCallback(a aVar) {
        this.auZ = aVar;
    }
}
