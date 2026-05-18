package com.byazt.ar;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.hv.i;
import com.byazt.iv.uh;
import com.byazt.od.st;
import com.byazt.tmb.zw;
import com.igexin.oppo.BuildConfig;

@st(st = {0, 1, 273, BuildConfig.VERSION_CODE})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class BaseThemeActivity extends Activity {
    public zw ut;

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        zw ix = uh.ix(getIntent());
        this.ut = ix;
        if (ix == null) {
            ax.ix("BaseLandingPageActivity", "物料为空,退出落地页!");
            com.byazt.vl.ax.st().st("meta_null", (Throwable) null);
        } else {
            if (!ix.mi() || (window = getWindow()) == null) {
                return;
            }
            window.addFlags(512);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        String stringExtra;
        super.onDestroy();
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("multi_process_materialmeta_key")) == null) {
            return;
        }
        i.st(stringExtra);
    }
}
