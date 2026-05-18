package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyTiceBinding;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$upImg$action$1;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "file", "Ljava/io/File;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyTiceActivity$upImg$action$1 extends Lambda implements Function1<File, Job> {
    final /* synthetic */ List<ImageUploadItem> $adapterRealData;
    final /* synthetic */ Function1<String, Unit> $complete;
    final /* synthetic */ ImageUploadItem $currentItem;
    final /* synthetic */ String $storeImg;
    final /* synthetic */ int $upIndex;
    final /* synthetic */ ReductionApplyTiceActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$upImg$action$1$1", f = "ReductionApplyTiceActivity.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$upImg$action$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ImageUploadItem> $adapterRealData;
        final /* synthetic */ Function1<String, Unit> $complete;
        final /* synthetic */ ImageUploadItem $currentItem;
        final /* synthetic */ File $file;
        final /* synthetic */ String $storeImg;
        final /* synthetic */ int $upIndex;
        int label;
        final /* synthetic */ ReductionApplyTiceActivity this$0;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "servicePath", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
        /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$upImg$action$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C11971 extends Lambda implements Function1<String, Unit> {
            final /* synthetic */ List<ImageUploadItem> $adapterRealData;
            final /* synthetic */ Function1<String, Unit> $complete;
            final /* synthetic */ ImageUploadItem $currentItem;
            final /* synthetic */ String $storeImg;
            final /* synthetic */ int $upIndex;
            final /* synthetic */ ReductionApplyTiceActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11971(ReductionApplyTiceActivity reductionApplyTiceActivity, String str, int i, List<ImageUploadItem> list, Function1<? super String, Unit> function1, ImageUploadItem imageUploadItem) {
                super(1);
                this.this$0 = reductionApplyTiceActivity;
                this.$storeImg = str;
                this.$upIndex = i;
                this.$adapterRealData = list;
                this.$complete = function1;
                this.$currentItem = imageUploadItem;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$0(ReductionApplyTiceActivity this$0, ImageUploadItem currentItem) {
                ReductionAdapter reductionAdapter;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(currentItem, "$currentItem");
                reductionAdapter = this$0.adapter;
                if (reductionAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    reductionAdapter = null;
                }
                reductionAdapter.updateUploadStatusByPath(currentItem.getImagePath(), UploadStatus.SUCCESS);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String servicePath) {
                Intrinsics.checkNotNullParameter(servicePath, "servicePath");
                final ReductionApplyTiceActivity reductionApplyTiceActivity = this.this$0;
                final ImageUploadItem imageUploadItem = this.$currentItem;
                reductionApplyTiceActivity.runOnUiThread(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooO
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReductionApplyTiceActivity$upImg$action$1.AnonymousClass1.C11971.invoke$lambda$0(ReductionApplyTiceActivity.this, imageUploadItem);
                    }
                });
                if (this.$storeImg.length() != 0) {
                    servicePath = this.$storeImg + "," + servicePath;
                }
                if (this.$upIndex == CollectionsKt.getLastIndex(this.$adapterRealData)) {
                    this.$complete.invoke(servicePath);
                } else {
                    this.this$0.upImg(this.$adapterRealData, servicePath, this.$upIndex + 1, this.$complete);
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", q.f, "Ljava/lang/Exception;", "Lkotlin/Exception;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
        /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$upImg$action$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends Lambda implements Function1<Exception, Unit> {
            final /* synthetic */ ImageUploadItem $currentItem;
            final /* synthetic */ int $upIndex;
            final /* synthetic */ ReductionApplyTiceActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ReductionApplyTiceActivity reductionApplyTiceActivity, int i, ImageUploadItem imageUploadItem) {
                super(1);
                this.this$0 = reductionApplyTiceActivity;
                this.$upIndex = i;
                this.$currentItem = imageUploadItem;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$0(ReductionApplyTiceActivity this$0, ImageUploadItem currentItem) {
                ReductionAdapter reductionAdapter;
                ActivityReductionApplyTiceBinding binding;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(currentItem, "$currentItem");
                reductionAdapter = this$0.adapter;
                if (reductionAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    reductionAdapter = null;
                }
                reductionAdapter.updateUploadStatusByPath(currentItem.getImagePath(), UploadStatus.FAILED);
                binding = this$0.getBinding();
                binding.tvCommit.setEnabled(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                invoke2(exc);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                final ReductionApplyTiceActivity reductionApplyTiceActivity = this.this$0;
                final ImageUploadItem imageUploadItem = this.$currentItem;
                reductionApplyTiceActivity.runOnUiThread(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.reduction.OooOO0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReductionApplyTiceActivity$upImg$action$1.AnonymousClass1.AnonymousClass2.invoke$lambda$0(ReductionApplyTiceActivity.this, imageUploadItem);
                    }
                });
                AppExtendKt.toast("图片 " + (this.$upIndex + 1) + " 上传失败，请重试");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(File file, ReductionApplyTiceActivity reductionApplyTiceActivity, String str, int i, List<ImageUploadItem> list, Function1<? super String, Unit> function1, ImageUploadItem imageUploadItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$file = file;
            this.this$0 = reductionApplyTiceActivity;
            this.$storeImg = str;
            this.$upIndex = i;
            this.$adapterRealData = list;
            this.$complete = function1;
            this.$currentItem = imageUploadItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$file, this.this$0, this.$storeImg, this.$upIndex, this.$adapterRealData, this.$complete, this.$currentItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ObsClient obsClient = ObsClient.INSTANCE;
                File file = this.$file;
                C11971 c11971 = new C11971(this.this$0, this.$storeImg, this.$upIndex, this.$adapterRealData, this.$complete, this.$currentItem);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$upIndex, this.$currentItem);
                this.label = 1;
                if (obsClient.uploadImageFile(file, c11971, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReductionApplyTiceActivity$upImg$action$1(ReductionApplyTiceActivity reductionApplyTiceActivity, String str, int i, List<ImageUploadItem> list, Function1<? super String, Unit> function1, ImageUploadItem imageUploadItem) {
        super(1);
        this.this$0 = reductionApplyTiceActivity;
        this.$storeImg = str;
        this.$upIndex = i;
        this.$adapterRealData = list;
        this.$complete = function1;
        this.$currentItem = imageUploadItem;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Job invoke(@NotNull File file) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(file, "file");
        launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new AnonymousClass1(file, this.this$0, this.$storeImg, this.$upIndex, this.$adapterRealData, this.$complete, this.$currentItem, null), 3, null);
        return launch$default;
    }
}
