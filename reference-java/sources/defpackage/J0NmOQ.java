package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public abstract class J0NmOQ extends JGLz4 {
    public int QVd7WzeM;

    public J0NmOQ(int i) {
        super(0L, false);
        this.QVd7WzeM = i;
    }

    public abstract Object HFMOOd6dn();

    public final void UgSSdblux(Throwable th) {
        Timeline_vOY1MgJ.efpUr(ezDzCv6().getContext(), new GHYEctFv("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Skjdi ezDzCv6();

    public Object l844Z(Object obj) {
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        r4 = (defpackage.lbPc7RGt0) r5.O6GpiiET(defpackage.Graphics_k91.VqSO4Lt);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        try {
            Skjdi ezDzCv6 = ezDzCv6();
            ezDzCv6.getClass();
            LpWftIoY lpWftIoY = (LpWftIoY) ezDzCv6;
            ZoQjxgQI zoQjxgQI = lpWftIoY.yzolvGg;
            Object obj = lpWftIoY.wZgCypW;
            URTwCe9Pt context = zoQjxgQI.getContext();
            Object tGbU5au = EffectDef_dw.tGbU5au(context, obj);
            lbPc7RGt0 lbpc7rgt0 = null;
            BF4hSPBF nxY6Wnl = tGbU5au != EffectDef_dw.yzolvGg ? EffectDef_kg2B870dM.nxY6Wnl(zoQjxgQI, context, tGbU5au) : null;
            try {
                URTwCe9Pt context2 = zoQjxgQI.getContext();
                Object HFMOOd6dn = HFMOOd6dn();
                Throwable ul9uLJUM = ul9uLJUM(HFMOOd6dn);
                if (ul9uLJUM == null) {
                    int i = this.QVd7WzeM;
                    boolean Ads_z = true;
                    if (i != 1 && i != 2) {
                        Ads_z = false;
                    }
                }
                if (lbpc7rgt0 != null && !lbpc7rgt0.whjgU()) {
                    CancellationException ADIKda = lbpc7rgt0.ADIKda();
                    whjgU(ADIKda);
                    zoQjxgQI.resumeWith(UI_s6jImW7A.QVd7WzeM(ADIKda));
                } else if (ul9uLJUM != null) {
                    zoQjxgQI.resumeWith(new DataModel_QTFpCLH(ul9uLJUM));
                } else {
                    zoQjxgQI.resumeWith(l844Z(HFMOOd6dn));
                }
                if (nxY6Wnl != null && !nxY6Wnl.OR3ZV9Ue()) {
                    return;
                }
                EffectDef_dw.nRQYckxJL(context, tGbU5au);
            } catch (Throwable th) {
                if (nxY6Wnl == null || nxY6Wnl.OR3ZV9Ue()) {
                    EffectDef_dw.nRQYckxJL(context, tGbU5au);
                }
                throw th;
            }
        } catch (Throwable th2) {
            UgSSdblux(th2);
        }
    }

    public Throwable ul9uLJUM(Object obj) {
        XVygzJb0X xVygzJb0X = obj instanceof XVygzJb0X ? (XVygzJb0X) obj : null;
        if (xVygzJb0X != null) {
            return xVygzJb0X.f6rOkeW;
        }
        return null;
    }

    public void whjgU(CancellationException cancellationException) {
    }
}
