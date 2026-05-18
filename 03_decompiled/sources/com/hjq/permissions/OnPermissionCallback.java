package com.hjq.permissions;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface OnPermissionCallback {
    default void onDenied(@NonNull List<String> list, boolean z) {
    }

    void onGranted(@NonNull List<String> list, boolean z);
}
