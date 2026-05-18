package com.obs.services.internal;

import java.lang.Exception;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
interface ObsCallback<T, K extends Exception> {
    void onFailure(K k);

    void onSuccess(T t);
}
