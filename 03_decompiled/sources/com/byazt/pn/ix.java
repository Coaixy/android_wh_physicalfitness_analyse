package com.byazt.pn;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ix {

    public interface st {
        Pair<Boolean, Boolean> st(View view, MotionEvent motionEvent);
    }

    void setTag(int i, Object obj);

    void setTouchEventListener(st stVar);
}
