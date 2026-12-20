package defpackage;

import java.Ads_io.File;
import java.Ads_io.FilenameFilter;
import java.Ads_io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final /* synthetic */ class PZSzH75 implements FilenameFilter {
    public final /* synthetic */ int f6rOkeW = 0;
    public final Serializable whjgU;

    public PZSzH75(Pattern pattern) {
        pattern.getClass();
        this.whjgU = pattern;
    }

    @Override // java.Ads_io.FilenameFilter
    public final boolean accept(File file, String str) {
        int i = this.f6rOkeW;
        Serializable serializable = this.whjgU;
        switch (i) {
            case 0:
                fa1 fa1Var = ROaJSeDg.pCMOplmOO;
                return str.startsWith(String.valueOf((String) serializable).concat("-")) && str.endsWith(".apk");
            default:
                return ((Pattern) serializable).matcher(str).matches();
        }
    }
}
