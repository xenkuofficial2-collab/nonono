package defpackage;

/* loaded from: classes2.dex */
public final class a81 extends y61 implements Runnable {
    public h2YQEP K9OlLG;

    @Override // defpackage.z61
    public final void HFMOOd6dn() {
        this.K9OlLG = null;
    }

    @Override // defpackage.z61
    public final String pCMOplmOO() {
        h2YQEP h2yqep = this.K9OlLG;
        if (h2yqep == null) {
            return null;
        }
        String obj = h2yqep.toString();
        return lwH0w.LyrUgTu("delegate=[", obj, "]", new StringBuilder(obj.length() + 11));
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2YQEP h2yqep = this.K9OlLG;
        if (h2yqep != null) {
            LyrUgTu(h2yqep);
        }
    }
}
