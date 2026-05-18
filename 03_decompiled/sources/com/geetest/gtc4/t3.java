package com.geetest.gtc4;

import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class t3 {
    public static void a(final int i, SharedPreferences sharedPreferences) {
        s3 s3Var = new s3() { // from class: zt1
            @Override // com.geetest.gtc4.s3
            public final void a(SharedPreferences.Editor editor) {
                editor.putInt("gt_scr_st", i);
            }
        };
        SharedPreferences.Editor edit = sharedPreferences.edit();
        s3Var.a(edit);
        edit.apply();
    }

    public static void a(SharedPreferences sharedPreferences) {
        s3 s3Var = new s3() { // from class: yt1
            @Override // com.geetest.gtc4.s3
            public final void a(SharedPreferences.Editor editor) {
                editor.remove("gt_scr_st");
            }
        };
        SharedPreferences.Editor edit = sharedPreferences.edit();
        s3Var.a(edit);
        edit.apply();
    }
}
