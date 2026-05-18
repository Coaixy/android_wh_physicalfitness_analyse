package com.obs.services.model;

import com.obs.services.model.AbstractNotification;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TopicConfiguration extends AbstractNotification {
    private String topic;

    public TopicConfiguration() {
    }

    public String getTopic() {
        return this.topic;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "TopicConfiguration [id=" + this.id + ", topic=" + this.topic + ", events=" + this.events + ", filter=" + this.filter + "]";
    }

    public TopicConfiguration(String str, AbstractNotification.Filter filter, String str2, List<EventTypeEnum> list) {
        super(str, filter, list);
        this.topic = str2;
    }
}
