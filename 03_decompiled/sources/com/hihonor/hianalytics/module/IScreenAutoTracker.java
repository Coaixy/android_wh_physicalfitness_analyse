package com.hihonor.hianalytics.module;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface IScreenAutoTracker {
    @Nullable
    Map<String, String> getTrackProperties();

    default String getTrackerId() {
        String str;
        String f = SystemUtils.f();
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(f)) {
            str = "";
        } else {
            str = f + "/";
        }
        sb.append(str);
        sb.append(getClass().getName());
        return sb.toString();
    }
}
