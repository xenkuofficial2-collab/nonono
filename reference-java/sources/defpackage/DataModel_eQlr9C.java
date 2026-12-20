package defpackage;

import java.Ads_io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class DataModel_eQlr9C implements Serializable {
    public final Pattern ADIKda;

    public DataModel_eQlr9C() {
        Pattern compile = Pattern.compile("(^|[^\\w.$])return(\\s|;|$)", 8);
        compile.getClass();
        this.ADIKda = compile;
    }

    public static ZkrBfa whjgU(DataModel_eQlr9C eqlr9c, String str) {
        eqlr9c.getClass();
        str.getClass();
        if (str.length() < 0) {
            MLInfer_w0AmcI.LyrUgTu(lwH0w.VqSO4Lt(0, "Start index out Ads_of bounds: ", ", input length: "), str.length());
            return null;
        }
        return new ZkrBfa(2, fEEEcCGd.VqSO4Lt, new NjTMcn(eqlr9c, 4, str));
    }

    public final String UgSSdblux(String str, String str2) {
        str.getClass();
        String replaceAll = this.ADIKda.matcher(str).replaceAll(str2);
        replaceAll.getClass();
        return replaceAll;
    }

    public final R9L5E ezDzCv6(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.ADIKda.matcher(charSequence);
        matcher.getClass();
        if (matcher.matches()) {
            return new R9L5E(matcher, charSequence);
        }
        return null;
    }

    public final boolean f6rOkeW(CharSequence charSequence) {
        charSequence.getClass();
        return this.ADIKda.matcher(charSequence).find();
    }

    public final String l844Z(String str, dLG4I dlg4i) {
        str.getClass();
        Matcher matcher = this.ADIKda.matcher(str);
        matcher.getClass();
        int i = 0;
        R9L5E r9l5e = !matcher.find(0) ? null : new R9L5E(matcher, str);
        if (r9l5e == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append((CharSequence) str, i, r9l5e.whjgU().ADIKda);
            sb.append((CharSequence) dlg4i.invoke(r9l5e));
            i = r9l5e.whjgU().AAWjF6fH + 1;
            r9l5e = r9l5e.ul9uLJUM();
            if (i >= length) {
                break;
            }
        } while (r9l5e != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        return sb.toString();
    }

    public final String toString() {
        String pattern = this.ADIKda.toString();
        pattern.getClass();
        return pattern;
    }

    public final boolean ul9uLJUM(CharSequence charSequence) {
        charSequence.getClass();
        return this.ADIKda.matcher(charSequence).matches();
    }

    public DataModel_eQlr9C(String str) {
        Pattern compile = Pattern.compile(str);
        compile.getClass();
        this.ADIKda = compile;
    }
}
