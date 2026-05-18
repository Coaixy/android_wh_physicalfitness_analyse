package com.byazt.fd;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.hihealth.HiHealthActivities;

@com.byazt.od.st(st = {0, 1, 258, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static volatile l st;

    private l() {
    }

    public static l st() {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public k st(View view, com.byazt.ft.st stVar) {
        if (stVar == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(stVar.lg())) {
            return new v(view, stVar);
        }
        if ("translate".equals(stVar.lg())) {
            return new ek(view, stVar);
        }
        if ("ripple".equals(stVar.lg())) {
            return new dm(view, stVar);
        }
        if ("marquee".equals(stVar.lg())) {
            return new mi(view, stVar);
        }
        if ("waggle".equals(stVar.lg())) {
            return new e(view, stVar);
        }
        if ("shine".equals(stVar.lg())) {
            return new sl(view, stVar);
        }
        if (HiHealthActivities.SWING.equals(stVar.lg())) {
            return new ax(view, stVar);
        }
        if ("fade".equals(stVar.lg())) {
            return new st(view, stVar);
        }
        if ("rubIn".equals(stVar.lg())) {
            return new m(view, stVar);
        }
        if ("rotate".equals(stVar.lg())) {
            return new lg(view, stVar);
        }
        if ("cutIn".equals(stVar.lg())) {
            return new re(view, stVar);
        }
        if ("stretch".equals(stVar.lg())) {
            return new t(view, stVar);
        }
        if ("bounce".equals(stVar.lg())) {
            return new eb(view, stVar);
        }
        return null;
    }
}
