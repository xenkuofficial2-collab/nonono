package defpackage;

/* loaded from: classes.dex */
public final class F1pewaX extends XKP1i implements HZG6iE9 {
    public long[] AAWjF6fH;
    public int ETXmI;
    public /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ w4hUodR9v wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public F1pewaX(w4hUodR9v w4huodr9v, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = w4huodr9v;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        F1pewaX f1pewaX = new F1pewaX(this.wZgCypW, skjdi);
        f1pewaX.LyrUgTu = obj;
        return f1pewaX;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((F1pewaX) create((ju7kUcQ) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00bc -> B:7:0x00be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:20:0x0093). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ju7kUcQ ju7kucq;
        long[] jArr;
        int length;
        int i;
        ju7kUcQ ju7kucq2;
        int i2;
        ju7kUcQ ju7kucq3;
        int i3;
        w4hUodR9v w4huodr9v = this.wZgCypW;
        long j = w4huodr9v.ADIKda;
        long j2 = w4huodr9v.QVd7WzeM;
        long j3 = w4huodr9v.AAWjF6fH;
        int i4 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i4 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            ju7kucq = (ju7kUcQ) this.LyrUgTu;
            jArr = w4huodr9v.ETXmI;
            if (jArr != null) {
                length = jArr.length;
                i = 0;
            }
            if (j3 != 0) {
                ju7kucq2 = ju7kucq;
                i2 = 0;
                if (i2 >= 64) {
                }
            }
            if (j != 0) {
            }
            return RHta768t.f6rOkeW;
        }
        if (i4 == 1) {
            length = this.ETXmI;
            int i5 = this.QVd7WzeM;
            jArr = this.AAWjF6fH;
            ju7kucq = (ju7kUcQ) this.LyrUgTu;
            UI_s6jImW7A.rGxYDgGQl(obj);
            i = i5 + 1;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i6 = this.QVd7WzeM;
                ju7kucq3 = (ju7kUcQ) this.LyrUgTu;
                UI_s6jImW7A.rGxYDgGQl(obj);
                i3 = i6 + 1;
                if (i3 < 64) {
                    if (((1 << i3) & j) != 0) {
                        Long l = new Long(j2 + i3 + 64);
                        this.LyrUgTu = ju7kucq3;
                        this.AAWjF6fH = null;
                        this.QVd7WzeM = i3;
                        this.yzolvGg = 3;
                        ju7kucq3.whjgU(this, l);
                        return chvqd;
                    }
                    i6 = i3;
                    i3 = i6 + 1;
                    if (i3 < 64) {
                    }
                }
                return RHta768t.f6rOkeW;
            }
            i2 = this.QVd7WzeM;
            ju7kucq2 = (ju7kUcQ) this.LyrUgTu;
            UI_s6jImW7A.rGxYDgGQl(obj);
            i2++;
            if (i2 >= 64) {
                ju7kucq = ju7kucq2;
                if (j != 0) {
                    ju7kucq3 = ju7kucq;
                    i3 = 0;
                    if (i3 < 64) {
                    }
                }
                return RHta768t.f6rOkeW;
            }
            if ((j3 & (1 << i2)) != 0) {
                Long l2 = new Long(j2 + i2);
                this.LyrUgTu = ju7kucq2;
                this.AAWjF6fH = null;
                this.QVd7WzeM = i2;
                this.yzolvGg = 2;
                ju7kucq2.whjgU(this, l2);
                return chvqd;
            }
            i2++;
            if (i2 >= 64) {
            }
        }
        if (i < length) {
            Long l3 = new Long(jArr[i]);
            this.LyrUgTu = ju7kucq;
            this.AAWjF6fH = jArr;
            this.QVd7WzeM = i;
            this.ETXmI = length;
            this.yzolvGg = 1;
            ju7kucq.whjgU(this, l3);
            return chvqd;
        }
        if (j3 != 0) {
        }
        if (j != 0) {
        }
        return RHta768t.f6rOkeW;
    }
}
