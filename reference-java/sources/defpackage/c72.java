package defpackage;

/* loaded from: classes2.dex */
public final class c72 extends y {
    public final h41 QVd7WzeM;

    public c72(String str, l51 l51Var) {
        super(str, null, false, 1);
        this.QVd7WzeM = h41.O6GpiiET(l51Var);
    }

    @Override // defpackage.y, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        h41 h41Var = this.QVd7WzeM;
        if (h41Var.isEmpty()) {
            return message;
        }
        int length = message.length();
        String valueOf = String.valueOf(h41Var);
        return lwH0w.LyrUgTu(message, "\nsniff failures: ", valueOf, new StringBuilder(length + 17 + valueOf.length()));
    }
}
