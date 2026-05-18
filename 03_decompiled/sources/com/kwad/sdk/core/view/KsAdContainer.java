package com.kwad.sdk.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import com.kwad.sdk.utils.al;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsAdContainer extends RelativeLayout {
    protected al.a aZN;

    public KsAdContainer(Context context) {
        super(context);
        this.aZN = new al.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            al.a aVar = new al.a(getWidth(), getHeight());
            this.aZN = aVar;
            aVar.j(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            this.aZN.k(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @MainThread
    public al.a getTouchCoords() {
        return this.aZN;
    }

    public KsAdContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aZN = new al.a();
    }

    public KsAdContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aZN = new al.a();
    }
}
