package defpackage;

import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import org.xutils.DbManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* synthetic */ class md0 implements DbManager.DbUpgradeListener {
    @Override // org.xutils.DbManager.DbUpgradeListener
    public final void onUpgrade(DbManager dbManager, int i, int i2) {
        MyApplication.initPublicApplication$lambda$1(dbManager, i, i2);
    }
}
