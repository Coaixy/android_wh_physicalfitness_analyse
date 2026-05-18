package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.graphics.Bitmap;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseShareActivity;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator;
import com.zjwh.android_wh_physicalfitness.utils.umeng.Platform;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$generateAndSharePoster$1", f = "RunHistoryDetailActivity.kt", i = {}, l = {975}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$generateAndSharePoster$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Platform $platform;
    int label;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$generateAndSharePoster$1(RunHistoryDetailActivity runHistoryDetailActivity, Platform platform, Continuation<? super RunHistoryDetailActivity$generateAndSharePoster$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryDetailActivity;
        this.$platform = platform;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunHistoryDetailActivity$generateAndSharePoster$1(this.this$0, this.$platform, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PosterGenerator.PosterData buildPosterDataWithMapAndChart;
        PosterGenerator mPosterGenerator;
        int i;
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            buildPosterDataWithMapAndChart = this.this$0.buildPosterDataWithMapAndChart();
            if (buildPosterDataWithMapAndChart == null) {
                return Unit.INSTANCE;
            }
            mPosterGenerator = this.this$0.getMPosterGenerator();
            i = this.this$0.mCurrentTemplateType;
            z = this.this$0.isShowCity;
            z2 = this.this$0.isShowCode;
            final RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
            final Platform platform = this.$platform;
            Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$generateAndSharePoster$1.1

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$generateAndSharePoster$1$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[SHARE_MEDIA.values().length];
                        try {
                            iArr[SHARE_MEDIA.WEIXIN.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[SHARE_MEDIA.WEIXIN_CIRCLE.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[SHARE_MEDIA.QQ.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[SHARE_MEDIA.QZONE.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    invoke2(bitmap);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Bitmap bitmap) {
                    UMShareListener uMShareListener;
                    RunHistoryDetailActivity.this.dismissLoadingDialog();
                    if (bitmap == null) {
                        ToastUtil.INSTANCE.show("生成海报失败");
                        return;
                    }
                    SHARE_MEDIA thirdParty = platform.getThirdParty();
                    if (thirdParty != null) {
                        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                        int i3 = iArr[thirdParty.ordinal()];
                        SHARE_MEDIA share_media = (i3 == 1 || i3 == 2) ? SHARE_MEDIA.WEIXIN : (i3 == 3 || i3 == 4) ? SHARE_MEDIA.QQ : thirdParty;
                        if (UMShareAPI.get(RunHistoryDetailActivity.this.getApplicationContext()).isInstall(RunHistoryDetailActivity.this, share_media)) {
                            ShareAction platform2 = new ShareAction(RunHistoryDetailActivity.this).setPlatform(thirdParty);
                            uMShareListener = ((BaseShareActivity) RunHistoryDetailActivity.this).umShareListener;
                            platform2.setCallback(uMShareListener).withText(RunHistoryDetailActivity.this.getResources().getString(R.string.banner_txt_1)).withMedia(new UMImage(RunHistoryDetailActivity.this, bitmap)).share();
                        } else {
                            int i4 = iArr[share_media.ordinal()];
                            String string = i4 != 1 ? i4 != 3 ? "未安装该应用" : RunHistoryDetailActivity.this.getString(R.string.umeng_socialize_text_qq_no_install) : RunHistoryDetailActivity.this.getString(R.string.umeng_socialize_text_wechat_no_install);
                            Intrinsics.checkNotNull(string);
                            ToastUtil.INSTANCE.show(string);
                        }
                    }
                }
            };
            this.label = 1;
            if (mPosterGenerator.generatePoster(i, buildPosterDataWithMapAndChart, z, z2, function1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryDetailActivity$generateAndSharePoster$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
