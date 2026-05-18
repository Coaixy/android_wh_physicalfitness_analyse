package com.zjwh.android_wh_physicalfitness.mvi.tice;

import com.hihonor.adsdk.base.g.j.e.a;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.tice.GeneralBean3;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3;", "", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface TiCeContract3 {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "requestBooked", "", "physicalId", "", "requestBookingCancel", "recordId", "", "requestBookingClick", "selectedId", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void requestBooked(long physicalId);

        void requestBookingCancel(int recordId);

        void requestBookingClick(int selectedId);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001e\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/TiCeContract3$IView;", "", "errorBooked", "", "refreshBooking", "refreshBookingCancel", "msg", "", "showBooked", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/tice/GeneralBean3;", a.Q0, "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void errorBooked();

        void refreshBooking();

        void refreshBookingCancel(@Nullable String msg);

        void showBooked(@NotNull List<GeneralBean3> list, int count);
    }
}
