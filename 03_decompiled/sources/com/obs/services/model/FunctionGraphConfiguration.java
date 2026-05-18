package com.obs.services.model;

import com.obs.services.model.AbstractNotification;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class FunctionGraphConfiguration extends AbstractNotification {
    private String functionGraph;

    public FunctionGraphConfiguration() {
    }

    public String getFunctionGraph() {
        return this.functionGraph;
    }

    public void setFunctionGraph(String str) {
        this.functionGraph = str;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "FunctionGraphConfiguration [id=" + this.id + ", functionGraph=" + this.functionGraph + ", events=" + this.events + ", filter=" + this.filter + "]";
    }

    public FunctionGraphConfiguration(String str, AbstractNotification.Filter filter, String str2, List<EventTypeEnum> list) {
        super(str, filter, list);
        this.functionGraph = str2;
    }
}
