package defpackage;

/* loaded from: classes2.dex */
public abstract class NmSQC {
    public static final int f6rOkeW;

    static {
        Object qTFpCLH;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            property.getClass();
            qTFpCLH = IfHYK.wDcZsq(10, property);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        Integer num = (Integer) qTFpCLH;
        f6rOkeW = num != null ? num.intValue() : 2097152;
    }
}
