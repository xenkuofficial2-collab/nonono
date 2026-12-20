package defpackage;

/* loaded from: classes2.dex */
public final class llfS79duH implements LBGuNyY {
    public static final MLInfer_w0AmcI ezDzCv6 = new MLInfer_w0AmcI(3);
    public static final Analytics_Jk8VOc9D ul9uLJUM = new Analytics_Jk8VOc9D(5);
    public ZNNyVyLl f6rOkeW;
    public volatile LBGuNyY whjgU;

    public llfS79duH(MLInfer_w0AmcI w0amci, LBGuNyY lBGuNyY) {
        this.f6rOkeW = w0amci;
        this.whjgU = lBGuNyY;
    }

    public final void f6rOkeW(ZNNyVyLl zNNyVyLl) {
        LBGuNyY lBGuNyY;
        LBGuNyY lBGuNyY2;
        LBGuNyY lBGuNyY3 = this.whjgU;
        Analytics_Jk8VOc9D jk8VOc9D = ul9uLJUM;
        if (lBGuNyY3 != jk8VOc9D) {
            zNNyVyLl.ul9uLJUM(lBGuNyY3);
            return;
        }
        synchronized (this) {
            lBGuNyY = this.whjgU;
            if (lBGuNyY != jk8VOc9D) {
                lBGuNyY2 = lBGuNyY;
            } else {
                this.f6rOkeW = new MLInfer_ZNhSUO(this.f6rOkeW, 7, zNNyVyLl);
                lBGuNyY2 = null;
            }
        }
        if (lBGuNyY2 != null) {
            zNNyVyLl.ul9uLJUM(lBGuNyY);
        }
    }

    @Override // defpackage.LBGuNyY
    public final Object get() {
        return this.whjgU.get();
    }
}
