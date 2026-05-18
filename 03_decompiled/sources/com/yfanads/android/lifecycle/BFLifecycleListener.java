package com.yfanads.android.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Keep;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface BFLifecycleListener extends LifecycleListener {
    @Override // com.yfanads.android.lifecycle.LifecycleListener
    @Keep
    default void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    @Keep
    default void onActivityDestroyed(Activity activity) {
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    @Keep
    default void onActivityPaused(Activity activity) {
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    @Keep
    default void onActivityResumed(Activity activity) {
    }
}
