package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface PermissionDelegate {
    Intent getPermissionIntent(@NonNull Context context, @NonNull String str);

    boolean isDoNotAskAgainPermission(@NonNull Activity activity, @NonNull String str);

    boolean isGrantedPermission(@NonNull Context context, @NonNull String str);
}
