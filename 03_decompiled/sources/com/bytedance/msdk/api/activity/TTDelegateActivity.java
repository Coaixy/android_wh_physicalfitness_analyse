package com.bytedance.msdk.api.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.cm.ix;
import com.byazt.rs.eb;
import com.byazt.rs.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTDelegateActivity extends Activity {
    private Intent st;

    @com.byazt.od.st(st = {0, 86, 1295, 1296, MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, 1005})
    public static class st implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    private void ix() {
        try {
            int intExtra = this.st.getIntExtra("type", 0);
            if (intExtra == 1) {
                st(intExtra, this.st.getIntArrayExtra("permissions"));
                return;
            }
            if (intExtra == 2) {
                st(this.st.getStringExtra("permission_id_key"), this.st.getStringArrayExtra("permission_content_key"));
            } else if (intExtra != 3) {
                finish();
            } else {
                st(intExtra, (int[]) null);
            }
        } catch (Exception unused) {
            finish();
        }
    }

    private void st() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        st();
        this.st = getIntent();
        if (ix.getContext() == null) {
            ix.st(this);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (ix.getContext() == null) {
            ix.st(this);
        }
        try {
            setIntent(intent);
            this.st = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        eb.st().st(this, strArr, iArr);
        com.byazt.orw.eb.k(new st());
        finish();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (getIntent() != null) {
            ix();
        }
    }

    private void st(final String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            try {
                eb.st().st(this, strArr, new re() { // from class: com.bytedance.msdk.api.activity.TTDelegateActivity.1
                    @Override // com.byazt.rs.re
                    public void st() {
                        com.byazt.rs.st.st(str);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.byazt.rs.re
                    public void st(String str2) {
                        com.byazt.rs.st.st(str, str2);
                        TTDelegateActivity.this.finish();
                    }
                });
                return;
            } catch (Exception unused) {
                finish();
                return;
            }
        }
        finish();
    }

    private void st(int i, int[] iArr) {
        try {
            ArrayList arrayList = new ArrayList();
            if (i != 1) {
                if (i == 3) {
                    arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                    arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                    arrayList.add("android.permission.READ_PHONE_STATE");
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if (iArr != null && iArr.length > 0) {
                for (int i2 : iArr) {
                    if (i2 == 1) {
                        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                    } else if (i2 == 2) {
                        arrayList.add("android.permission.READ_PHONE_STATE");
                    } else if (i2 == 3) {
                        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            }
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            eb.st().st(this, strArr, new re() { // from class: com.bytedance.msdk.api.activity.TTDelegateActivity.2
                @Override // com.byazt.rs.re
                public void st() {
                    com.byazt.orw.ix.st("TMe", "-------=----- onGranted");
                    com.byazt.orw.eb.k(new st());
                    TTDelegateActivity.this.finish();
                }

                @Override // com.byazt.rs.re
                public void st(String str) {
                    com.byazt.orw.ix.st("TMe", "-------=----- onDenied: ".concat(String.valueOf(str)));
                    "android.permission.READ_PHONE_STATE".equals(str);
                    com.byazt.orw.eb.k(new st());
                    TTDelegateActivity.this.finish();
                }
            });
        } catch (Exception unused) {
            finish();
        }
    }
}
