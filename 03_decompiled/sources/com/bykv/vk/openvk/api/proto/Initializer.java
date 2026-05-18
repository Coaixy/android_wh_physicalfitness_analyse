package com.bykv.vk.openvk.api.proto;

import android.annotation.TargetApi;
import android.content.Context;

@TargetApi(24)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface Initializer {
    Manager getManager();

    void init(Context context, ValueSet valueSet);

    boolean isInitSuccess();
}
