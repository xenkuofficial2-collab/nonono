package defpackage;

/* loaded from: classes2.dex */
public final class cJPcii97 extends cTdogJy implements w53NJuo74 {
    public final void LjzdkTaiR(int i) {
        synchronized (this) {
            Object[] objArr = this.K9OlLG;
            objArr.getClass();
            VqSO4Lt(Integer.valueOf(((Number) objArr[((int) ((this.VqSO4Lt + ((int) ((wZgCypW() + this.rj2oTU) - this.VqSO4Lt))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }

    @Override // defpackage.w53NJuo74
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.K9OlLG;
            objArr.getClass();
            valueOf = Integer.valueOf(((Number) objArr[((int) ((this.VqSO4Lt + ((int) ((wZgCypW() + this.rj2oTU) - this.VqSO4Lt))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return valueOf;
    }
}
