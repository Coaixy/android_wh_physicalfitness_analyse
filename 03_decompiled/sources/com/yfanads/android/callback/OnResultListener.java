package com.yfanads.android.callback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface OnResultListener<T> {
    void onFailed(int i, String str);

    void onSuccess(T t);
}
