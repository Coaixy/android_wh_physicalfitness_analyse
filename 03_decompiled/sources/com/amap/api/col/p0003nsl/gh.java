package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import com.amap.api.navi.AMapNavi;
import com.amap.api.navi.AmapNaviPage;
import com.amap.api.navi.AmapNaviType;
import com.amap.api.navi.AmapRouteActivity;
import com.amap.api.navi.R;
import com.amap.api.navi.enums.MapStyle;
import com.amap.api.navi.view.nightmode.NightMode;
import com.amap.api.navi.view.nightmode.NightModeCheckBox;
import com.amap.api.navi.view.nightmode.NightModeImageView;
import com.amap.api.navi.view.nightmode.NightModeLinearLayout;
import com.amap.api.navi.view.nightmode.NightModeRadioButton;
import com.amap.api.navi.view.nightmode.NightModeRadioImageView;
import com.amap.api.navi.view.nightmode.NightModeTextView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gh extends PopupWindow implements NightMode {

    /* renamed from: a, reason: collision with root package name */
    private static int f2642a = 10;
    private NightModeTextView A;
    private NightModeTextView B;
    private NightModeTextView C;
    private NightModeRadioButton D;
    private NightModeRadioButton E;
    private NightModeCheckBox F;
    private NightModeRadioButton G;
    private NightModeRadioButton H;
    private RadioGroup I;
    private NightModeRadioButton J;
    private NightModeRadioButton K;
    private NightModeRadioButton L;
    private NightModeCheckBox M;
    private ViewGroup N;
    private NightModeRadioImageView O;
    private NightModeRadioImageView P;
    private int Q;
    private int R;
    private Drawable S;
    private Drawable T;
    private Drawable U;
    private Drawable V;
    private Drawable W;
    private Drawable X;
    private Drawable Y;
    private Drawable Z;
    private Drawable aa;
    private Drawable ab;
    private Drawable ac;
    private Drawable ad;
    private Context b;
    private Resources c;
    private NightModeLinearLayout d;
    private NightModeLinearLayout e;
    private NightModeLinearLayout f;
    private NightModeLinearLayout g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private a m;
    private NightModeTextView n;
    private NightModeTextView o;
    private NightModeTextView p;
    private NightModeTextView q;
    private NightModeImageView r;
    private NightModeImageView s;
    private NightModeImageView t;
    private NightModeImageView u;
    private NightModeLinearLayout v;
    private NightModeLinearLayout w;
    private NightModeLinearLayout x;
    private NightModeLinearLayout y;
    private NightModeLinearLayout z;

    public interface a {
        void a(int i);

        void a(MapStyle mapStyle);

        void a(boolean z);

        void b(int i);

        void b(boolean z);
    }

    public gh(Context context, boolean z) {
        this.b = context;
        this.c = ib.b(context);
        this.l = z;
        p();
        setTouchInterceptor(new View.OnTouchListener() { // from class: com.amap.api.col.3nsl.gh.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                gh.a();
                return false;
            }
        });
        NightModeLinearLayout nightModeLinearLayout = (NightModeLinearLayout) ib.a(context, R.layout.amap_navi_lbs_route_foot_layout_strategy, null);
        this.z = nightModeLinearLayout;
        this.v = (NightModeLinearLayout) nightModeLinearLayout.findViewById(R.id.navi_sdk_layout_strategy);
        this.w = (NightModeLinearLayout) this.z.findViewById(R.id.navi_sdk_rly_broadcast);
        this.x = (NightModeLinearLayout) this.z.findViewById(R.id.navigation_mode_view);
        this.y = (NightModeLinearLayout) this.z.findViewById(R.id.navigation_dayNight_mode);
        this.ad = this.c.getDrawable(R.drawable.amap_default_navi_setting_motor_default_light_selected);
        this.ac = this.c.getDrawable(R.drawable.amap_default_navi_setting_motor_default_light_day);
        if (AmapNaviPage.getInstance().showVoiceAssistEnable() && this.l) {
            this.z.findViewById(R.id.navi_music_mode_view).setVisibility(0);
        }
        this.w.setVisibility(this.l ? 0 : 8);
        this.x.setVisibility(this.l ? 0 : 8);
        this.y.setVisibility(this.l ? 0 : 8);
        ((Button) this.z.findViewById(R.id.navi_sdk_strategy_select_complete)).setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    gh.this.dismiss();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
        k();
        i();
        h();
        g();
        e();
        f();
        a(this.b);
        setContentView(this.z);
        j();
        setHeight(-1);
        setWidth(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(-1342177280));
        g(this.b);
    }

    private void l() {
        a(AmapRouteActivity.isMuteMode ? 3 : ga.a(this.b, "SCALE_BROADCAST_CHANGE", 2));
    }

    private void m() {
        this.Q = -16777216;
        this.R = -1;
        this.S = this.c.getDrawable(R.drawable.amap_navi_route_select_tab_bg);
        this.T = this.c.getDrawable(R.drawable.amap_navi_strategy_select_tab_bg_pressed);
        this.U = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_jam);
        this.V = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_jam_press);
        this.W = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_fee);
        this.X = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_fee_press);
        this.Y = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_highway);
        this.Z = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_highway_press);
        this.aa = this.c.getDrawable(R.drawable.amap_navi_preference_highway_preferred);
        this.ab = this.c.getDrawable(R.drawable.amap_navi_preference_highway_preferred_press);
    }

    private void n() {
        this.Q = Color.parseColor("#7F202022");
        this.R = Color.parseColor("#CC202022");
        this.S = this.c.getDrawable(R.drawable.amap_navi_route_select_tab_bg_white);
        this.T = this.c.getDrawable(R.drawable.amap_navi_strategy_select_tab_bg_pressed_white);
        this.U = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_jam_white);
        this.V = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_jam_press_white);
        this.W = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_fee_white);
        this.X = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_fee_press_white);
        this.Y = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_highway_white);
        this.Z = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_highway_press_white);
        this.aa = this.c.getDrawable(R.drawable.amap_navi_preference_highway_preferred_white);
        this.ab = this.c.getDrawable(R.drawable.amap_navi_preference_highway_preferred_press_white);
    }

    private void o() {
        this.S = this.c.getDrawable(R.drawable.amap_navi_route_select_tab_bg_black);
        this.T = this.c.getDrawable(R.drawable.amap_navi_strategy_select_tab_bg_pressed_black);
        this.Q = Color.parseColor("#B4343437");
        this.R = Color.parseColor("#FF343437");
        this.U = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_jam_black);
        this.V = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_jam_press_black);
        this.W = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_fee_black);
        this.X = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_fee_press_black);
        this.Y = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_highway_black);
        this.Z = this.c.getDrawable(R.drawable.amap_navi_preference_avoid_highway_press_black);
        this.aa = this.c.getDrawable(R.drawable.amap_navi_preference_highway_preferred_black);
        this.ab = this.c.getDrawable(R.drawable.amap_navi_preference_highway_preferred_press_black);
    }

    private void p() {
        if (this.l) {
            return;
        }
        int i = ib.f2750a;
        if (i == 2131099651) {
            o();
        } else if (i == 2131099650) {
            n();
        } else {
            m();
        }
    }

    @Override // com.amap.api.navi.view.nightmode.NightMode
    public final void processNightMode(boolean z) {
        int i;
        if (!this.l || (i = ib.f2750a) == 2131099651 || i == 2131099650) {
            return;
        }
        for (NightMode nightMode : d()) {
            if (nightMode != null) {
                nightMode.processNightMode(z);
            }
        }
    }

    public static void c() {
        f2642a--;
    }

    private List<NightMode> d() {
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.z);
        a(linkedList, this.z);
        return linkedList;
    }

    private void e() {
        NightModeCheckBox nightModeCheckBox = (NightModeCheckBox) this.z.findViewById(R.id.chk_scale_auto_change);
        this.M = nightModeCheckBox;
        nightModeCheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ga.j(view.getContext(), gh.this.M.isChecked());
                if (gh.this.m != null) {
                    gh.this.m.a(gh.this.M.isChecked());
                }
            }
        });
    }

    private void f() {
        this.F = (NightModeCheckBox) this.z.findViewById(R.id.call_change);
        this.H = (NightModeRadioButton) this.z.findViewById(R.id.navi_music_mode_1);
        this.G = (NightModeRadioButton) this.z.findViewById(R.id.navi_music_mode_2);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r2v3 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    AMapNavi aMapNavi = AMapNavi.getInstance(view.getContext());
                    if (view.getId() == 2147479785) {
                        aMapNavi.setListenToVoiceDuringCall(gh.this.F.isChecked());
                        if (gh.this.m != null) {
                            a unused = gh.this.m;
                            return;
                        }
                        return;
                    }
                    ?? r2 = view.getId() == 2147479789 ? 1 : 0;
                    gh.this.G.setSelected(r2);
                    gh.this.H.setSelected(r2 ^ 1);
                    aMapNavi.setControlMusicVolumeMode(r2);
                    if (gh.this.m != null) {
                        a unused2 = gh.this.m;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.F.setOnClickListener(onClickListener);
        this.G.setOnClickListener(onClickListener);
        this.H.setOnClickListener(onClickListener);
    }

    private void g() {
        this.D = (NightModeRadioButton) this.z.findViewById(R.id.navigation_3d_up_radio_btn);
        this.E = (NightModeRadioButton) this.z.findViewById(R.id.navigation_2d_north_radio_btn);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.5
            /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick(android.view.View r6) {
                /*
                    r5 = this;
                    int r0 = r6.getId()
                    r1 = 2147479765(0x7ffff0d5, float:NaN)
                    r2 = 0
                    r3 = 1
                    r4 = 2
                    if (r0 != r1) goto L20
                    com.amap.api.col.3nsl.gh r0 = com.amap.api.col.p0003nsl.gh.this
                    com.amap.api.navi.view.nightmode.NightModeRadioButton r0 = com.amap.api.col.p0003nsl.gh.f(r0)
                    r0.setSelected(r3)
                    com.amap.api.col.3nsl.gh r0 = com.amap.api.col.p0003nsl.gh.this
                    com.amap.api.navi.view.nightmode.NightModeRadioButton r0 = com.amap.api.col.p0003nsl.gh.g(r0)
                    r0.setSelected(r2)
                L1e:
                    r3 = r4
                    goto L37
                L20:
                    r1 = 2147479766(0x7ffff0d6, float:NaN)
                    if (r0 != r1) goto L1e
                    com.amap.api.col.3nsl.gh r0 = com.amap.api.col.p0003nsl.gh.this
                    com.amap.api.navi.view.nightmode.NightModeRadioButton r0 = com.amap.api.col.p0003nsl.gh.f(r0)
                    r0.setSelected(r2)
                    com.amap.api.col.3nsl.gh r0 = com.amap.api.col.p0003nsl.gh.this
                    com.amap.api.navi.view.nightmode.NightModeRadioButton r0 = com.amap.api.col.p0003nsl.gh.g(r0)
                    r0.setSelected(r3)
                L37:
                    android.content.Context r6 = r6.getContext()
                    com.amap.api.col.p0003nsl.ga.c(r6, r3)
                    com.amap.api.col.3nsl.gh r6 = com.amap.api.col.p0003nsl.gh.this
                    com.amap.api.col.3nsl.gh$a r6 = com.amap.api.col.p0003nsl.gh.b(r6)
                    if (r6 == 0) goto L4f
                    com.amap.api.col.3nsl.gh r6 = com.amap.api.col.p0003nsl.gh.this
                    com.amap.api.col.3nsl.gh$a r6 = com.amap.api.col.p0003nsl.gh.b(r6)
                    r6.a(r3)
                L4f:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.gh.AnonymousClass5.onClick(android.view.View):void");
            }
        };
        this.D.setOnClickListener(onClickListener);
        this.E.setOnClickListener(onClickListener);
    }

    private void h() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int id = view.getId();
                MapStyle mapStyle = MapStyle.AUTO;
                if (id == 2147479770) {
                    gh.this.A.setSelected(true);
                    gh.this.B.setSelected(false);
                    gh.this.C.setSelected(false);
                } else if (id == 2147479771) {
                    mapStyle = MapStyle.DAY;
                    gh.this.A.setSelected(false);
                    gh.this.B.setSelected(true);
                    gh.this.C.setSelected(false);
                } else if (id == 2147479772) {
                    mapStyle = MapStyle.NIGHT;
                    gh.this.A.setSelected(false);
                    gh.this.B.setSelected(false);
                    gh.this.C.setSelected(true);
                }
                ga.a(view.getContext(), mapStyle.getValue());
                if (gh.this.m != null) {
                    gh.this.m.a(mapStyle);
                }
            }
        };
        NightModeTextView nightModeTextView = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_nightmode_select_auto);
        this.A = nightModeTextView;
        nightModeTextView.setOnClickListener(onClickListener);
        NightModeTextView nightModeTextView2 = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_nightmode_select_day);
        this.B = nightModeTextView2;
        nightModeTextView2.setOnClickListener(onClickListener);
        NightModeTextView nightModeTextView3 = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_nightmode_select_night);
        this.C = nightModeTextView3;
        nightModeTextView3.setOnClickListener(onClickListener);
    }

    private void i() {
        this.d = (NightModeLinearLayout) this.z.findViewById(R.id.navi_sdk_strategy_select_tab1);
        this.e = (NightModeLinearLayout) this.z.findViewById(R.id.navi_sdk_strategy_select_tab2);
        this.f = (NightModeLinearLayout) this.z.findViewById(R.id.navi_sdk_strategy_select_tab3);
        this.g = (NightModeLinearLayout) this.z.findViewById(R.id.navi_sdk_strategy_select_tab4);
        this.r = (NightModeImageView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab1_image);
        this.s = (NightModeImageView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab2_image);
        this.t = (NightModeImageView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab3_image);
        this.u = (NightModeImageView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab4_image);
        this.n = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab1_text);
        this.o = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab2_text);
        this.p = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab3_text);
        this.q = (NightModeTextView) this.z.findViewById(R.id.navi_sdk_strategy_select_tab4_text);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    if (AmapNaviPage.getInstance().getNaviType() == AmapNaviType.MOTORCYCLE) {
                        gh.this.c(view.getId());
                    } else {
                        gh.this.b(view.getId());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        this.d.setOnClickListener(onClickListener);
        this.e.setOnClickListener(onClickListener);
        this.f.setOnClickListener(onClickListener);
        this.g.setOnClickListener(onClickListener);
        if (!AmapNaviPage.getInstance().isShowRouteStrategyPreferenceView()) {
            this.v.setVisibility(8);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.w.getLayoutParams();
            layoutParams.topMargin = 0;
            this.w.setLayoutParams(layoutParams);
        }
        if (this.l) {
            return;
        }
        this.d.processNightMode(false);
        this.r.processNightMode(false);
        this.n.processNightMode(false);
        this.e.processNightMode(false);
        this.s.processNightMode(false);
        this.o.processNightMode(false);
        this.f.processNightMode(false);
        this.t.processNightMode(false);
        this.p.processNightMode(false);
        this.g.processNightMode(false);
        this.u.processNightMode(false);
        this.q.processNightMode(false);
    }

    private void j() {
        final boolean b = hs.b();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int id = view.getId();
                boolean z = false;
                if (id != 2147479780 && id == 2147479781) {
                    z = true;
                }
                gh.this.a(z, b);
                ga.l(gh.this.b, z);
                if (gh.this.m != null) {
                    gh.this.m.b(z);
                }
            }
        };
        this.N = (ViewGroup) this.z.findViewById(R.id.navi_whole_road_condition);
        NightModeRadioImageView nightModeRadioImageView = (NightModeRadioImageView) this.z.findViewById(R.id.navi_whole_road_condition_tmc);
        this.O = nightModeRadioImageView;
        nightModeRadioImageView.setOnClickListener(onClickListener);
        NightModeRadioImageView nightModeRadioImageView2 = (NightModeRadioImageView) this.z.findViewById(R.id.navi_whole_road_condition_eagle);
        this.P = nightModeRadioImageView2;
        nightModeRadioImageView2.setOnClickListener(onClickListener);
        a(false);
        a(ga.a(this.b, "MUSIC_SHOW_EAGLE_MAP_MODE", false), b);
    }

    private void k() {
        this.I = (RadioGroup) this.z.findViewById(R.id.navi_sdk_rg_broadcast_model);
        this.J = (NightModeRadioButton) this.z.findViewById(R.id.navi_sdk_rly_btn_left);
        this.K = (NightModeRadioButton) this.z.findViewById(R.id.navi_sdk_rly_btn_center);
        this.L = (NightModeRadioButton) this.z.findViewById(R.id.navi_sdk_rly_btn_right);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.amap.api.col.3nsl.gh.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int id = view.getId();
                gh.this.a(id == 2147479759 ? 2 : id == 2147479760 ? 1 : id == 2147479761 ? 3 : -1);
            }
        };
        this.J.setOnClickListener(onClickListener);
        this.K.setOnClickListener(onClickListener);
        this.L.setOnClickListener(onClickListener);
    }

    public static int b() {
        return f2642a;
    }

    private void c(Context context) {
        boolean a2 = ga.a(context, "LISTEN_TO_VOICE_DURING_CALL", false);
        boolean z = ga.a(context, "MUSIC_VOLUME_MODE", 0) == 1;
        this.F.setChecked(a2);
        this.G.setSelected(z);
        this.H.setSelected(!z);
    }

    public static void a() {
        f2642a = 10;
    }

    private void b(Context context) {
        this.M.setChecked(ga.a(context, "SCALE_AUTO_CHANGE", true));
    }

    private void e(Context context) {
        MapStyle mapStyle = MapStyle.AUTO;
        int a2 = ga.a(context, "DAY_NIGHT_MODE", mapStyle.getValue());
        this.A.setSelected(a2 == mapStyle.getValue());
        this.B.setSelected(a2 == MapStyle.DAY.getValue());
        this.C.setSelected(a2 == MapStyle.NIGHT.getValue());
    }

    private void d(Context context) {
        int a2 = ga.a(context, "CAR_DIRECTION_MODE", 2);
        if (a2 == 2) {
            this.D.setSelected(true);
            this.E.setSelected(false);
        } else if (a2 == 1) {
            this.D.setSelected(false);
            this.E.setSelected(true);
        }
    }

    public final void a(a aVar) {
        this.m = aVar;
    }

    private void a(List<NightMode> list, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            KeyEvent.Callback childAt = viewGroup.getChildAt(i);
            if (childAt instanceof NightMode) {
                list.add((NightMode) childAt);
            }
            if (childAt instanceof ViewGroup) {
                a(list, (ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(int i) {
        if (i == 2147479745) {
            boolean z = !this.h;
            this.h = z;
            ga.b(this.b, z);
            this.d.setSelected(this.h);
            return false;
        }
        if (i == 2147479748) {
            boolean z2 = !this.i;
            this.i = z2;
            ga.c(this.b, z2);
            if (this.i && this.k) {
                this.g.performClick();
            }
            this.e.setSelected(this.i);
            return false;
        }
        if (i == 2147479751) {
            boolean z3 = !this.j;
            this.j = z3;
            ga.d(this.b, z3);
            if (this.j && this.k) {
                this.g.performClick();
            }
            this.f.setSelected(this.j);
            return false;
        }
        if (i != 2147479754) {
            return false;
        }
        boolean z4 = !this.k;
        this.k = z4;
        ga.e(this.b, z4);
        if (this.k && this.j) {
            this.f.performClick();
        }
        if (this.k && this.i) {
            this.e.performClick();
        }
        this.g.setSelected(this.k);
        return false;
    }

    private void g(Context context) {
        if (AmapNaviPage.getInstance().getNaviType() == AmapNaviType.MOTORCYCLE) {
            this.r.setDayModeImage(ib.b(context).getDrawable(R.drawable.ns_preference_default_moto_selector_day));
            this.r.setNightModeImage(ib.b(context).getDrawable(R.drawable.ns_preference_default_moto_selector_night));
            this.r.setImageDrawable(this.h ? this.ad : this.ac);
            this.r.processNightMode(false);
            this.n.setText("高德推荐");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(int i) {
        if (i == 2147479745) {
            if (this.h) {
                return true;
            }
            this.h = true;
            this.i = false;
            this.j = false;
            this.k = false;
        } else if (i == 2147479748) {
            boolean z = !this.i;
            this.i = z;
            if (!z) {
                this.h = true;
            } else {
                this.h = false;
            }
            this.j = false;
            this.k = false;
        } else if (i == 2147479751) {
            boolean z2 = !this.j;
            this.j = z2;
            if (!z2) {
                this.h = true;
            } else {
                this.h = false;
            }
            this.i = false;
            this.k = false;
        } else if (i == 2147479754) {
            boolean z3 = !this.k;
            this.k = z3;
            if (!z3) {
                this.h = true;
            } else {
                this.h = false;
            }
            this.i = false;
            this.j = false;
        }
        ga.f(this.b, this.h);
        ga.g(this.b, this.i);
        ga.h(this.b, this.j);
        ga.i(this.b, this.k);
        this.d.setSelected(this.h);
        this.e.setSelected(this.i);
        this.f.setSelected(this.j);
        this.g.setSelected(this.k);
        return true;
    }

    private void f(Context context) {
        if (AmapNaviPage.getInstance().getNaviType() == AmapNaviType.MOTORCYCLE) {
            boolean a2 = ga.a(context, "NAVI_STRATEGY_TAB1_MOTO", true);
            this.h = a2;
            this.d.setSelected(a2);
            boolean a3 = ga.a(context, "NAVI_STRATEGY_TAB2_MOTO", false);
            this.i = a3;
            this.e.setSelected(a3);
            boolean a4 = ga.a(context, "NAVI_STRATEGY_TAB3_MOTO", false);
            this.j = a4;
            this.f.setSelected(a4);
            boolean a5 = ga.a(context, "NAVI_STRATEGY_TAB4_MOTO", false);
            this.k = a5;
            this.g.setSelected(a5);
            return;
        }
        boolean a6 = ga.a(context, "NAVI_STRATEGY_TAB1");
        this.h = a6;
        this.d.setSelected(a6);
        boolean a7 = ga.a(context, "NAVI_STRATEGY_TAB2");
        this.i = a7;
        this.e.setSelected(a7);
        boolean a8 = ga.a(context, "NAVI_STRATEGY_TAB3");
        this.j = a8;
        this.f.setSelected(a8);
        boolean a9 = ga.a(context, "NAVI_STRATEGY_TAB4");
        this.k = a9;
        this.g.setSelected(a9);
    }

    public final void a(boolean z) {
        NightModeRadioImageView nightModeRadioImageView = this.O;
        if (nightModeRadioImageView == null || this.P == null) {
            return;
        }
        if (z) {
            nightModeRadioImageView.setScale(16.0f, 7.0f);
            this.P.setScale(16.0f, 7.0f);
        } else {
            nightModeRadioImageView.setScale(16.0f, 9.0f);
            this.P.setScale(16.0f, 9.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, boolean z2) {
        if (AmapNaviPage.getInstance().getNaviType() == AmapNaviType.DRIVER && this.l && z2) {
            this.N.setVisibility(0);
            if (z) {
                this.P.setSelect(true);
                this.O.setSelect(false);
                return;
            } else {
                this.P.setSelect(false);
                this.O.setSelect(true);
                return;
            }
        }
        this.N.setVisibility(8);
    }

    public final void a(Context context) {
        l();
        f(context);
        e(context);
        d(context);
        b(context);
        c(context);
    }

    public final void a(int i) {
        boolean z = i == 3;
        try {
            AMapNavi aMapNavi = AMapNavi.getInstance(this.b);
            a();
            if (i == 3) {
                this.I.check(R.id.navi_sdk_rly_btn_right);
            } else {
                this.I.check(i == 2 ? R.id.navi_sdk_rly_btn_left : R.id.navi_sdk_rly_btn_center);
                ga.b(this.b, i);
                aMapNavi.setBroadcastMode(i);
            }
            ga.a(this.b, z);
            if (aMapNavi.getIsUseInnerVoice()) {
                if (z) {
                    aMapNavi.stopSpeak();
                } else {
                    aMapNavi.startSpeak();
                }
            }
            a aVar = this.m;
            if (aVar != null) {
                aVar.b(i);
            }
            gn.a("composite", "broadcast:".concat(String.valueOf(i)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
