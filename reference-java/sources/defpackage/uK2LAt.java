package defpackage;

/* loaded from: classes2.dex */
public final class uK2LAt extends ZoQjxgQI {
    public final /* synthetic */ aUIWPV AAWjF6fH;
    public /* synthetic */ Object ADIKda;
    public int QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public uK2LAt(aUIWPV auiwpv, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.AAWjF6fH = auiwpv;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.ADIKda = obj;
        this.QVd7WzeM |= Integer.MIN_VALUE;
        Object j8bBm6Bc = aUIWPV.j8bBm6Bc(this.AAWjF6fH, this);
        return j8bBm6Bc == cHVQD.ADIKda ? j8bBm6Bc : new HE9oo0(j8bBm6Bc);
    }
}
