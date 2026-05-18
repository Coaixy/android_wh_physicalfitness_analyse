package com.byazt.r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ix<T> extends com.byazt.sy.st {

    public enum st {
        hideCloseBtn,
        alwayShowBackBtn,
        alwayShowMediaView,
        fixedSize,
        hideBackBtn,
        hideTopMoreBtn
    }

    void ix();

    View l();

    void st();

    void st(int i);

    void st(Drawable drawable);

    void st(T t, WeakReference<Context> weakReference, boolean z);

    void st(boolean z);
}
