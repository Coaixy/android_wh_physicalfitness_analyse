package com.byazt.yt;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

@com.byazt.od.st(st = {0, 1, 66, 479})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class PlayableEndcardFrameLayout extends FrameLayout {
    public int ix;
    public st st;

    public interface st {
        void st();
    }

    public PlayableEndcardFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2 && Math.abs(this.ix - y) > 100) {
                st();
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.ix = y;
        return super.dispatchTouchEvent(motionEvent);
    }

    public void st(st stVar) {
        this.st = stVar;
    }

    private void st() {
        st stVar = this.st;
        if (stVar != null) {
            stVar.st();
        }
    }
}
