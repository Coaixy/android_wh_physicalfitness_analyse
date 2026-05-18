package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.view.View;
import androidx.core.view.GravityCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.zjwh.android_wh_physicalfitness.adapter.SemesterListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAttendanceListBinding;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceListContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/AttendanceListActivity$initSemesterView$1", "Lcom/chad/library/adapter/base/listener/OnItemClickListener;", "onItemClick", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceListActivity$initSemesterView$1 implements OnItemClickListener {
    final /* synthetic */ AttendanceListActivity this$0;

    public AttendanceListActivity$initSemesterView$1(AttendanceListActivity attendanceListActivity) {
        this.this$0 = attendanceListActivity;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<?, ?> adapter, @NotNull View view, int position) {
        SemesterListAdapter semesterListAdapter;
        ActivityAttendanceListBinding binding;
        AttendanceListContract.IPresenter iPresenter;
        AttendanceListContract.IPresenter iPresenter2;
        AttendanceListContract.IPresenter iPresenter3;
        AttendanceListContract.IPresenter iPresenter4;
        AttendanceListContract.IPresenter iPresenter5;
        ActivityAttendanceListBinding binding2;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        semesterListAdapter = this.this$0.mDrawerAdapter;
        Intrinsics.checkNotNull(semesterListAdapter);
        SemesterInfo item = semesterListAdapter.getItem(position);
        binding = this.this$0.getBinding();
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.END)) {
            binding2 = this.this$0.getBinding();
            binding2.drawerLayout.closeDrawer(GravityCompat.END);
        }
        int sid = item.getSid();
        iPresenter = this.this$0.mPresenter;
        if (sid == iPresenter.getMCurSId()) {
            return;
        }
        iPresenter2 = this.this$0.mPresenter;
        iPresenter2.changeSemester(item);
        iPresenter3 = this.this$0.mPresenter;
        iPresenter3.getTabData(item.getSid());
        iPresenter4 = this.this$0.mPresenter;
        iPresenter5 = this.this$0.mPresenter;
        iPresenter4.getList(iPresenter5.getMStatus(), item.getSid());
    }
}
