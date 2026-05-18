package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CompressVideoKt;
import com.zjwh.android_wh_physicalfitness.utils.rundata.AiSportRecordDatabase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1", f = "AiSportReportActivity.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportActivity$compressVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AiSportReportActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportReportActivity$compressVideo$1(AiSportReportActivity aiSportReportActivity, Continuation<? super AiSportReportActivity$compressVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = aiSportReportActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiSportReportActivity$compressVideo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AiSportReportViewModel aiSportReportViewModel;
        AiSportReportViewModel aiSportReportViewModel2;
        Object compressVideo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AiSportReportActivity aiSportReportActivity = this.this$0;
            aiSportReportViewModel = aiSportReportActivity.viewModel;
            String recordFilePath = aiSportReportViewModel.getSportData().getRecordFilePath();
            aiSportReportViewModel2 = this.this$0.viewModel;
            String compression = aiSportReportViewModel2.getCompression();
            final AiSportReportActivity aiSportReportActivity2 = this.this$0;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1.1

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$1$1", f = "AiSportReportActivity.kt", i = {0}, l = {221}, m = "invokeSuspend", n = {"dbBegin"}, s = {"J$0"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C11871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    long J$0;
                    int label;
                    final /* synthetic */ AiSportReportActivity this$0;

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$1$1$1", f = "AiSportReportActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C11881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int label;
                        final /* synthetic */ AiSportReportActivity this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11881(AiSportReportActivity aiSportReportActivity, Continuation<? super C11881> continuation) {
                            super(2, continuation);
                            this.this$0 = aiSportReportActivity;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C11881(this.this$0, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            AiSportReportViewModel aiSportReportViewModel;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            AiSportRecordDao sportRecordDao = AiSportRecordDatabase.INSTANCE.getDatabase(this.this$0).sportRecordDao();
                            aiSportReportViewModel = this.this$0.viewModel;
                            sportRecordDao.update(aiSportReportViewModel.getSqliteEntity());
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C11881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11871(AiSportReportActivity aiSportReportActivity, Continuation<? super C11871> continuation) {
                        super(2, continuation);
                        this.this$0 = aiSportReportActivity;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C11871(this.this$0, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        long j;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            C11881 c11881 = new C11881(this.this$0, null);
                            this.J$0 = elapsedRealtime;
                            this.label = 1;
                            if (BuildersKt.withContext(io2, c11881, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            j = elapsedRealtime;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j = this.J$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        this.this$0.reportCompressTrace("db_update_after_success", new JSONObject().put("db_cost_ms", SystemClock.elapsedRealtime() - j));
                        this.this$0.initPermissionsAndUI();
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C11871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    long j;
                    AiSportReportViewModel aiSportReportViewModel3;
                    AiSportReportActivity aiSportReportActivity3 = AiSportReportActivity.this;
                    JSONObject jSONObject = new JSONObject();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j = AiSportReportActivity.this.compressStartElapsed;
                    aiSportReportActivity3.reportCompressTrace("save_complete_callback", jSONObject.put("cost_ms", elapsedRealtime - j));
                    aiSportReportViewModel3 = AiSportReportActivity.this.viewModel;
                    aiSportReportViewModel3.getSqliteEntity().setCompressionFileSuccess(true);
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(AiSportReportActivity.this), Dispatchers.getMain(), null, new C11871(AiSportReportActivity.this, null), 2, null);
                }
            };
            final AiSportReportActivity aiSportReportActivity3 = this.this$0;
            Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1.2

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$2$1", f = "AiSportReportActivity.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT}, m = "invokeSuspend", n = {"dbBegin"}, s = {"J$0"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    long J$0;
                    int label;
                    final /* synthetic */ AiSportReportActivity this$0;

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$2$1$1", f = "AiSportReportActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity$compressVideo$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C11891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int label;
                        final /* synthetic */ AiSportReportActivity this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11891(AiSportReportActivity aiSportReportActivity, Continuation<? super C11891> continuation) {
                            super(2, continuation);
                            this.this$0 = aiSportReportActivity;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C11891(this.this$0, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            AiSportReportViewModel aiSportReportViewModel;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            AiSportRecordDao sportRecordDao = AiSportRecordDatabase.INSTANCE.getDatabase(this.this$0).sportRecordDao();
                            aiSportReportViewModel = this.this$0.viewModel;
                            sportRecordDao.update(aiSportReportViewModel.getSqliteEntity());
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C11891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(AiSportReportActivity aiSportReportActivity, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = aiSportReportActivity;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        long j;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            C11891 c11891 = new C11891(this.this$0, null);
                            this.J$0 = elapsedRealtime;
                            this.label = 1;
                            if (BuildersKt.withContext(io2, c11891, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            j = elapsedRealtime;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j = this.J$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        this.this$0.reportCompressTrace("db_update_after_error", new JSONObject().put("db_cost_ms", SystemClock.elapsedRealtime() - j));
                        this.this$0.initPermissionsAndUI();
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable String str) {
                    long j;
                    AiSportReportViewModel aiSportReportViewModel3;
                    AppExtendKt.log("视频压缩失败: " + str);
                    AiSportReportActivity aiSportReportActivity4 = AiSportReportActivity.this;
                    JSONObject jSONObject = new JSONObject();
                    if (str == null) {
                        str = "";
                    }
                    JSONObject put = jSONObject.put("error", str);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j = AiSportReportActivity.this.compressStartElapsed;
                    aiSportReportActivity4.reportCompressTrace("error_callback", put.put("cost_ms", elapsedRealtime - j));
                    aiSportReportViewModel3 = AiSportReportActivity.this.viewModel;
                    aiSportReportViewModel3.getSqliteEntity().setCompressionFileSuccess(false);
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(AiSportReportActivity.this), Dispatchers.getMain(), null, new AnonymousClass1(AiSportReportActivity.this, null), 2, null);
                }
            };
            this.label = 1;
            compressVideo = CompressVideoKt.compressVideo(aiSportReportActivity, recordFilePath, compression, function0, (r18 & 16) != 0 ? null : null, (r18 & 32) != 0 ? null : null, (r18 & 64) != 0 ? null : function1, this);
            if (compressVideo == coroutine_suspended) {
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
        return ((AiSportReportActivity$compressVideo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
