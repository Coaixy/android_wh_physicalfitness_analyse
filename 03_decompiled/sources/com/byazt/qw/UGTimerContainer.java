package com.byazt.qw;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

@com.byazt.od.st(st = {0, 1, 650, 1543})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UGTimerContainer extends FrameLayout {
    public com.byazt.ut.st st;

    public UGTimerContainer(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        com.byazt.ut.st stVar = this.st;
        if (stVar != null) {
            if (i == 0) {
                stVar.st();
            } else {
                stVar.ix();
            }
        }
    }

    public void setTimerHolder(com.byazt.ut.st stVar) {
        this.st = stVar;
    }
}
