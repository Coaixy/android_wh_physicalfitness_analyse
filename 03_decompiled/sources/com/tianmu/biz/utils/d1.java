package com.tianmu.biz.utils;

import android.text.TextUtils;
import android.widget.Toast;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d1 {
    public static void a(String str) {
        if (TianmuSDK.getInstance().getContext() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Toast.makeText(TianmuSDK.getInstance().getContext(), str, 0).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
