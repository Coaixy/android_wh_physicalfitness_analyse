package com.obs.services.model;

import com.obs.services.internal.utils.ObjectUtils;
import com.obs.services.internal.utils.ServiceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LifecycleConfiguration extends HeaderResponse {
    private List<Rule> rules;

    public class Expiration extends TimeEvent {
        public Expiration() {
            super();
        }

        public Date getDate() {
            return ServiceUtils.cloneDateIgnoreNull(this.date);
        }

        public Integer getDays() {
            return this.days;
        }

        public void setDate(Date date) {
            this.date = ServiceUtils.cloneDateIgnoreNull(date);
            this.days = null;
        }

        public void setDays(Integer num) {
            this.days = num;
            this.date = null;
        }

        public String toString() {
            return "Expiration [days=" + this.days + ", date=" + this.date + "]";
        }

        public Expiration(Date date) {
            super(date);
        }

        public Expiration(Integer num) {
            super(num);
        }
    }

    public class NoncurrentVersionExpiration extends TimeEvent {
        public NoncurrentVersionExpiration() {
            super();
        }

        public Integer getDays() {
            return this.days;
        }

        public void setDays(Integer num) {
            this.days = num;
        }

        public String toString() {
            return "NoncurrentVersionExpiration [days=" + this.days + "]";
        }

        public NoncurrentVersionExpiration(Integer num) {
            super();
            setDays(num);
        }
    }

    public class NoncurrentVersionTransition extends TimeEvent {
        public NoncurrentVersionTransition() {
            super();
        }

        public Integer getDays() {
            return this.days;
        }

        public StorageClassEnum getObjectStorageClass() {
            return this.storageClass;
        }

        @Deprecated
        public String getStorageClass() {
            StorageClassEnum storageClassEnum = this.storageClass;
            if (storageClassEnum != null) {
                return storageClassEnum.getCode();
            }
            return null;
        }

        public void setDays(Integer num) {
            this.days = num;
        }

        public void setObjectStorageClass(StorageClassEnum storageClassEnum) {
            this.storageClass = storageClassEnum;
        }

        @Deprecated
        public void setStorageClass(String str) {
            this.storageClass = StorageClassEnum.getValueFromCode(str);
        }

        public String toString() {
            return "NoncurrentVersionTransition [days=" + this.days + ", storageClass=" + this.storageClass + "]";
        }

        @Deprecated
        public NoncurrentVersionTransition(Integer num, String str) {
            super();
            setDays(num);
            this.storageClass = StorageClassEnum.getValueFromCode(str);
        }

        public NoncurrentVersionTransition(Integer num, StorageClassEnum storageClassEnum) {
            super();
            setDays(num);
            this.storageClass = storageClassEnum;
        }
    }

    public class Rule {
        protected Boolean enabled;
        protected Expiration expiration;
        protected String id;
        protected NoncurrentVersionExpiration noncurrentVersionExpiration;
        protected List<NoncurrentVersionTransition> noncurrentVersionTransitions;
        protected String prefix;
        protected List<Transition> transitions;

        public Rule() {
        }

        private LifecycleConfiguration getOuterType() {
            return LifecycleConfiguration.this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Rule rule = (Rule) obj;
            return getOuterType().equals(rule.getOuterType()) && ObjectUtils.isEquals(this.enabled, rule.enabled) && ObjectUtils.isEquals(this.expiration, rule.expiration) && ObjectUtils.isEquals(this.id, rule.id) && ObjectUtils.isEquals(this.noncurrentVersionExpiration, rule.noncurrentVersionExpiration) && ObjectUtils.isEquals(this.noncurrentVersionTransitions, rule.noncurrentVersionTransitions) && ObjectUtils.isEquals(this.prefix, rule.prefix) && ObjectUtils.isEquals(this.transitions, rule.transitions);
        }

        public Boolean getEnabled() {
            return this.enabled;
        }

        public Expiration getExpiration() {
            return this.expiration;
        }

        public String getId() {
            return this.id;
        }

        public NoncurrentVersionExpiration getNoncurrentVersionExpiration() {
            return this.noncurrentVersionExpiration;
        }

        public List<NoncurrentVersionTransition> getNoncurrentVersionTransitions() {
            if (this.noncurrentVersionTransitions == null) {
                this.noncurrentVersionTransitions = new ArrayList();
            }
            return this.noncurrentVersionTransitions;
        }

        public String getPrefix() {
            return this.prefix;
        }

        public List<Transition> getTransitions() {
            if (this.transitions == null) {
                this.transitions = new ArrayList();
            }
            return this.transitions;
        }

        public int hashCode() {
            int hashCode = (getOuterType().hashCode() + 31) * 31;
            Boolean bool = this.enabled;
            int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Expiration expiration = this.expiration;
            int hashCode3 = (hashCode2 + (expiration == null ? 0 : expiration.hashCode())) * 31;
            String str = this.id;
            int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            NoncurrentVersionExpiration noncurrentVersionExpiration = this.noncurrentVersionExpiration;
            int hashCode5 = (hashCode4 + (noncurrentVersionExpiration == null ? 0 : noncurrentVersionExpiration.hashCode())) * 31;
            List<NoncurrentVersionTransition> list = this.noncurrentVersionTransitions;
            int hashCode6 = (hashCode5 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.prefix;
            int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<Transition> list2 = this.transitions;
            return hashCode7 + (list2 != null ? list2.hashCode() : 0);
        }

        public Expiration newExpiration() {
            Expiration expiration = LifecycleConfiguration.this.new Expiration();
            this.expiration = expiration;
            return expiration;
        }

        public NoncurrentVersionExpiration newNoncurrentVersionExpiration() {
            NoncurrentVersionExpiration noncurrentVersionExpiration = LifecycleConfiguration.this.new NoncurrentVersionExpiration();
            this.noncurrentVersionExpiration = noncurrentVersionExpiration;
            return noncurrentVersionExpiration;
        }

        public NoncurrentVersionTransition newNoncurrentVersionTransition() {
            if (this.noncurrentVersionTransitions == null) {
                this.noncurrentVersionTransitions = new ArrayList();
            }
            NoncurrentVersionTransition noncurrentVersionTransition = LifecycleConfiguration.this.new NoncurrentVersionTransition();
            this.noncurrentVersionTransitions.add(noncurrentVersionTransition);
            return noncurrentVersionTransition;
        }

        public Transition newTransition() {
            if (this.transitions == null) {
                this.transitions = new ArrayList();
            }
            Transition transition = LifecycleConfiguration.this.new Transition();
            this.transitions.add(transition);
            return transition;
        }

        public void setEnabled(Boolean bool) {
            this.enabled = bool;
        }

        public void setExpiration(Expiration expiration) {
            this.expiration = expiration;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setNoncurrentVersionExpiration(NoncurrentVersionExpiration noncurrentVersionExpiration) {
            this.noncurrentVersionExpiration = noncurrentVersionExpiration;
        }

        public void setNoncurrentVersionTransitions(List<NoncurrentVersionTransition> list) {
            this.noncurrentVersionTransitions = list;
        }

        public void setPrefix(String str) {
            this.prefix = str;
        }

        public void setTransitions(List<Transition> list) {
            this.transitions = list;
        }

        public String toString() {
            return "Rule [id=" + this.id + ", prefix=" + this.prefix + ", enabled=" + this.enabled + ", expiration=" + this.expiration + ", noncurrentVersionExpiration=" + this.noncurrentVersionExpiration + ", transitions=" + this.transitions + ", noncurrentVersionTransitions=" + this.noncurrentVersionTransitions + "]";
        }

        public Rule(String str, String str2, Boolean bool) {
            this.id = str;
            this.prefix = str2;
            this.enabled = bool;
        }
    }

    public abstract class TimeEvent {
        protected Date date;
        protected Integer days;
        protected StorageClassEnum storageClass;

        public TimeEvent() {
        }

        private LifecycleConfiguration getOuterType() {
            return LifecycleConfiguration.this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TimeEvent timeEvent = (TimeEvent) obj;
            if (!getOuterType().equals(timeEvent.getOuterType())) {
                return false;
            }
            Date date = this.date;
            if (date == null) {
                if (timeEvent.date != null) {
                    return false;
                }
            } else if (!date.equals(timeEvent.date)) {
                return false;
            }
            Integer num = this.days;
            if (num == null) {
                if (timeEvent.days != null) {
                    return false;
                }
            } else if (!num.equals(timeEvent.days)) {
                return false;
            }
            return this.storageClass == timeEvent.storageClass;
        }

        public int hashCode() {
            int hashCode = (getOuterType().hashCode() + 31) * 31;
            Date date = this.date;
            int hashCode2 = (hashCode + (date == null ? 0 : date.hashCode())) * 31;
            Integer num = this.days;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            StorageClassEnum storageClassEnum = this.storageClass;
            return hashCode3 + (storageClassEnum != null ? storageClassEnum.hashCode() : 0);
        }

        public TimeEvent(Integer num) {
            this.days = num;
        }

        public TimeEvent(Date date) {
            this.date = date;
        }
    }

    public LifecycleConfiguration(List<Rule> list) {
        this.rules = list;
    }

    public static void setDate(TimeEvent timeEvent, Date date) {
        if (timeEvent != null) {
            timeEvent.date = date;
        }
    }

    public static void setDays(TimeEvent timeEvent, Integer num) {
        if (timeEvent != null) {
            timeEvent.days = num;
        }
    }

    public static void setStorageClass(TimeEvent timeEvent, StorageClassEnum storageClassEnum) {
        if (timeEvent != null) {
            timeEvent.storageClass = storageClassEnum;
        }
    }

    public void addRule(Rule rule) {
        if (getRules().contains(rule)) {
            return;
        }
        getRules().add(rule);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        List<Rule> list = this.rules;
        List<Rule> list2 = ((LifecycleConfiguration) obj).rules;
        return list == null ? list2 == null : list.equals(list2);
    }

    public List<Rule> getRules() {
        if (this.rules == null) {
            this.rules = new ArrayList();
        }
        return this.rules;
    }

    public int hashCode() {
        List<Rule> list = this.rules;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public Rule newRule(String str, String str2, Boolean bool) {
        Rule rule = new Rule(str, str2, bool);
        getRules().add(rule);
        return rule;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "LifecycleConfiguration [rules=" + this.rules + "]";
    }

    public class Transition extends TimeEvent {
        public Transition() {
            super();
        }

        public Date getDate() {
            return ServiceUtils.cloneDateIgnoreNull(this.date);
        }

        public Integer getDays() {
            return this.days;
        }

        public StorageClassEnum getObjectStorageClass() {
            return this.storageClass;
        }

        @Deprecated
        public String getStorageClass() {
            StorageClassEnum storageClassEnum = this.storageClass;
            if (storageClassEnum != null) {
                return storageClassEnum.getCode();
            }
            return null;
        }

        public void setDate(Date date) {
            this.date = ServiceUtils.cloneDateIgnoreNull(date);
            this.days = null;
        }

        public void setDays(Integer num) {
            this.days = num;
            this.date = null;
        }

        public void setObjectStorageClass(StorageClassEnum storageClassEnum) {
            this.storageClass = storageClassEnum;
        }

        @Deprecated
        public void setStorageClass(String str) {
            this.storageClass = StorageClassEnum.getValueFromCode(str);
        }

        public String toString() {
            return "Transition [days=" + this.days + ", date=" + this.date + ", storageClass=" + this.storageClass + "]";
        }

        @Deprecated
        public Transition(Date date, String str) {
            super(date);
            this.storageClass = StorageClassEnum.getValueFromCode(str);
        }

        public Transition(Date date, StorageClassEnum storageClassEnum) {
            super(date);
            this.storageClass = storageClassEnum;
        }

        @Deprecated
        public Transition(Integer num, String str) {
            super(num);
            this.storageClass = StorageClassEnum.getValueFromCode(str);
        }

        public Transition(Integer num, StorageClassEnum storageClassEnum) {
            super(num);
            this.storageClass = storageClassEnum;
        }
    }

    public LifecycleConfiguration() {
    }
}
