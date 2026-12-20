package defpackage;

/* loaded from: classes2.dex */
public final class GWv0u extends Exception {
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ GWv0u(String str, Throwable th) {
        super(str, th);
        this.ADIKda = 7;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        switch (this.ADIKda) {
            case 7:
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ GWv0u(String str, int i) {
        super(str);
        this.ADIKda = i;
    }
}
