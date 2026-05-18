package com.tianmu.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.tianmu.glide.manager.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements c {
    @Override // com.tianmu.glide.manager.c
    @NonNull
    public b a(@NonNull Context context, @NonNull b.a aVar) {
        return ContextCompat.checkSelfPermission(context, com.kuaishou.weapon.p0.g.b) == 0 ? new d(context, aVar) : new n();
    }
}
