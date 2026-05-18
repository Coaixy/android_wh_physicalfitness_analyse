package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.gtups.sdk.core.ErrorCode;
import com.gyf.immersionbar.ImmersionBar;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import com.hjq.permissions.Permission;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentDynamicDetailImageBinding;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicFileBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.ImageViewerActivity;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailImageFragment;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.ViewToGalleryQuickOperation;
import com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\"\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailImageFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentDynamicDetailImageBinding;", "()V", "PageSize", "", "Ljava/lang/Integer;", "Pageindex", "mNeedLikeList", "", "getMNeedLikeList", "()Z", "setMNeedLikeList", "(Z)V", "getData", "", "dynamicId", "initView", "loadData", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "save", "view", "Landroid/view/View;", "showDetail", "detailBean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "showMenuDialog", "CommonViewPagerAdapter", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicDetailImageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicDetailImageFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailImageFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1559#2:267\n1590#2,3:268\n1593#2:272\n1#3:271\n*S KotlinDebug\n*F\n+ 1 DynamicDetailImageFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailImageFragment\n*L\n103#1:267\n103#1:268,3\n103#1:272\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailImageFragment extends BaseFragment<FragmentDynamicDetailImageBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private volatile AndroidAopJoinPoint save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOPField;

    @Nullable
    private Integer Pageindex = 1;

    @Nullable
    private Integer PageSize = 1;
    private boolean mNeedLikeList = true;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailImageFragment$CommonViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "mList", "", "Landroid/view/View;", "(Ljava/util/List;)V", "destroyItem", "", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "position", "", "object", "", "getCount", "instantiateItem", "isViewFromObject", "", "view", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CommonViewPagerAdapter extends PagerAdapter {

        @Nullable
        private final List<View> mList;

        /* JADX WARN: Multi-variable type inference failed */
        public CommonViewPagerAdapter(@Nullable List<? extends View> list) {
            this.mList = list;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<View> list = this.mList;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup container, int position) {
            Intrinsics.checkNotNullParameter(container, "container");
            List<View> list = this.mList;
            Intrinsics.checkNotNull(list);
            container.removeView(list.get(position));
            container.addView(this.mList.get(position));
            return this.mList.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return view == object;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailImageFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailImageFragment;", "dynamicId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DynamicDetailImageFragment newInstance(int dynamicId) {
            DynamicDetailImageFragment dynamicDetailImageFragment = new DynamicDetailImageFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("dynamic_id", dynamicId);
            dynamicDetailImageFragment.setArguments(bundle);
            return dynamicDetailImageFragment;
        }

        private Companion() {
        }
    }

    public class Invokee19c7c8efabe5ff79b4f55a5578bb227 implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public Object invoke(Object obj, Object[] objArr) {
            ((DynamicDetailImageFragment) obj).save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOP((View) objArr[0]);
            return null;
        }
    }

    private final void getData(int dynamicId) {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getDynamicDetail(dynamicId, new HttpCallback<DynamicBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailImageFragment$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable DynamicBean result) {
                if (result != null) {
                    DynamicDetailImageFragment.this.showDetail(result);
                }
            }
        }), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDetail$lambda$3$lambda$1(DynamicDetailImageFragment this$0, ArrayList urlList, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(urlList, "$urlList");
        ImageViewerActivity.Companion companion = ImageViewerActivity.INSTANCE;
        FragmentActivity requireActivity = this$0.requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        companion.start(requireActivity, urlList, this$0.getBinding().viewpager.getCurrentItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showDetail$lambda$3$lambda$2(DynamicDetailImageFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(view);
        this$0.showMenuDialog(view);
        return false;
    }

    private final void showMenuDialog(final View view) {
        new ActionItemDialog(requireContext()).builder().setCancelable(true).setCanceledOnTouchOutside(true).addSheetItem("保存到相册", ActionItemDialog.SheetItemColor.Black, new ActionItemDialog.OnSheetItemClickListener() { // from class: wi
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i) {
                DynamicDetailImageFragment.showMenuDialog$lambda$4(DynamicDetailImageFragment.this, view, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMenuDialog$lambda$4(DynamicDetailImageFragment this$0, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        this$0.save(view);
    }

    public final boolean getMNeedLikeList() {
        return this.mNeedLikeList;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        this.mNeedLikeList = false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        Bundle arguments = getArguments();
        Integer valueOf = arguments != null ? Integer.valueOf(arguments.getInt("dynamic_id")) : null;
        if (valueOf != null) {
            getData(valueOf.intValue());
        }
        ImmersionBar.setTitleBar(this, getBinding().titleLayout);
        getBinding().titleLayout.setOnTitleBarListener(new OnTitleBarListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailImageFragment$loadData$1
            @Override // com.hjq.bar.OnTitleBarListener
            public void onLeftClick(@Nullable TitleBar titleBar) {
                super.onLeftClick(titleBar);
                DynamicDetailImageFragment.this.requireActivity().finish();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000 && resultCode == -1) {
            getBinding().viewpager.setCurrentItem(data != null ? data.getIntExtra("position", 0) : 0, false);
        }
    }

    @Permissions(requestCode = {"用于存储需保存的内容"}, value = {Permission.MANAGE_EXTERNAL_STORAGE})
    @AopKeep
    public final void save(@NotNull View view) {
        if (this.save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOPField == null) {
            synchronized (this) {
                if (this.save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOPField == null) {
                    AndroidAopJoinPoint androidAopJoinPoint = new AndroidAopJoinPoint("com_zjwh_android_wh_physicalfitness_mvi_dynamic_DynamicDetailImageFragment$Invokee19c7c8efabe5ff79b4f55a5578bb227", DynamicDetailImageFragment.class, "save", "save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOP", false, this);
                    androidAopJoinPoint.setCutMatchClassNames(new String[0]);
                    androidAopJoinPoint.setArgClasses(new Class[]{View.class});
                    androidAopJoinPoint.setParamNames(new String[]{"view"});
                    androidAopJoinPoint.setReturnClass(Void.TYPE);
                    androidAopJoinPoint.setInvokeMethod(new Invokee19c7c8efabe5ff79b4f55a5578bb227(), false);
                    this.save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOPField = androidAopJoinPoint;
                }
            }
        }
        this.save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOPField.joinPointExecute(new Object[]{view}, null);
    }

    @AopKeep
    public final void save$$4a7a98bb7636f10846571242d9cde487$$AndroidAOP(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        new ViewToGalleryQuickOperation(requireActivity, view, null, 4, null);
    }

    public final void setMNeedLikeList(boolean z) {
        this.mNeedLikeList = z;
    }

    public final void showDetail(@NotNull DynamicBean detailBean) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(detailBean, "detailBean");
        getBinding().dynamicSummary.setText(detailBean.getContent());
        int i3 = 8;
        if (detailBean.getFiles() == null || !(!r1.isEmpty())) {
            i = 8;
            i2 = 0;
            getBinding().viewpager.setVisibility(8);
            getBinding().indicator.setVisibility(8);
        } else {
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            List<DynamicFileBean> files = detailBean.getFiles();
            Intrinsics.checkNotNullExpressionValue(files, "getFiles(...)");
            List<DynamicFileBean> list = files;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DynamicFileBean dynamicFileBean = (DynamicFileBean) obj;
                if (dynamicFileBean.isImage()) {
                    String url = dynamicFileBean.getUrl();
                    if (url != null) {
                        arrayList2.add(url);
                    }
                    FrameLayout frameLayout = new FrameLayout(requireContext());
                    frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, DensityUtil.getScreenWidth()));
                    final ImageView imageView = new ImageView(requireContext());
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, DensityUtil.getScreenWidth()));
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: xi
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            DynamicDetailImageFragment.showDetail$lambda$3$lambda$1(DynamicDetailImageFragment.this, arrayList2, view);
                        }
                    });
                    imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: yi
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            boolean showDetail$lambda$3$lambda$2;
                            showDetail$lambda$3$lambda$2 = DynamicDetailImageFragment.showDetail$lambda$3$lambda$2(DynamicDetailImageFragment.this, view);
                            return showDetail$lambda$3$lambda$2;
                        }
                    });
                    frameLayout.addView(imageView);
                    final TextView textView = new TextView(requireContext());
                    textView.setText("查看完整图片");
                    textView.setTextColor(ContextCompat.getColor(requireContext(), R.color.white));
                    textView.setBackgroundResource(R.drawable.shape_corners_30_solid_black_a40);
                    textView.setTextSize(13.0f);
                    textView.setGravity(17);
                    textView.setVisibility(i3);
                    textView.setPadding(DensityUtil.dip2px(8.0f), DensityUtil.dip2px(4.0f), DensityUtil.dip2px(8.0f), DensityUtil.dip2px(4.0f));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 81;
                    layoutParams.bottomMargin = DensityUtil.dip2px(10.0f);
                    frameLayout.addView(textView, layoutParams);
                    Glide.with(requireActivity()).asBitmap().load(dynamicFileBean.getUrl()).into((RequestBuilder<Bitmap>) new BitmapImageViewTarget(imageView, textView) { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailImageFragment$showDetail$1$4
                        final /* synthetic */ ImageView $imageView;
                        final /* synthetic */ TextView $textView;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(imageView);
                            this.$imageView = imageView;
                            this.$textView = textView;
                        }

                        @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(Object obj2, Transition transition) {
                            onResourceReady((Bitmap) obj2, (Transition<? super Bitmap>) transition);
                        }

                        public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            super.onResourceReady((DynamicDetailImageFragment$showDetail$1$4) resource, (Transition<? super DynamicDetailImageFragment$showDetail$1$4>) transition);
                            if (resource.getHeight() / resource.getWidth() > 1.7777778f) {
                                this.$textView.setVisibility(0);
                            }
                            this.$imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            this.$imageView.setImageBitmap(resource);
                        }
                    });
                    arrayList.add(frameLayout);
                }
                arrayList3.add(Unit.INSTANCE);
                i4 = i5;
                i3 = 8;
            }
            this.PageSize = Integer.valueOf(arrayList.size());
            if (arrayList.size() > 0) {
                getBinding().viewpager.setVisibility(0);
                if (arrayList.size() == 1) {
                    getBinding().indicator.setVisibility(8);
                    i2 = 0;
                } else {
                    getBinding().viewpager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailImageFragment$showDetail$2
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public void onPageScrollStateChanged(int state) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public void onPageSelected(final int position) {
                            Timer timer = new Timer();
                            final DynamicDetailImageFragment dynamicDetailImageFragment = DynamicDetailImageFragment.this;
                            timer.schedule(new TimerTask() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailImageFragment$showDetail$2$onPageSelected$$inlined$schedule$1
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    DynamicDetailImageFragment.this.Pageindex = Integer.valueOf(position + 1);
                                }
                            }, 200L);
                        }
                    });
                    i2 = 0;
                    getBinding().indicator.setVisibility(0);
                    getBinding().indicator.setViewPager(getBinding().viewpager, arrayList.size());
                }
                CommonViewPagerAdapter commonViewPagerAdapter = new CommonViewPagerAdapter(arrayList);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, DensityUtil.getScreenWidth());
                layoutParams2.bottomMargin = DensityUtil.dip2px(10.0f);
                getBinding().viewpager.setLayoutParams(layoutParams2);
                getBinding().viewpager.setAdapter(commonViewPagerAdapter);
                i = 8;
            } else {
                i2 = 0;
                i = 8;
                getBinding().viewpager.setVisibility(8);
                getBinding().indicator.setVisibility(8);
            }
        }
        getBinding().dynamicPublishTime.setText(DateUtil.INSTANCE.formatDate2Friendly(detailBean.getTime()));
        TextView textView2 = getBinding().dynamicSummary;
        if (!TextUtils.isEmpty(detailBean.getContent())) {
            i = i2;
        }
        textView2.setVisibility(i);
    }
}
