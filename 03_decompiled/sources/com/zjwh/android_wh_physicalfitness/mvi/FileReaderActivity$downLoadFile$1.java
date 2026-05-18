package com.zjwh.android_wh_physicalfitness.mvi;

import androidx.core.app.NotificationCompat;
import com.cdo.oaps.ad.OapsKey;
import com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/FileReaderActivity$downLoadFile$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/utils/okDownLoadFile/OkDownUtilListener;", "downComplete", "", "fail", "fileSizeListener", OapsKey.KEY_SIZE, "", NotificationCompat.CATEGORY_PROGRESS, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FileReaderActivity$downLoadFile$1 implements OkDownUtilListener {
    final /* synthetic */ File $filePath;
    final /* synthetic */ FileReaderActivity this$0;

    public FileReaderActivity$downLoadFile$1(FileReaderActivity fileReaderActivity, File file) {
        this.this$0 = fileReaderActivity;
        this.$filePath = file;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtilListener
    public void downComplete() {
        FileReaderActivity fileReaderActivity = this.this$0;
        String absolutePath = this.$filePath.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileReaderActivity.openFile(absolutePath);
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
