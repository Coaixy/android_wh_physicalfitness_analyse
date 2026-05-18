package com.byazt.syp;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.suh.jf;
import com.byazt.suh.lg;

@com.byazt.od.st(st = {0, 1, 760, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg {
    public jf st;

    @Override // com.byazt.suh.lg
    public void st(@NonNull Activity activity, @NonNull String[] strArr, jf jfVar) {
        this.st = jfVar;
        activity.requestPermissions(strArr, 1);
    }

    @Override // com.byazt.suh.lg
    public boolean st(@Nullable Context context, @NonNull String str) {
        return (context == null || str == null || context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) ? false : true;
    }

    @Override // com.byazt.suh.lg
    public void st(@NonNull Activity activity, int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        jf jfVar;
        if (iArr.length <= 0 || (jfVar = this.st) == null) {
            return;
        }
        int i2 = iArr[0];
        if (i2 == -1) {
            jfVar.st(strArr[0]);
        } else if (i2 == 0) {
            jfVar.st();
        }
    }
}
