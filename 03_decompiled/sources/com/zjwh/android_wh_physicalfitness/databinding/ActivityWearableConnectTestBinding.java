package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityWearableConnectTestBinding implements ViewBinding {

    @NonNull
    public final Button btnAuthorizeHuawei;

    @NonNull
    public final Button btnReadSnapshot;

    @NonNull
    public final Button btnStartRealtime;

    @NonNull
    public final Button btnStopRealtime;

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final TextView tvAuthPartition;

    @NonNull
    public final TextView tvConnectionPartition;

    @NonNull
    public final TextView tvReadResult;

    @NonNull
    public final TextView tvRealtimeStatus;

    private ActivityWearableConnectTestBinding(@NonNull ScrollView rootView, @NonNull Button btnAuthorizeHuawei, @NonNull Button btnReadSnapshot, @NonNull Button btnStartRealtime, @NonNull Button btnStopRealtime, @NonNull TextView tvAuthPartition, @NonNull TextView tvConnectionPartition, @NonNull TextView tvReadResult, @NonNull TextView tvRealtimeStatus) {
        this.rootView = rootView;
        this.btnAuthorizeHuawei = btnAuthorizeHuawei;
        this.btnReadSnapshot = btnReadSnapshot;
        this.btnStartRealtime = btnStartRealtime;
        this.btnStopRealtime = btnStopRealtime;
        this.tvAuthPartition = tvAuthPartition;
        this.tvConnectionPartition = tvConnectionPartition;
        this.tvReadResult = tvReadResult;
        this.tvRealtimeStatus = tvRealtimeStatus;
    }

    @NonNull
    public static ActivityWearableConnectTestBinding bind(@NonNull View rootView) {
        int i = R.id.btnAuthorizeHuawei;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.btnReadSnapshot;
            Button button2 = (Button) ViewBindings.findChildViewById(rootView, i);
            if (button2 != null) {
                i = R.id.btnStartRealtime;
                Button button3 = (Button) ViewBindings.findChildViewById(rootView, i);
                if (button3 != null) {
                    i = R.id.btnStopRealtime;
                    Button button4 = (Button) ViewBindings.findChildViewById(rootView, i);
                    if (button4 != null) {
                        i = R.id.tvAuthPartition;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvConnectionPartition;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvReadResult;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvRealtimeStatus;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        return new ActivityWearableConnectTestBinding((ScrollView) rootView, button, button2, button3, button4, textView, textView2, textView3, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityWearableConnectTestBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityWearableConnectTestBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_wearable_connect_test, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
