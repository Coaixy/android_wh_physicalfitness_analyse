package com.tianmu.biz.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.biz.listener.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AppPermissionsActivity extends Activity {

    /* renamed from: com.tianmu.biz.activity.AppPermissionsActivity$1, reason: invalid class name */
    public class AnonymousClass1 extends a {
        final AppPermissionsActivity d;

        public AnonymousClass1(AppPermissionsActivity appPermissionsActivity) {
            this.d = appPermissionsActivity;
        }

        @Override // com.tianmu.biz.listener.a
        public native void onSingleClick(View view);
    }

    public static native void start(@NonNull Context context, @NonNull String str, boolean z);

    @Override // android.app.Activity
    public native void onCreate(@Nullable Bundle bundle);
}
