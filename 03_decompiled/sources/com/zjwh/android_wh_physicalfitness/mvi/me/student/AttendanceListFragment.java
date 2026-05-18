package com.zjwh.android_wh_physicalfitness.mvi.me.student;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentAttendanceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.SignResModel;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.AttendanceRefEvt;
import com.zjwh.android_wh_physicalfitness.mvi.me.student.AttendanceListFragment;
import com.zjwh.android_wh_physicalfitness.view.SegmentControlView;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0015H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/student/AttendanceListFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentAttendanceListBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "colors", "", "curIndex", "", "datas", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/SignResModel;", "Lkotlin/collections/ArrayList;", "isPrepared", "", "mAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "initRecyclerView", "", "initView", "loadData", "onResume", "Companion", "MyAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttendanceListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttendanceListFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/student/AttendanceListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceListFragment extends BaseFragment<FragmentAttendanceListBinding> implements StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int curIndex;
    private boolean isPrepared;

    @Nullable
    private BaseQuickAdapter<SignResModel, BaseViewHolder> mAdapter;

    @NotNull
    private final ArrayList<SignResModel> datas = new ArrayList<>();

    @NotNull
    private final int[] colors = {-16727669, -48072, -13421773};

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/student/AttendanceListFragment$Companion;", "", "()V", "instance", "Landroidx/fragment/app/Fragment;", "curIndex", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment instance(int curIndex) {
            AttendanceListFragment attendanceListFragment = new AttendanceListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("curIndex", curIndex);
            attendanceListFragment.setArguments(bundle);
            return attendanceListFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/student/AttendanceListFragment$MyAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/SignResModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "layoutId", "", "datas", "", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/student/AttendanceListFragment;ILjava/util/List;)V", "onBind", "", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyAdapter extends BaseQuickAdapter<SignResModel, BaseViewHolder> {
        private boolean onBind;

        public MyAdapter(int i, @Nullable List<SignResModel> list) {
            super(i, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void convert$lambda$0(MyAdapter this$0, BaseViewHolder holder, AttendanceListFragment this$1, int i) {
            int layoutPosition;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(holder, "$holder");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (this$0.onBind || (layoutPosition = holder.getLayoutPosition()) == -1 || layoutPosition >= this$1.datas.size()) {
                return;
            }
            ((SignResModel) this$1.datas.get(layoutPosition)).status = i + 1;
            if (this$1.curIndex != 0) {
                this$1.datas.remove(layoutPosition);
                BaseQuickAdapter baseQuickAdapter = this$1.mAdapter;
                Intrinsics.checkNotNull(baseQuickAdapter);
                baseQuickAdapter.notifyItemRemoved(layoutPosition);
                if (this$1.datas.size() <= 0) {
                    Context context = this$0.getContext();
                    Intrinsics.checkNotNull(context);
                    this$1.showEmptyLayout(ContextCompat.getDrawable(context, R.drawable.empty_smart_attendance_icon), this$1.getString(R.string.noattendance));
                }
            }
            EventBus.getDefault().post(new AttendanceRefEvt(true));
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(@NotNull final BaseViewHolder holder, @NotNull SignResModel item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            this.onBind = true;
            holder.setText(R.id.tv_studentname, item.name);
            holder.setText(R.id.tv_studentnumber, item.campusId);
            SegmentControlView segmentControlView = (SegmentControlView) holder.getView(R.id.scv);
            segmentControlView.setTextColors(AttendanceListFragment.this.colors);
            segmentControlView.setSelectedIndex(item.status - 1);
            this.onBind = false;
            final AttendanceListFragment attendanceListFragment = AttendanceListFragment.this;
            segmentControlView.setOnSegmentChangedListener(new SegmentControlView.OnSegmentChangedListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.student.OooO00o
                @Override // com.zjwh.android_wh_physicalfitness.view.SegmentControlView.OnSegmentChangedListener
                public final void onSegmentChanged(int i) {
                    AttendanceListFragment.MyAdapter.convert$lambda$0(AttendanceListFragment.MyAdapter.this, holder, attendanceListFragment, i);
                }
            });
        }
    }

    private final void initRecyclerView() {
        getBinding().rvAttendance.setLayoutManager(new LinearLayoutManager(getActivity()));
        ArrayList<SignResModel> arrayList = this.datas;
        if (arrayList == null || arrayList.size() <= 0) {
            showEmptyLayout(ContextCompat.getDrawable(requireContext(), R.drawable.empty_smart_attendance_icon), getString(R.string.noattendance));
            return;
        }
        showComplete();
        this.mAdapter = new MyAdapter(R.layout.item_student_attendance, this.datas);
        getBinding().rvAttendance.setAdapter(this.mAdapter);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.curIndex = arguments.getInt("curIndex");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        CheckAttendanceActivity checkAttendanceActivity;
        List<SignResModel> list;
        super.onResume();
        if (getContext() == null || !this.isPrepared || (checkAttendanceActivity = (CheckAttendanceActivity) getActivity()) == null) {
            return;
        }
        this.datas.clear();
        int i = this.curIndex;
        if (i == 0) {
            List<SignResModel> list2 = checkAttendanceActivity.all;
            if (list2 != null) {
                this.datas.addAll(list2);
            }
        } else if (i == 1) {
            List<SignResModel> list3 = checkAttendanceActivity.attend;
            if (list3 != null) {
                this.datas.addAll(list3);
            }
        } else if (i == 2) {
            List<SignResModel> list4 = checkAttendanceActivity.absence;
            if (list4 != null) {
                this.datas.addAll(list4);
            }
        } else if (i == 3 && (list = checkAttendanceActivity.leave) != null) {
            this.datas.addAll(list);
        }
        initRecyclerView();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout() {
        StatusAction.DefaultImpls.showEmptyLayout(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, drawable, charSequence, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLoading(@RawRes int i) {
        StatusAction.DefaultImpls.showLoading(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence) {
        StatusAction.DefaultImpls.showEmptyLayout(this, drawable, charSequence);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, drawable, charSequence, onRetryListener);
    }
}
