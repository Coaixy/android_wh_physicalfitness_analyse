package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.kwad.sdk.widget.KSFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class PhotoSpeedControlFrameLayout extends KSFrameLayout {
    private boolean aaa;
    private final List<GestureDetector> aab;

    public PhotoSpeedControlFrameLayout(Context context) {
        super(context);
        this.aaa = false;
        this.aab = new ArrayList();
    }

    public final void a(GestureDetector gestureDetector) {
        if (gestureDetector == null || this.aab.contains(gestureDetector)) {
            return;
        }
        this.aab.add(gestureDetector);
    }

    public final void b(GestureDetector gestureDetector) {
        if (gestureDetector != null) {
            this.aab.remove(gestureDetector);
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        Iterator<GestureDetector> it = this.aab.iterator();
        while (it.hasNext()) {
            dispatchTouchEvent = it.next().onTouchEvent(motionEvent) || dispatchTouchEvent;
        }
        return dispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.aaa) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        motionEvent.getAction();
        return true;
    }

    public void setIntercepted(boolean z) {
        this.aaa = z;
    }

    public PhotoSpeedControlFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aaa = false;
        this.aab = new ArrayList();
    }

    public PhotoSpeedControlFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aaa = false;
        this.aab = new ArrayList();
    }
}
