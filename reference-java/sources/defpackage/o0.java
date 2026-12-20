package defpackage;

import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class o0 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final ka1 whjgU;

    public /* synthetic */ o0(int i, ka1 ka1Var) {
        this.f6rOkeW = i;
        this.whjgU = ka1Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        ka1 ka1Var = this.whjgU;
        switch (i) {
            case 0:
                String str = ka1Var.AAWjF6fH;
                switch (str.hashCode()) {
                    case -1999289321:
                        if (str.equals("NATIVE")) {
                            return ka.AD_LOADER;
                        }
                        break;
                    case -1372958932:
                        if (str.equals("INTERSTITIAL")) {
                            return ka.INTERSTITIAL;
                        }
                        break;
                    case 543046670:
                        if (str.equals("REWARDED")) {
                            return ka.REWARD_BASED_VIDEO_AD;
                        }
                        break;
                    case 1951953708:
                        if (str.equals("BANNER")) {
                            return ka.BANNER;
                        }
                        break;
                }
                return ka.AD_INITIATER_UNSPECIFIED;
            case 1:
                String lowerCase = ka1Var.AAWjF6fH.toLowerCase(Locale.ROOT);
                Graphics_ucfY3hUbt.lfEweIeJ(lowerCase);
                return lowerCase;
            default:
                HashSet hashSet = new HashSet();
                hashSet.add(ka1Var.AAWjF6fH.toLowerCase(Locale.ROOT));
                return hashSet;
        }
    }
}
