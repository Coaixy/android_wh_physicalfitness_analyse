package com.hihonor.adsdk.base.permission;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class PermissionActivity extends com.hihonor.adsdk.base.widget.base.a {
    private static final String hnadse = "PermissionActivity";
    private static final int hnadsf = 0;

    private native void hnadsb();

    @Override // com.hihonor.adsdk.base.widget.base.a
    public native boolean hnadsa(Intent intent);

    @Override // com.hihonor.adsdk.base.widget.base.a
    public native void hnadsb(@Nullable Bundle bundle);

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr);
}
