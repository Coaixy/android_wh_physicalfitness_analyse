package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.os.Handler;
import android.os.Looper;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "message", "", "data", "onSuccess", "result", "(Ljava/lang/Integer;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetMyRunningGoalDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetMyRunningGoalDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,603:1\n1#2:604\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1 implements HttpCallback<Integer> {
    final /* synthetic */ String $displayValue;
    final /* synthetic */ int $goalsType;
    final /* synthetic */ int $goalsValue;
    final /* synthetic */ SetMyRunningGoalDialog.Builder this$0;

    public SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1(SetMyRunningGoalDialog.Builder builder, int i, int i2, String str) {
        this.this$0 = builder;
        this.$goalsType = i;
        this.$goalsValue = i2;
        this.$displayValue = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$2(SetMyRunningGoalDialog.Builder this$0, int i, int i2, Integer num, String displayValue) {
        MyRunningGoalStore.RunType runType;
        Function2 function2;
        MyRunningGoalStore.RunType runType2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(displayValue, "$displayValue");
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        runType = this$0.runType;
        myRunningGoalStore.save(runType, i, i2);
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                int intValue = num.intValue();
                runType2 = this$0.runType;
                myRunningGoalStore.saveGid(runType2, intValue);
            }
        }
        String str = "distance";
        if (i != 1) {
            if (i == 2) {
                str = "duration";
            } else if (i == 3) {
                str = MyRunningGoalStore.TYPE_PACE;
            } else if (i == 4) {
                str = MyRunningGoalStore.TYPE_PACE_CALORIE;
            }
        }
        function2 = this$0.onConfirm;
        if (function2 != null) {
            function2.invoke(str, displayValue);
        }
        this$0.dismiss();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable final Integer result) {
        Handler handler = new Handler(Looper.getMainLooper());
        final SetMyRunningGoalDialog.Builder builder = this.this$0;
        final int i = this.$goalsType;
        final int i2 = this.$goalsValue;
        final String str = this.$displayValue;
        handler.post(new Runnable() { // from class: ss0
            @Override // java.lang.Runnable
            public final void run() {
                SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1.onSuccess$lambda$2(SetMyRunningGoalDialog.Builder.this, i, i2, result, str);
            }
        });
    }
}
