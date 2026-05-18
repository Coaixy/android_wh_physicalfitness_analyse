package com.opos.mobad.template.cmn.baseview;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {
    public static boolean a(View view, h hVar, MotionEvent motionEvent, f fVar) {
        if (view == null || hVar == null) {
            return true;
        }
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkTouchEventEnable:" + view.getClass().getName());
        boolean a2 = hVar.a(motionEvent);
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkTouchEnable:" + a2);
        if (!a2 && fVar != null) {
            boolean a3 = com.opos.mobad.template.g.a();
            com.opos.cmn.an.f.a.b("InterceptViewTool", "shouldCheckViewMockClick:" + a3);
            fVar.a(view, 3, a3);
        }
        if (com.opos.mobad.template.g.a()) {
            return a2;
        }
        return true;
    }

    public static boolean b(View view, h hVar, f fVar) {
        if (view == null || hVar == null) {
            return true;
        }
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkPerformClickEnable:" + view.getClass().getName());
        boolean a2 = hVar.a();
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkClickEnable:" + a2);
        if (!a2 && fVar != null) {
            boolean a3 = com.opos.mobad.template.g.a();
            com.opos.cmn.an.f.a.b("InterceptViewTool", "shouldCheckViewMockClick:" + a3);
            fVar.a(view, 2, a3);
        }
        if (!com.opos.mobad.template.g.a()) {
            return true;
        }
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkPerformClickEnable:" + view.getClass().getName());
        return a2;
    }

    public static boolean a(View view, h hVar, f fVar) {
        if (view == null || hVar == null) {
            return true;
        }
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkCallOnClickEnable:" + view.getClass().getName());
        boolean a2 = hVar.a();
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkClickEnable:" + a2);
        if (!a2 && fVar != null) {
            boolean a3 = com.opos.mobad.template.g.a();
            com.opos.cmn.an.f.a.b("InterceptViewTool", "shouldCheckViewMockClick:" + a3);
            fVar.a(view, 1, a3);
        }
        if (!com.opos.mobad.template.g.a()) {
            return true;
        }
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkCallOnClickEnable:" + a2);
        return a2;
    }
}
