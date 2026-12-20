package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class PEXL9m implements Runnable {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PEXL9m(String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object qTFpCLH;
        Object qTFpCLH2;
        int i = this.ADIKda;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                yMqw7iJI ymqw7iji = yMqw7iJI.ADIKda;
                yMqw7iJI.ezDzCv6(str);
                break;
            case 1:
                MediaCodec_mr6Lo5i.f6rOkeW.f6rOkeW(0, str);
                break;
            case 2:
                try {
                    qTFpCLH = Graphics_gYBOG.f6rOkeW.f6rOkeW(str);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                    FrFCZD.qKXwb9(str, '/', str);
                }
                Graphics_TPxUs2i tPxUs2i = (Graphics_TPxUs2i) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                if (tPxUs2i != null) {
                    try {
                        Graphics_gYBOG.l844Z(str, tPxUs2i);
                    } catch (Throwable unused) {
                    }
                }
                Graphics_gYBOG.ezDzCv6(str, tPxUs2i);
                break;
            default:
                Graphics_gYBOG gybog = Graphics_gYBOG.f6rOkeW;
                try {
                    qTFpCLH2 = Graphics_gYBOG.ul9uLJUM(str);
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                Graphics_TPxUs2i tPxUs2i2 = (Graphics_TPxUs2i) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
                if (tPxUs2i2 == null) {
                    Graphics_gYBOG.HFMOOd6dn.execute(new PEXL9m(str, 2));
                    break;
                } else {
                    Graphics_gYBOG.ezDzCv6(str, tPxUs2i2);
                    break;
                }
        }
    }
}
