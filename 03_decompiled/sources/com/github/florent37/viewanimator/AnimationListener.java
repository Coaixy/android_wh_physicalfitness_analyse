package com.github.florent37.viewanimator;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class AnimationListener {

    public interface Start {
        void onStart();
    }

    public interface Stop {
        void onStop();
    }

    public interface Update<V extends View> {
        void update(V v, float f);
    }

    private AnimationListener() {
    }
}
