package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.amap.api.col.p0003nsl.nt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import top.zibin.luban.OnCompressListener;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/HeadImgViewerBoxActivity$onActivityResult$1", "Ltop/zibin/luban/OnCompressListener;", "onError", "", nt.h, "", "onStart", "onSuccess", "file", "Ljava/io/File;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadImgViewerBoxActivity$onActivityResult$1 implements OnCompressListener {
    final /* synthetic */ HeadImgViewerBoxActivity this$0;

    public HeadImgViewerBoxActivity$onActivityResult$1(HeadImgViewerBoxActivity headImgViewerBoxActivity) {
        this.this$0 = headImgViewerBoxActivity;
    }

    @Override // top.zibin.luban.OnCompressListener
    public void onError(@NotNull Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        e.printStackTrace();
        this.this$0.dismissLoadingDialog();
        ToastUtil.show(R.string.msg_set_pic_error);
    }

    @Override // top.zibin.luban.OnCompressListener
    public void onStart() {
        HeadImgViewerBoxActivity headImgViewerBoxActivity = this.this$0;
        headImgViewerBoxActivity.showDialog(headImgViewerBoxActivity.getString(R.string.txt_saving_record));
    }

    @Override // top.zibin.luban.OnCompressListener
    public void onSuccess(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.this$0.uploadFile(file);
    }
}
