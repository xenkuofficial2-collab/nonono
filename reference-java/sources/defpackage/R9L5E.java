package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class R9L5E {
    public lfRFENUDn ezDzCv6;
    public final Matcher f6rOkeW;
    public final CharSequence whjgU;

    public R9L5E(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.f6rOkeW = matcher;
        this.whjgU = charSequence;
    }

    public final String ezDzCv6() {
        String group = this.f6rOkeW.group();
        group.getClass();
        return group;
    }

    public final List f6rOkeW() {
        if (this.ezDzCv6 == null) {
            this.ezDzCv6 = new lfRFENUDn(this);
        }
        lfRFENUDn lfrfenudn = this.ezDzCv6;
        lfrfenudn.getClass();
        return lfrfenudn;
    }

    public final R9L5E ul9uLJUM() {
        Matcher matcher = this.f6rOkeW;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.whjgU;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        if (matcher2.find(end)) {
            return new R9L5E(matcher2, charSequence);
        }
        return null;
    }

    public final yLL1s whjgU() {
        Matcher matcher = this.f6rOkeW;
        return EffectDef_p54LN8d.rinpGNjq6(matcher.start(), matcher.end());
    }
}
