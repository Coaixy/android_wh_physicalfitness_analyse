package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.RequestBuilder;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.NavigationAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityHomeBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.IndividuationBottomBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SkipManger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initData$1", f = "HomeActivity.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeActivity$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<GridLayoutManager> $layoutManager;
    int label;
    final /* synthetic */ HomeActivity this$0;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", q.f, ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initData$1$1", f = "HomeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity$initData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<GridLayoutManager> $layoutManager;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HomeActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HomeActivity homeActivity, Ref.ObjectRef<GridLayoutManager> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = homeActivity;
            this.$layoutManager = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$layoutManager, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [T, androidx.recyclerview.widget.GridLayoutManager] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            NavigationAdapter navigationAdapter;
            NavigationAdapter navigationAdapter2;
            ActivityHomeBinding binding;
            ActivityHomeBinding binding2;
            NavigationAdapter navigationAdapter3;
            int i;
            ActivityHomeBinding binding3;
            ActivityHomeBinding binding4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            navigationAdapter = this.this$0.navigationAdapter;
            navigationAdapter.getData().clear();
            if (str.length() > 0) {
                IndividuationBottomBean individuationBottomBean = (IndividuationBottomBean) GsonUtil.getInstance().fromJson(str, IndividuationBottomBean.class);
                binding3 = this.this$0.getBinding();
                ImageView ivHomeNavigationBg = binding3.ivHomeNavigationBg;
                Intrinsics.checkNotNullExpressionValue(ivHomeNavigationBg, "ivHomeNavigationBg");
                Object backgroundImage = individuationBottomBean.getBackgroundImage();
                if (backgroundImage == null) {
                    backgroundImage = Boxing.boxInt(R.color.white);
                }
                RequestBuilder error = AppExtendKt.loadInto(ivHomeNavigationBg, backgroundImage).error(R.color.white);
                binding4 = this.this$0.getBinding();
                error.into(binding4.ivHomeNavigationBg);
                this.this$0.addFragment(individuationBottomBean.getIcon());
            } else {
                this.this$0.addFragment(SkipManger.INSTANCE.getTabs());
            }
            Ref.ObjectRef<GridLayoutManager> objectRef = this.$layoutManager;
            HomeActivity homeActivity = this.this$0;
            navigationAdapter2 = homeActivity.navigationAdapter;
            objectRef.element = new GridLayoutManager((Context) homeActivity, navigationAdapter2.getData().size(), 1, false);
            binding = this.this$0.getBinding();
            binding.rvHomeNavigation.setLayoutManager(this.$layoutManager.element);
            binding2 = this.this$0.getBinding();
            RecyclerView recyclerView = binding2.rvHomeNavigation;
            navigationAdapter3 = this.this$0.navigationAdapter;
            recyclerView.setAdapter(navigationAdapter3);
            HomeActivity homeActivity2 = this.this$0;
            i = homeActivity2.mModuleId;
            homeActivity2.switchFragment(i);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull String str, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$initData$1(HomeActivity homeActivity, Ref.ObjectRef<GridLayoutManager> objectRef, Continuation<? super HomeActivity$initData$1> continuation) {
        super(2, continuation);
        this.this$0 = homeActivity;
        this.$layoutManager = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HomeActivity$initData$1(this.this$0, this.$layoutManager, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow onEach = FlowKt.onEach(DataStoreUtils.INSTANCE.getData(SkipManger.homeBottomKey, ""), new AnonymousClass1(this.this$0, this.$layoutManager, null));
            this.label = 1;
            if (FlowKt.collect(onEach, this) == coroutine_suspended) {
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
        return ((HomeActivity$initData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
