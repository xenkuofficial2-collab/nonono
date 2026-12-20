package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class WHh9QUf extends ml5g8EE implements dLG4I {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ gJtZui6 QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public WHh9QUf(DataModel_EyVXRY eyVXRY, gJtZui6 gjtzui6, DataModel_xFIPftT xfipftt, Skjdi skjdi) {
        super(1, skjdi);
        this.yzolvGg = eyVXRY;
        this.QVd7WzeM = gjtzui6;
        this.LyrUgTu = xfipftt;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj = this.LyrUgTu;
        Object obj2 = this.yzolvGg;
        gJtZui6 gjtzui6 = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new WHh9QUf((DataModel_EyVXRY) obj2, gjtzui6, (DataModel_xFIPftT) obj, skjdi);
            default:
                return new WHh9QUf(gjtzui6, (URTwCe9Pt) obj2, (HZG6iE9) obj, skjdi);
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = (Skjdi) obj;
        switch (i) {
        }
        return ((WHh9QUf) create(skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DataModel_EyVXRY eyVXRY;
        DataModel_xFIPftT xfipftt;
        r2SHe6 r2she6;
        Object obj2;
        int i = this.ADIKda;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        gJtZui6 gjtzui6 = this.QVd7WzeM;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                DataModel_xFIPftT xfipftt2 = (DataModel_xFIPftT) obj3;
                DataModel_EyVXRY eyVXRY2 = (DataModel_EyVXRY) obj4;
                int i2 = this.AAWjF6fH;
                try {
                } catch (PNYoZZd unused) {
                    Object obj5 = eyVXRY2.ADIKda;
                    this.ETXmI = xfipftt2;
                    this.AAWjF6fH = 3;
                    obj = gjtzui6.AAWjF6fH(obj5, true, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                }
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.ETXmI = eyVXRY2;
                    this.AAWjF6fH = 1;
                    obj = gjtzui6.ADIKda(this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                    eyVXRY = eyVXRY2;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            xfipftt = (DataModel_xFIPftT) ((Serializable) this.ETXmI);
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            xfipftt.ADIKda = ((Number) obj).intValue();
                            return RHta768t.f6rOkeW;
                        }
                        if (i2 != 3) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xfipftt2 = (DataModel_xFIPftT) ((Serializable) this.ETXmI);
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        xfipftt2.ADIKda = ((Number) obj).intValue();
                        return RHta768t.f6rOkeW;
                    }
                    eyVXRY = (DataModel_EyVXRY) ((Serializable) this.ETXmI);
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                eyVXRY.ADIKda = obj;
                mRDEOdekU HFMOOd6dn = gjtzui6.HFMOOd6dn();
                this.ETXmI = xfipftt2;
                this.AAWjF6fH = 2;
                obj = HFMOOd6dn.whjgU(this);
                if (obj == chvqd) {
                    return chvqd;
                }
                xfipftt = xfipftt2;
                xfipftt.ADIKda = ((Number) obj).intValue();
                return RHta768t.f6rOkeW;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    obj = gJtZui6.UgSSdblux(gjtzui6, true, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.ETXmI;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return obj6;
                        }
                        r2she6 = (r2SHe6) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        obj2 = r2she6.whjgU;
                        if ((obj2 == null ? obj2.hashCode() : 0) == r2she6.ezDzCv6) {
                            Analytics_xd5R7wH.UgSSdblux("Data in DataStore was mutated but DataStore Net_is only compatible with Immutable types.");
                            return null;
                        }
                        if (!EffectDef_kpF3wsvz.efpUr(r2she6.whjgU, obj)) {
                            this.ETXmI = obj;
                            this.AAWjF6fH = 3;
                            if (gjtzui6.AAWjF6fH(obj, true, this) == chvqd) {
                                return chvqd;
                            }
                        }
                        return obj;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                r2she6 = (r2SHe6) obj;
                YxwFqnhGZ yxwFqnhGZ = new YxwFqnhGZ((HZG6iE9) obj3, r2she6, skjdi, 16);
                this.ETXmI = r2she6;
                this.AAWjF6fH = 2;
                obj = EffectDef_kpF3wsvz.K54fJgGL((URTwCe9Pt) obj4, yxwFqnhGZ, this);
                if (obj == chvqd) {
                    return chvqd;
                }
                obj2 = r2she6.whjgU;
                if ((obj2 == null ? obj2.hashCode() : 0) == r2she6.ezDzCv6) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public WHh9QUf(gJtZui6 gjtzui6, URTwCe9Pt uRTwCe9Pt, HZG6iE9 hZG6iE9, Skjdi skjdi) {
        super(1, skjdi);
        this.QVd7WzeM = gjtzui6;
        this.yzolvGg = uRTwCe9Pt;
        this.LyrUgTu = hZG6iE9;
    }
}
