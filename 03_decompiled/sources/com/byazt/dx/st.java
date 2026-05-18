package com.byazt.dx;

import android.util.SparseArray;
import com.byazt.ek.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public com.byazt.cy.st ix;
    public com.byazt.ek.st l;
    public PluginValueSet st;

    private st(PluginValueSet pluginValueSet) {
        this.st = pluginValueSet;
        if (pluginValueSet != null) {
            com.byazt.cy.st stVar = new com.byazt.cy.st(pluginValueSet.sparseArray());
            this.ix = stVar;
            this.l = stVar.ek();
        }
    }

    public static st st(PluginValueSet pluginValueSet) {
        return new st(pluginValueSet);
    }

    public Map<String, Object> ax() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.iy();
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> c() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null && stVar.k() != null) {
            Object obj = this.l.k().get("qa_config_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public String dm() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.k();
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> dw() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null && stVar.k() != null) {
            Object obj = this.l.k().get("qa_event_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public boolean e() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.ix();
        }
        return false;
    }

    public String eb() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.st();
        }
        return null;
    }

    public String ek() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.st();
        }
        return null;
    }

    public Map<String, Object> f() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.k();
        }
        return null;
    }

    public JSONObject g() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.re();
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> gi() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null && stVar.k() != null) {
            Object obj = this.l.k().get("qa_onetap_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public boolean i() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.dm();
        }
        return false;
    }

    public PluginValueSet ix() {
        return this.st;
    }

    public l iy() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.l();
        }
        return null;
    }

    public String jf() {
        com.byazt.ek.st stVar = this.l;
        return stVar != null ? stVar.mi() : "";
    }

    public boolean k() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.dm();
        }
        return false;
    }

    public Function<SparseArray<Object>, Object> l() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return (Function) pluginValueSet.objectValue(15, Function.class);
        }
        return null;
    }

    public String lg() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.eb();
        }
        return null;
    }

    public int m() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.re();
        }
        return 0;
    }

    public boolean mi() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.l();
        }
        return false;
    }

    public boolean p() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.lg();
        }
        return false;
    }

    public boolean q() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.eb();
        }
        return false;
    }

    public Function<SparseArray<Object>, Object> qj() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null && stVar.k() != null) {
            Object obj = this.l.k().get("qa_preview_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public String re() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.ix();
        }
        return null;
    }

    public boolean sl() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.m();
        }
        return false;
    }

    public int[] t() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.lg();
        }
        return null;
    }

    public boolean v() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.mi();
        }
        return false;
    }

    public boolean x() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null) {
            return stVar.m();
        }
        return false;
    }

    public Function<SparseArray<Object>, Object> z() {
        com.byazt.ek.st stVar = this.l;
        if (stVar != null && stVar.k() != null) {
            Object obj = this.l.k().get("qa_common_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    public boolean st() {
        com.byazt.cy.st stVar = this.ix;
        if (stVar != null) {
            return stVar.e();
        }
        return false;
    }
}
