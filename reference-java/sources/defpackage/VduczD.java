package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public interface VduczD {
    default Object ADIKda(oOwmwT oowmwt) {
        LBGuNyY pCMOplmOO = pCMOplmOO(oowmwt);
        if (pCMOplmOO == null) {
            return null;
        }
        return pCMOplmOO.get();
    }

    llfS79duH HFMOOd6dn(oOwmwT oowmwt);

    LBGuNyY UgSSdblux(oOwmwT oowmwt);

    default Object f6rOkeW(Class cls) {
        return ADIKda(oOwmwT.f6rOkeW(cls));
    }

    default LBGuNyY l844Z(Class cls) {
        return pCMOplmOO(oOwmwT.f6rOkeW(cls));
    }

    LBGuNyY pCMOplmOO(oOwmwT oowmwt);

    default Set whjgU(oOwmwT oowmwt) {
        return (Set) UgSSdblux(oowmwt).get();
    }
}
