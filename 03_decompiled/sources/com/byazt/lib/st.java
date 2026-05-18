package com.byazt.lib;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 950, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String st = "GesThrough_";
    public List<MotionEvent> ix = new ArrayList();
    public Set<String> l = Collections.synchronizedSet(new HashSet());

    public void st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        if (lVar == null || motionEvent == null || this.ix == null) {
            return;
        }
        st(lVar.lg(), lVar.wy(), motionEvent);
    }

    public void st(View view, String str, MotionEvent motionEvent) {
        if (view == null || motionEvent == null || this.ix == null) {
            return;
        }
        this.st = "GesThrough_".concat(String.valueOf(str));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        if (motionEvent.getAction() == 0) {
            st();
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(i, i2);
        this.ix.add(obtain);
    }

    public boolean st(MotionEvent motionEvent) {
        if (motionEvent == null || this.l == null) {
            return false;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        return this.l.contains(motionEvent.getDownTime() + BundleUtil.UNDERLINE_TAG + pointerId);
    }

    public void st(com.byazt.lr.l lVar) {
        if (this.ix.isEmpty() || this.l == null || lVar == null || lVar.lg() == null || lVar.lg().getRootView() == null) {
            return;
        }
        st(lVar.lg());
    }

    public void st(View view) {
        if (this.ix.isEmpty() || this.l == null || view == null || view.getRootView() == null) {
            return;
        }
        final View rootView = view.getRootView();
        this.ix.size();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.lib.st.1
            @Override // java.lang.Runnable
            public void run() {
                for (MotionEvent motionEvent : st.this.ix) {
                    if (motionEvent != null) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        st.this.l.add(motionEvent.getDownTime() + BundleUtil.UNDERLINE_TAG + pointerId);
                        rootView.dispatchTouchEvent(motionEvent);
                        motionEvent.recycle();
                    }
                }
                st.this.st();
            }
        }, 300L);
    }

    public void st() {
        List<MotionEvent> list = this.ix;
        if (list != null) {
            list.clear();
        }
    }
}
