package defpackage;

import android.database.sqlite.SQLiteProgram;

/* loaded from: classes.dex */
public class LJxzjKv0L implements bhAGZAh5t {
    public final SQLiteProgram ADIKda;

    public LJxzjKv0L(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.ADIKda = sQLiteProgram;
    }

    @Override // defpackage.bhAGZAh5t
    public final void VqSO4Lt(double d, int i) {
        this.ADIKda.bindDouble(i, d);
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ADIKda.close();
    }

    @Override // defpackage.bhAGZAh5t
    public final void l844Z(int i, String str) {
        str.getClass();
        this.ADIKda.bindString(i, str);
    }

    @Override // defpackage.bhAGZAh5t
    public final void pCMOplmOO(int i, long j) {
        this.ADIKda.bindLong(i, j);
    }

    @Override // defpackage.bhAGZAh5t
    public final void rj2oTU(int i) {
        this.ADIKda.bindNull(i);
    }

    @Override // defpackage.bhAGZAh5t
    public final void wZgCypW(int i, byte[] bArr) {
        this.ADIKda.bindBlob(i, bArr);
    }
}
