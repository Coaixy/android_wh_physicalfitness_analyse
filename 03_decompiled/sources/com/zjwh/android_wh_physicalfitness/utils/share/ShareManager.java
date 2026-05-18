package com.zjwh.android_wh_physicalfitness.utils.share;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.umeng.socialize.UMShareListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.WebShareInfoBean;
import com.zjwh.android_wh_physicalfitness.utils.TimeCommonUtils;
import com.zjwh.android_wh_physicalfitness.utils.share.ShareManager;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/share/ShareManager;", "", "()V", "mImgRes", "", "", "[Ljava/lang/Integer;", "mShareDialog", "Landroid/app/Dialog;", "mShareInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/WebShareInfoBean;", "mShareStr", "", "umShareListener", "Lcom/umeng/socialize/UMShareListener;", "dismissShareDialog", "", "getScreenShot", "activity", "Landroid/app/Activity;", "position", "initView", "showShareDialog", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ShareManager {

    @Nullable
    private Dialog mShareDialog;
    private WebShareInfoBean mShareInfo;
    private UMShareListener umShareListener;

    @NotNull
    private final Integer[] mImgRes = {Integer.valueOf(R.drawable.dg_weixin), Integer.valueOf(R.drawable.dg_friendcirlce), Integer.valueOf(R.drawable.dg_share_qq), Integer.valueOf(R.drawable.dg_qqzone)};

    @NotNull
    private final int[] mShareStr = {R.string.umeng_socialize_text_weixin_key, R.string.umeng_socialize_text_weixin_circle_key, R.string.umeng_socialize_text_qq_key, R.string.umeng_socialize_text_qq_zone_key};

    private final void dismissShareDialog() {
        Dialog dialog;
        Dialog dialog2 = this.mShareDialog;
        if (dialog2 == null || !dialog2.isShowing() || (dialog = this.mShareDialog) == null) {
            return;
        }
        dialog.cancel();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void getScreenShot(android.app.Activity r8, int r9) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.share.ShareManager.getScreenShot(android.app.Activity, int):void");
    }

    private final void initView(final Activity activity) {
        View inflate = View.inflate(activity, R.layout.layout_share_dialog, null);
        View findViewById = inflate.findViewById(R.id.rv_share);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        final int screenHeight = DensityUtil.getScreenHeight();
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
        Integer[] numArr = this.mImgRes;
        List listOf = CollectionsKt.listOf(Arrays.copyOf(numArr, numArr.length));
        final int i = R.layout.layout_item_share_icon;
        final List mutableList = CollectionsKt.toMutableList((Collection) listOf);
        BaseQuickAdapter<Integer, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<Integer, BaseViewHolder>(i, mutableList) { // from class: com.zjwh.android_wh_physicalfitness.utils.share.ShareManager$initView$adapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Integer num) {
                convert(baseViewHolder, num.intValue());
            }

            public void convert(@NotNull BaseViewHolder holder, int item) {
                int[] iArr;
                Integer[] numArr2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                int i2 = R.id.tv_share_name;
                iArr = ShareManager.this.mShareStr;
                holder.setText(i2, iArr[holder.getAdapterPosition()]);
                int i3 = R.id.iv_share_icon;
                numArr2 = ShareManager.this.mImgRes;
                holder.setImageResource(i3, numArr2[holder.getAdapterPosition()].intValue());
                ImageView imageView = (ImageView) holder.getView(R.id.iv_share_icon);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int i4 = (int) (screenHeight * 0.09d);
                layoutParams.width = i4;
                layoutParams.height = i4;
                imageView.setLayoutParams(layoutParams);
            }
        };
        recyclerView.setAdapter(baseQuickAdapter);
        baseQuickAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: zs0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i2) {
                ShareManager.initView$lambda$0(ShareManager.this, activity, baseQuickAdapter2, view, i2);
            }
        });
        View findViewById2 = inflate.findViewById(R.id.tv_cancel);
        Intrinsics.checkNotNull(findViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) findViewById2).setOnClickListener(new View.OnClickListener() { // from class: at0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareManager.initView$lambda$1(ShareManager.this, view);
            }
        });
        Dialog dialog = new Dialog(activity, R.style.ActionSheetDialogStyle2);
        this.mShareDialog = dialog;
        dialog.setContentView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(ShareManager this$0, Activity activity, BaseQuickAdapter view, View holder, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!TimeCommonUtils.isFastDoubleClick()) {
            this$0.dismissShareDialog();
        }
        this$0.getScreenShot(activity, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(ShareManager this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Dialog dialog = this$0.mShareDialog;
        if (dialog == null || dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    public final void showShareDialog(@NotNull Activity activity, @NotNull WebShareInfoBean mShareInfo, @NotNull UMShareListener umShareListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mShareInfo, "mShareInfo");
        Intrinsics.checkNotNullParameter(umShareListener, "umShareListener");
        this.mShareInfo = mShareInfo;
        this.umShareListener = umShareListener;
        if (this.mShareDialog == null) {
            initView(activity);
        }
        Dialog dialog = this.mShareDialog;
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setGravity(83);
            Dialog dialog2 = this.mShareDialog;
            if (dialog2 != null) {
                dialog2.setCancelable(true);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            attributes.height = (int) (DensityUtil.getScreenHeight() * 0.32d);
            attributes.width = DensityUtil.getScreenWidth();
            window.setAttributes(attributes);
            Dialog dialog3 = this.mShareDialog;
            if (dialog3 != null) {
                dialog3.show();
            }
        }
    }
}
