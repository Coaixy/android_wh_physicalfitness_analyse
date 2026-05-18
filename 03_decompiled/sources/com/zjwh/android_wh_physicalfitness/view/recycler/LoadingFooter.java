package com.zjwh.android_wh_physicalfitness.view.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class LoadingFooter extends RelativeLayout {
    private View mLoadingView;
    private View mNetworkErrorView;
    private View mNormalView;
    protected State mState;
    private View mTheEndView;

    /* renamed from: com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zjwh$android_wh_physicalfitness$view$recycler$LoadingFooter$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$com$zjwh$android_wh_physicalfitness$view$recycler$LoadingFooter$State = iArr;
            try {
                iArr[State.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$view$recycler$LoadingFooter$State[State.Loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$view$recycler$LoadingFooter$State[State.TheEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$zjwh$android_wh_physicalfitness$view$recycler$LoadingFooter$State[State.NetWorkError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum State {
        Normal,
        TheEnd,
        Loading,
        NetWorkError,
        Remove
    }

    public LoadingFooter(Context context) {
        super(context);
        this.mState = State.Normal;
        init(context);
    }

    public State getState() {
        return this.mState;
    }

    public void init(Context context) {
        View.inflate(context, R.layout.load_more_footer, this);
        setOnClickListener(null);
        setState(State.Normal, true);
    }

    public void setState(State status) {
        setState(status, true);
    }

    public void setState(State status, boolean showView) {
        if (this.mState == status) {
            return;
        }
        this.mState = status;
        int i = AnonymousClass1.$SwitchMap$com$zjwh$android_wh_physicalfitness$view$recycler$LoadingFooter$State[status.ordinal()];
        if (i == 1) {
            setOnClickListener(null);
            View view = this.mLoadingView;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.mTheEndView;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.mNetworkErrorView;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.mNormalView;
            if (view4 == null) {
                this.mNormalView = ((ViewStub) findViewById(R.id.normal_viewstub)).inflate();
            } else {
                view4.setVisibility(0);
            }
            this.mNormalView.setVisibility(showView ? 0 : 8);
            return;
        }
        if (i == 2) {
            setOnClickListener(null);
            View view5 = this.mNormalView;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = this.mTheEndView;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            View view7 = this.mNetworkErrorView;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            View view8 = this.mLoadingView;
            if (view8 == null) {
                this.mLoadingView = ((ViewStub) findViewById(R.id.loading_viewstub)).inflate();
            } else {
                view8.setVisibility(0);
            }
            this.mLoadingView.setVisibility(showView ? 0 : 8);
            return;
        }
        if (i == 3) {
            setOnClickListener(null);
            View view9 = this.mNormalView;
            if (view9 != null) {
                view9.setVisibility(8);
            }
            View view10 = this.mLoadingView;
            if (view10 != null) {
                view10.setVisibility(8);
            }
            View view11 = this.mNetworkErrorView;
            if (view11 != null) {
                view11.setVisibility(8);
            }
            View view12 = this.mTheEndView;
            if (view12 == null) {
                this.mTheEndView = ((ViewStub) findViewById(R.id.end_viewstub)).inflate();
            } else {
                view12.setVisibility(0);
            }
            this.mTheEndView.setVisibility(showView ? 0 : 8);
            return;
        }
        if (i != 4) {
            return;
        }
        View view13 = this.mNormalView;
        if (view13 != null) {
            view13.setVisibility(8);
        }
        View view14 = this.mLoadingView;
        if (view14 != null) {
            view14.setVisibility(8);
        }
        View view15 = this.mTheEndView;
        if (view15 != null) {
            view15.setVisibility(8);
        }
        View view16 = this.mNetworkErrorView;
        if (view16 == null) {
            this.mNetworkErrorView = ((ViewStub) findViewById(R.id.network_error_viewstub)).inflate();
        } else {
            view16.setVisibility(0);
        }
        this.mNetworkErrorView.setVisibility(showView ? 0 : 8);
    }

    public LoadingFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mState = State.Normal;
        init(context);
    }

    public LoadingFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mState = State.Normal;
        init(context);
    }
}
