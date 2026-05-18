package com.obs.services.internal.task;

import com.obs.services.exception.ObsException;
import com.obs.services.model.TaskCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LazyTaksCallback<K, V> implements TaskCallback<K, V> {
    @Override // com.obs.services.model.TaskCallback
    public void onException(ObsException obsException, V v) {
    }

    @Override // com.obs.services.model.TaskCallback
    public void onSuccess(K k) {
    }
}
