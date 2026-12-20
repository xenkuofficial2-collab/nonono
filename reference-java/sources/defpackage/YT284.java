package defpackage;

/* loaded from: classes.dex */
public final class YT284 extends WPeoRG implements cyF6uYmy, iYGErAw52 {
    public static final dpcw7UA nccOKIk2y = new dpcw7UA();
    public B0awcJt LjzdkTaiR;
    public UI_UCRH6ME kYyJL6z;
    public m2OfPOg7 u7AVZt5;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x001b, code lost:
    
        if (r4.u7AVZt5 == defpackage.m2OfPOg7.ADIKda) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x000d, code lost:
    
        if (r4.u7AVZt5 == defpackage.m2OfPOg7.AAWjF6fH) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean SVzd8(G8BXUPk g8BXUPk, int i) {
        if (i != 5 && i != 6) {
            if (i != 3 && i != 4) {
                if (i != 1 && i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("Lazy list does not support beyond bounds layout for the specified direction");
                    return false;
                }
            }
            return !tDwmhV29(i) ? g8BXUPk.f6rOkeW <= 0 : g8BXUPk.whjgU >= this.LjzdkTaiR.f6rOkeW() - 1;
        }
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        uOT3x3828 efpUr = udni3or.efpUr(j);
        return fcxfHPJn.Kw4VCW3(efpUr.ADIKda, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new KkLmx(efpUr, 4));
    }

    public final boolean tDwmhV29(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int ordinal = EffectDef_ts0.tGbU5au(this).lfEweIeJ.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal == 1) {
                return true;
            }
            Analytics_hLre3N.ADIKda();
            return false;
        }
        if (i != 4) {
            Analytics_xd5R7wH.UgSSdblux("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int ordinal2 = EffectDef_ts0.tGbU5au(this).lfEweIeJ.ordinal();
        if (ordinal2 == 0) {
            return true;
        }
        if (ordinal2 == 1) {
            return false;
        }
        Analytics_hLre3N.ADIKda();
        return false;
    }

    @Override // defpackage.cyF6uYmy
    public final GLRender_Nah0nt vm8bbaTX() {
        joGhloL joghlol = new joGhloL(b5wK2.f6rOkeW);
        joghlol.wZgCypW.setValue(this);
        return joghlol;
    }
}
