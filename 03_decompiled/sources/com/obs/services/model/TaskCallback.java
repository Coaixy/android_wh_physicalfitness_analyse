package com.obs.services.model;

import com.obs.services.exception.ObsException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface TaskCallback<K, V> {
    void onException(ObsException obsException, V v);

    void onSuccess(K k);
}
