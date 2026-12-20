package defpackage;

/* loaded from: classes2.dex */
public final class vJDOE extends XKP1i implements HZG6iE9 {
    public W4jPN9 AAWjF6fH;
    public long[] ETXmI;
    public int K9OlLG;
    public int LyrUgTu;
    public final /* synthetic */ W4jPN9 O6GpiiET;
    public p0kxOuM QVd7WzeM;
    public long VqSO4Lt;
    public int qLct9R1Ik;
    public final /* synthetic */ p0kxOuM rGxYDgGQl;
    public /* synthetic */ Object rj2oTU;
    public int wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public vJDOE(p0kxOuM p0kxoum, W4jPN9 w4jPN9, Skjdi skjdi) {
        super(2, skjdi);
        this.rGxYDgGQl = p0kxoum;
        this.O6GpiiET = w4jPN9;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        vJDOE vjdoe = new vJDOE(this.rGxYDgGQl, this.O6GpiiET, skjdi);
        vjdoe.rj2oTU = obj;
        return vjdoe;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((vJDOE) create((ju7kUcQ) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:14:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:6:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006d -> B:5:0x0094). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ju7kUcQ ju7kucq;
        p0kxOuM p0kxoum;
        long[] jArr;
        int length;
        W4jPN9 w4jPN9;
        int i;
        long j;
        int i2 = this.qLct9R1Ik;
        if (i2 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            ju7kucq = (ju7kUcQ) this.rj2oTU;
            p0kxoum = this.rGxYDgGQl;
            jArr = p0kxoum.AAWjF6fH.f6rOkeW;
            length = jArr.length - 2;
            if (length >= 0) {
                w4jPN9 = this.O6GpiiET;
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i != length) {
                }
            }
            return RHta768t.f6rOkeW;
        }
        if (i2 != 1) {
            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i3 = this.K9OlLG;
        int i4 = this.wZgCypW;
        long j2 = this.VqSO4Lt;
        int i5 = this.LyrUgTu;
        int i6 = this.yzolvGg;
        long[] jArr2 = this.ETXmI;
        p0kxOuM p0kxoum2 = this.QVd7WzeM;
        W4jPN9 w4jPN92 = this.AAWjF6fH;
        ju7kUcQ ju7kucq2 = (ju7kUcQ) this.rj2oTU;
        UI_s6jImW7A.rGxYDgGQl(obj);
        j2 >>= 8;
        i3++;
        if (i3 < i4) {
            if (i4 == 8) {
                length = i6;
                jArr = jArr2;
                p0kxoum = p0kxoum2;
                ju7kucq = ju7kucq2;
                i = i5;
                w4jPN9 = w4jPN92;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        ju7kucq2 = ju7kucq;
                        i3 = 0;
                        p0kxoum2 = p0kxoum;
                        jArr2 = jArr;
                        i4 = 8 - ((~(i - length)) >>> 31);
                        w4jPN92 = w4jPN9;
                        i5 = i;
                        i6 = length;
                        j2 = j;
                        if (i3 < i4) {
                            if ((255 & j2) < 128) {
                                int i7 = (i5 << 3) + i3;
                                w4jPN92.AAWjF6fH = i7;
                                Object obj2 = p0kxoum2.AAWjF6fH.whjgU[i7];
                                this.rj2oTU = ju7kucq2;
                                this.AAWjF6fH = w4jPN92;
                                this.QVd7WzeM = p0kxoum2;
                                this.ETXmI = jArr2;
                                this.yzolvGg = i6;
                                this.LyrUgTu = i5;
                                this.VqSO4Lt = j2;
                                this.wZgCypW = i4;
                                this.K9OlLG = i3;
                                this.qLct9R1Ik = 1;
                                ju7kucq2.whjgU(this, obj2);
                                return cHVQD.ADIKda;
                            }
                            j2 >>= 8;
                            i3++;
                            if (i3 < i4) {
                            }
                        }
                    }
                    if (i != length) {
                    }
                }
            }
            return RHta768t.f6rOkeW;
        }
    }
}
