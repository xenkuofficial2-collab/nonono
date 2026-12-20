package defpackage;

/* loaded from: classes.dex */
public final class gDodFob extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ gJtZui6 ETXmI;
    public Object LyrUgTu;
    public /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ gDodFob(gJtZui6 gjtzui6, int i, Skjdi skjdi, int i2) {
        super(2, skjdi);
        this.ADIKda = i2;
        this.ETXmI = gjtzui6;
        this.yzolvGg = i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        int i2 = this.yzolvGg;
        gJtZui6 gjtzui6 = this.ETXmI;
        switch (i) {
            case 0:
                gDodFob gdodfob = new gDodFob(gjtzui6, i2, skjdi, 0);
                gdodfob.QVd7WzeM = ((Boolean) obj).booleanValue();
                return gdodfob;
            default:
                gDodFob gdodfob2 = new gDodFob(gjtzui6, i2, skjdi, 1);
                gdodfob2.QVd7WzeM = ((Boolean) obj).booleanValue();
                return gdodfob2;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((gDodFob) create(bool, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0035, code lost:
    
        if (r10 == r4) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        D7zN8 d7zN8;
        boolean Ads_z;
        boolean z2;
        Object obj2;
        int i = this.ADIKda;
        int i2 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        gJtZui6 gjtzui6 = this.ETXmI;
        switch (i) {
            case 0:
                boolean z3 = this.AAWjF6fH;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        mRDEOdekU HFMOOd6dn = gjtzui6.HFMOOd6dn();
                        this.LyrUgTu = th;
                        this.QVd7WzeM = z3;
                        this.AAWjF6fH = 2;
                        Object whjgU = HFMOOd6dn.whjgU(this);
                        if (whjgU != chvqd) {
                            obj = whjgU;
                            th = th;
                            z3 = z3;
                        }
                    }
                }
                if (z3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    boolean Ads_z4 = this.QVd7WzeM;
                    this.QVd7WzeM = Ads_z4;
                    this.AAWjF6fH = 1;
                    obj = gJtZui6.UgSSdblux(gjtzui6, Ads_z4, this);
                    z3 = Ads_z4;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (z3 != 1) {
                        if (z3 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z5 = this.QVd7WzeM;
                        th = (Throwable) this.LyrUgTu;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        z3 = z5;
                        i2 = ((Number) obj).intValue();
                        th = th;
                        d7zN8 = new a0bKh(i2, th);
                        Ads_z = z3;
                        return new DataModel_yluye(d7zN8, Boolean.valueOf(Ads_z));
                    }
                    boolean z6 = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    z3 = z6;
                }
                d7zN8 = (D7zN8) obj;
                Ads_z = z3;
                return new DataModel_yluye(d7zN8, Boolean.valueOf(Ads_z));
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    z2 = this.QVd7WzeM;
                    this.QVd7WzeM = z2;
                    this.AAWjF6fH = 1;
                    obj = gjtzui6.ADIKda(this);
                    break;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.LyrUgTu;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        i2 = ((Number) obj).intValue();
                        obj = obj2;
                        return new r2SHe6(obj, obj == null ? obj.hashCode() : 0, i2);
                    }
                    z2 = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                if (z2) {
                    mRDEOdekU HFMOOd6dn2 = gjtzui6.HFMOOd6dn();
                    this.LyrUgTu = obj;
                    this.AAWjF6fH = 2;
                    Object whjgU2 = HFMOOd6dn2.whjgU(this);
                    if (whjgU2 != chvqd) {
                        Object obj3 = obj;
                        obj = whjgU2;
                        obj2 = obj3;
                        i2 = ((Number) obj).intValue();
                        obj = obj2;
                    }
                    return chvqd;
                }
                return new r2SHe6(obj, obj == null ? obj.hashCode() : 0, i2);
        }
    }
}
