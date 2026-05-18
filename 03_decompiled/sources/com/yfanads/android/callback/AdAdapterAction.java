package com.yfanads.android.callback;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface AdAdapterAction {
    void destroy(String str);

    void loadOnly(Context context);

    void show(Activity activity, ViewGroup viewGroup);

    void show(Activity activity, int... iArr);
}
