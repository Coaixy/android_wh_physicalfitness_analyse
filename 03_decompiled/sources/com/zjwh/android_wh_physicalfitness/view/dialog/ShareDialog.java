package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.getui.gs.sdk.GsManager;
import com.huawei.openalliance.ad.constant.br;
import com.suke.widget.SwitchButton;
import com.tencent.connect.common.Constants;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.DialogShareLayoutBinding;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.utils.umeng.Platform;
import com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog;", "", "()V", "Builder", "OnPosterActionListener", "OnSharePlatformListener", "ShareAdapter", "ShareBean", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ShareDialog {

    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020%H\u0002J\u0012\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u0012H\u0016J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0014J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0018J\u0018\u0010+\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u00162\u0006\u0010-\u001a\u00020\rJ\u0010\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020 H\u0002J\b\u00100\u001a\u00020%H\u0002J\u0018\u00101\u001a\u00020%2\b\u0010,\u001a\u0004\u0018\u00010\u00162\u0006\u0010-\u001a\u00020\rJ\u0010\u00102\u001a\u00020%2\u0006\u00103\u001a\u000204H\u0002J\u0016\u00105\u001a\u00020%2\u0006\u0010-\u001a\u00020\r2\u0006\u00106\u001a\u000207R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001c\u0010\u001d¨\u00068"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$OnShowListener;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogShareLayoutBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogShareLayoutBinding;", "binding$delegate", "Lkotlin/Lazy;", "currentTemplateType", "", "data", "", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$ShareBean;", "dialogInstance", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "posterActionListener", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$OnPosterActionListener;", "posterView", "Landroid/view/View;", "sharePlatformListener", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$OnSharePlatformListener;", "templateImageViews", "", "Landroid/widget/ImageView;", "getTemplateImageViews", "()Ljava/util/List;", "templateImageViews$delegate", "channelForSharePlatform", "", Constants.PARAM_PLATFORM, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "create", "initShareData", "", "onShow", "dialog", "setOnPosterActionListener", br.f.s, "setOnSharePlatformListener", "setPosterView", "view", "templateType", "trackClickRunShare", "channel", "updatePosterPreviewInternal", "updatePosterView", "updateScrollHint", "scrollView", "Landroidx/core/widget/NestedScrollView;", "updateTemplateThumbnail", "bitmap", "Landroid/graphics/Bitmap;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nShareDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n1864#2,3:284\n*S KotlinDebug\n*F\n+ 1 ShareDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$Builder\n*L\n107#1:284,3\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> implements BaseDialog.OnShowListener {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;
        private int currentTemplateType;

        @NotNull
        private final List<ShareBean> data;

        @Nullable
        private BaseDialog dialogInstance;

        @Nullable
        private OnPosterActionListener posterActionListener;

        @Nullable
        private View posterView;

        @Nullable
        private OnSharePlatformListener sharePlatformListener;

        /* renamed from: templateImageViews$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy templateImageViews;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Platform.values().length];
                try {
                    iArr[Platform.WECHAT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Platform.CIRCLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Platform.QQ.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Platform.QZONE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Platform.SINA.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Activity activity) {
            super(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.binding = LazyKt.lazy(new Function0<DialogShareLayoutBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogShareLayoutBinding invoke() {
                    DialogShareLayoutBinding bind = DialogShareLayoutBinding.bind(LayoutInflater.from(activity).inflate(R.layout.dialog_share_layout, (ViewGroup) new FrameLayout(activity), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            ArrayList arrayList = new ArrayList();
            this.data = arrayList;
            this.currentTemplateType = 1;
            this.templateImageViews = LazyKt.lazy(new Function0<List<? extends ImageView>>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog$Builder$templateImageViews$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends ImageView> invoke() {
                    DialogShareLayoutBinding binding;
                    DialogShareLayoutBinding binding2;
                    DialogShareLayoutBinding binding3;
                    DialogShareLayoutBinding binding4;
                    DialogShareLayoutBinding binding5;
                    DialogShareLayoutBinding binding6;
                    DialogShareLayoutBinding binding7;
                    DialogShareLayoutBinding binding8;
                    DialogShareLayoutBinding binding9;
                    binding = ShareDialog.Builder.this.getBinding();
                    ImageView imageView = binding.ivTemplate1;
                    binding2 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView2 = binding2.ivTemplate2;
                    binding3 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView3 = binding3.ivTemplate3;
                    binding4 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView4 = binding4.ivTemplate4;
                    binding5 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView5 = binding5.ivTemplate5;
                    binding6 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView6 = binding6.ivTemplate6;
                    binding7 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView7 = binding7.ivTemplate7;
                    binding8 = ShareDialog.Builder.this.getBinding();
                    ImageView imageView8 = binding8.ivTemplate8;
                    binding9 = ShareDialog.Builder.this.getBinding();
                    return CollectionsKt.listOf((Object[]) new ImageView[]{imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, binding9.ivTemplate9});
                }
            });
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            addOnShowListener(this);
            initShareData();
            getBinding().tvCancel.setOnClickListener(new View.OnClickListener() { // from class: us0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShareDialog.Builder._init_$lambda$0(ShareDialog.Builder.this, view);
                }
            });
            final int i = 0;
            getBinding().rvShare.setLayoutManager(new LinearLayoutManager(activity, 0, false));
            ShareAdapter shareAdapter = new ShareAdapter(arrayList);
            shareAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: vs0
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    ShareDialog.Builder._init_$lambda$1(ShareDialog.Builder.this, baseQuickAdapter, view, i2);
                }
            });
            getBinding().rvShare.setAdapter(shareAdapter);
            for (Object obj : getTemplateImageViews()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((ImageView) obj).setOnClickListener(new View.OnClickListener() { // from class: ws0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ShareDialog.Builder.lambda$3$lambda$2(i, this, view);
                    }
                });
                i = i2;
            }
            getBinding().switchButtonCity.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: xs0
                @Override // com.suke.widget.SwitchButton.OnCheckedChangeListener
                public final void onCheckedChanged(SwitchButton switchButton, boolean z) {
                    ShareDialog.Builder._init_$lambda$4(ShareDialog.Builder.this, switchButton, z);
                }
            });
            getBinding().switchButtonCode.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: ys0
                @Override // com.suke.widget.SwitchButton.OnCheckedChangeListener
                public final void onCheckedChanged(SwitchButton switchButton, boolean z) {
                    ShareDialog.Builder._init_$lambda$5(ShareDialog.Builder.this, switchButton, z);
                }
            });
            updatePosterPreviewInternal();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(Builder this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
            ShareBean shareBean = this$0.data.get(i);
            if (Intrinsics.areEqual(shareBean.getShareName(), "保存相册") && shareBean.getSharePlatform() == null) {
                this$0.trackClickRunShare("local");
                OnPosterActionListener onPosterActionListener = this$0.posterActionListener;
                if (onPosterActionListener != null) {
                    onPosterActionListener.onSavePoster();
                }
                this$0.dismiss();
                return;
            }
            if (shareBean.getSharePlatform() != null) {
                this$0.trackClickRunShare(this$0.channelForSharePlatform(shareBean.getSharePlatform()));
                OnSharePlatformListener onSharePlatformListener = this$0.sharePlatformListener;
                if (onSharePlatformListener != null) {
                    onSharePlatformListener.onShare(shareBean.getSharePlatform());
                }
                this$0.dismiss();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$4(Builder this$0, SwitchButton switchButton, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            OnPosterActionListener onPosterActionListener = this$0.posterActionListener;
            if (onPosterActionListener != null) {
                onPosterActionListener.onChangeCityAndCode(z, this$0.getBinding().switchButtonCode.isChecked());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$5(Builder this$0, SwitchButton switchButton, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            OnPosterActionListener onPosterActionListener = this$0.posterActionListener;
            if (onPosterActionListener != null) {
                onPosterActionListener.onChangeCityAndCode(this$0.getBinding().switchButtonCity.isChecked(), z);
            }
        }

        private final String channelForSharePlatform(Platform platform) {
            int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i == 1) {
                return "wechat";
            }
            if (i == 2) {
                return UMengHelper.UMengRunShareChannel.WECHAT_MOMENTS;
            }
            if (i == 3) {
                return UMengHelper.UMengRunShareChannel.QQ;
            }
            if (i == 4) {
                return UMengHelper.UMengRunShareChannel.QQ_ZONE;
            }
            if (i == 5) {
                return "local";
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DialogShareLayoutBinding getBinding() {
            return (DialogShareLayoutBinding) this.binding.getValue();
        }

        private final List<ImageView> getTemplateImageViews() {
            return (List) this.templateImageViews.getValue();
        }

        private final void initShareData() {
            this.data.clear();
            List<ShareBean> list = this.data;
            Drawable drawable = getDrawable(R.drawable.ic_picture);
            Intrinsics.checkNotNull(drawable);
            list.add(new ShareBean(drawable, "保存相册", null));
            List<ShareBean> list2 = this.data;
            Drawable drawable2 = getDrawable(R.drawable.dg_weixin);
            Intrinsics.checkNotNull(drawable2);
            String string = getString(R.string.umeng_socialize_text_weixin_key);
            if (string == null) {
                string = "微信";
            }
            list2.add(new ShareBean(drawable2, string, Platform.WECHAT));
            List<ShareBean> list3 = this.data;
            Drawable drawable3 = getDrawable(R.drawable.dg_friendcirlce);
            Intrinsics.checkNotNull(drawable3);
            String string2 = getString(R.string.umeng_socialize_text_weixin_circle_key);
            if (string2 == null) {
                string2 = "朋友圈";
            }
            list3.add(new ShareBean(drawable3, string2, Platform.CIRCLE));
            List<ShareBean> list4 = this.data;
            Drawable drawable4 = getDrawable(R.drawable.dg_share_qq);
            Intrinsics.checkNotNull(drawable4);
            String string3 = getString(R.string.umeng_socialize_text_qq_key);
            if (string3 == null) {
                string3 = "QQ";
            }
            list4.add(new ShareBean(drawable4, string3, Platform.QQ));
            List<ShareBean> list5 = this.data;
            Drawable drawable5 = getDrawable(R.drawable.dg_qqzone);
            Intrinsics.checkNotNull(drawable5);
            String string4 = getString(R.string.umeng_socialize_text_qq_zone_key);
            if (string4 == null) {
                string4 = "QQ空间";
            }
            list5.add(new ShareBean(drawable5, string4, Platform.QZONE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void lambda$3$lambda$2(int i, Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            int i2 = i + 1;
            this$0.currentTemplateType = i2;
            OnPosterActionListener onPosterActionListener = this$0.posterActionListener;
            if (onPosterActionListener != null) {
                onPosterActionListener.onChangeTemplate(i2);
            }
        }

        private final void trackClickRunShare(String channel) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("template_id", this.currentTemplateType);
            jSONObject.put("channel", channel);
            jSONObject.put(UMengHelper.UMengKey.QR_CODE, getBinding().switchButtonCode.isChecked() ? 1 : 0);
            jSONObject.put(UMengHelper.UMengKey.CITY_LOCATION, getBinding().switchButtonCity.isChecked() ? 1 : 0);
            UMengHelper.uMengEvent(getContextBuilder(), UMengHelper.UMengEventId.CLICK_RUN_SHARE, jSONObject);
        }

        private final void updatePosterPreviewInternal() {
            final NestedScrollView posterPreviewContainer = getBinding().posterPreviewContainer;
            Intrinsics.checkNotNullExpressionValue(posterPreviewContainer, "posterPreviewContainer");
            CardView posterPreviewContent = getBinding().posterPreviewContent;
            Intrinsics.checkNotNullExpressionValue(posterPreviewContent, "posterPreviewContent");
            posterPreviewContent.removeAllViews();
            View view = this.posterView;
            if (view == null) {
                posterPreviewContainer.setVisibility(8);
                getBinding().llScrollHint.setVisibility(8);
                return;
            }
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            posterPreviewContent.addView(view);
            posterPreviewContainer.setVisibility(0);
            posterPreviewContainer.scrollTo(0, 0);
            posterPreviewContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog$Builder$updatePosterPreviewInternal$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    NestedScrollView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    this.updateScrollHint(NestedScrollView.this);
                }
            });
            posterPreviewContainer.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: ts0
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    ShareDialog.Builder.updatePosterPreviewInternal$lambda$6(ShareDialog.Builder.this, nestedScrollView, i, i2, i3, i4);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void updatePosterPreviewInternal$lambda$6(Builder this$0, NestedScrollView nsv, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(nsv, "nsv");
            this$0.updateScrollHint(nsv);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateScrollHint(NestedScrollView scrollView) {
            getBinding().llScrollHint.setVisibility(scrollView.canScrollVertically(1) ? 0 : 8);
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.Builder
        @NotNull
        public BaseDialog create() {
            BaseDialog create = super.create();
            this.dialogInstance = create;
            Intrinsics.checkNotNull(create);
            return create;
        }

        @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnShowListener
        public void onShow(@Nullable BaseDialog dialog) {
            GsManager gsManager = GsManager.getInstance();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("share_type", "click");
            jSONObject.put("share_place", "Sports_record");
            Unit unit = Unit.INSTANCE;
            gsManager.onEvent("share", jSONObject);
        }

        @NotNull
        public final Builder setOnPosterActionListener(@NotNull OnPosterActionListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.posterActionListener = listener;
            return this;
        }

        @NotNull
        public final Builder setOnSharePlatformListener(@NotNull OnSharePlatformListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.sharePlatformListener = listener;
            return this;
        }

        @NotNull
        public final Builder setPosterView(@Nullable View view, int templateType) {
            this.posterView = view;
            this.currentTemplateType = templateType;
            updatePosterPreviewInternal();
            return this;
        }

        public final void updatePosterView(@Nullable View view, int templateType) {
            this.posterView = view;
            this.currentTemplateType = templateType;
            updatePosterPreviewInternal();
        }

        public final void updateTemplateThumbnail(int templateType, @NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            int i = templateType - 1;
            if (i < 0 || i >= getTemplateImageViews().size()) {
                return;
            }
            getTemplateImageViews().get(i).setImageBitmap(bitmap);
            getTemplateImageViews().get(i).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$OnPosterActionListener;", "", "onChangeCityAndCode", "", "isShowCity", "", "isShowCode", "onChangeTemplate", IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL, "", "onSavePoster", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnPosterActionListener {
        void onChangeCityAndCode(boolean isShowCity, boolean isShowCode);

        void onChangeTemplate();

        void onChangeTemplate(int r1);

        void onSavePoster();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$OnSharePlatformListener;", "", "onShare", "", Constants.PARAM_PLATFORM, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnSharePlatformListener {
        void onShare(@NotNull Platform platform);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$ShareAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$ShareBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShareAdapter extends BaseQuickAdapter<ShareBean, BaseViewHolder> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareAdapter(@NotNull List<ShareBean> data) {
            super(R.layout.layout_item_share_icon, data);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(@NotNull BaseViewHolder holder, @NotNull ShareBean item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            ViewExtKt.gone(holder.getView(R.id.iv_share_tip));
            holder.setImageDrawable(R.id.iv_share_icon, item.getShareIcon());
            holder.setText(R.id.tv_share_name, item.getShareName());
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$ShareBean;", "", "shareIcon", "Landroid/graphics/drawable/Drawable;", "shareName", "", "sharePlatform", "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;)V", "getShareIcon", "()Landroid/graphics/drawable/Drawable;", "getShareName", "()Ljava/lang/String;", "getSharePlatform", "()Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ShareBean {

        @NotNull
        private final Drawable shareIcon;

        @NotNull
        private final String shareName;

        @Nullable
        private final Platform sharePlatform;

        public ShareBean(@NotNull Drawable shareIcon, @NotNull String shareName, @Nullable Platform platform) {
            Intrinsics.checkNotNullParameter(shareIcon, "shareIcon");
            Intrinsics.checkNotNullParameter(shareName, "shareName");
            this.shareIcon = shareIcon;
            this.shareName = shareName;
            this.sharePlatform = platform;
        }

        @NotNull
        public final Drawable getShareIcon() {
            return this.shareIcon;
        }

        @NotNull
        public final String getShareName() {
            return this.shareName;
        }

        @Nullable
        public final Platform getSharePlatform() {
            return this.sharePlatform;
        }
    }
}
