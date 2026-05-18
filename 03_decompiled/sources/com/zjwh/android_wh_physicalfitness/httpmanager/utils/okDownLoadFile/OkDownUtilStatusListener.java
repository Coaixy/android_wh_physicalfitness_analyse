package com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile;

import androidx.core.app.NotificationCompat;
import com.cdo.oaps.ad.OapsKey;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/utils/okDownLoadFile/OkDownUtilStatusListener;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/utils/okDownLoadFile/OkDownUtilListener;", "()V", "downComplete", "", "fail", "fileSizeListener", OapsKey.KEY_SIZE, "", NotificationCompat.CATEGORY_PROGRESS, "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class OkDownUtilStatusListener implements OkDownUtilListener {
    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
    public void downComplete() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
    public void fail() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
    public void fileSizeListener(int size) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
    public void progress(int progress) {
    }
}
