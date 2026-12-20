package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class Jdh5L extends SQLiteOpenHelper {
    public static final /* synthetic */ int K9OlLG = 0;
    public final WorkMgr_ODfsaj AAWjF6fH;
    public final Context ADIKda;
    public final boolean ETXmI;
    public final TXp5w8z LyrUgTu;
    public final WorkMgr_w0 QVd7WzeM;
    public boolean wZgCypW;
    public boolean yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Jdh5L(Context context, String str, final WorkMgr_ODfsaj oDfsaj, final WorkMgr_w0 w0Var, boolean Ads_z) {
        super(context, str, null, w0Var.AAWjF6fH, new DatabaseErrorHandler() { // from class: b2fS0tizX
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                WorkMgr_w0.this.getClass();
                int i = Jdh5L.K9OlLG;
                sQLiteDatabase.getClass();
                WorkMgr_ODfsaj oDfsaj2 = oDfsaj;
                bY81JwVKU by81jwvku = (bY81JwVKU) oDfsaj2.AAWjF6fH;
                if (by81jwvku == null || !by81jwvku.ADIKda.equals(sQLiteDatabase)) {
                    by81jwvku = new bY81JwVKU(sQLiteDatabase);
                    oDfsaj2.AAWjF6fH = by81jwvku;
                }
                SQLiteDatabase sQLiteDatabase2 = by81jwvku.ADIKda;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        WorkMgr_w0.AAWjF6fH(path);
                        return;
                    }
                    return;
                }
                List list = null;
                try {
                    try {
                        list = by81jwvku.AAWjF6fH;
                    } catch (SQLiteException unused) {
                    }
                    try {
                        by81jwvku.close();
                    } catch (IOException unused2) {
                    }
                    if (list != null) {
                        return;
                    }
                } finally {
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            obj.getClass();
                            WorkMgr_w0.AAWjF6fH((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            WorkMgr_w0.AAWjF6fH(path2);
                        }
                    }
                }
            }
        });
        String str2;
        w0Var.getClass();
        this.ADIKda = context;
        this.AAWjF6fH = oDfsaj;
        this.QVd7WzeM = w0Var;
        this.ETXmI = Ads_z;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            str2.getClass();
        } else {
            str2 = str;
        }
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        this.LyrUgTu = new TXp5w8z(str2, cacheDir, false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        TXp5w8z tXp5w8z = this.LyrUgTu;
        try {
            tXp5w8z.f6rOkeW(tXp5w8z.f6rOkeW);
            super.close();
            this.AAWjF6fH.AAWjF6fH = null;
            this.wZgCypW = false;
        } finally {
            tXp5w8z.whjgU();
        }
    }

    public final SQLiteDatabase ezDzCv6(boolean Ads_z) {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        Context context = this.ADIKda;
        if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            if (Ads_z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (Ads_z) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                super.close();
                if (th instanceof du5dmp) {
                    du5dmp du5dmpVar = th;
                    int YjE2wtb2 = v9PYFr2V.YjE2wtb2(du5dmpVar.ADIKda);
                    Throwable th2 = du5dmpVar.AAWjF6fH;
                    if (YjE2wtb2 == 0 || YjE2wtb2 == 1 || YjE2wtb2 == 2 || YjE2wtb2 == 3) {
                        throw th2;
                    }
                    if (!(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else {
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                    if (databaseName == null || !this.ETXmI) {
                        throw th;
                    }
                }
                context.deleteDatabase(databaseName);
                try {
                    if (Ads_z) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (du5dmp e) {
                    throw e.AAWjF6fH;
                }
            }
        }
    }

    public final bY81JwVKU f6rOkeW(boolean Ads_z) {
        TXp5w8z tXp5w8z = this.LyrUgTu;
        try {
            tXp5w8z.f6rOkeW((this.wZgCypW || getDatabaseName() == null) ? false : true);
            this.yzolvGg = false;
            SQLiteDatabase ezDzCv6 = ezDzCv6(Ads_z);
            if (!this.yzolvGg) {
                bY81JwVKU whjgU = whjgU(ezDzCv6);
                tXp5w8z.whjgU();
                return whjgU;
            }
            close();
            bY81JwVKU f6rOkeW = f6rOkeW(Ads_z);
            tXp5w8z.whjgU();
            return f6rOkeW;
        } catch (Throwable th) {
            tXp5w8z.whjgU();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            WorkMgr_w0 w0Var = this.QVd7WzeM;
            whjgU(sQLiteDatabase);
            w0Var.getClass();
        } catch (Throwable th) {
            throw new du5dmp(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.QVd7WzeM.efpUr(whjgU(sQLiteDatabase));
        } catch (Throwable th) {
            throw new du5dmp(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.yzolvGg = true;
        try {
            this.QVd7WzeM.YjE2wtb2(whjgU(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new du5dmp(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.yzolvGg) {
            try {
                this.QVd7WzeM.wG8XtF(whjgU(sQLiteDatabase));
            } catch (Throwable th) {
                throw new du5dmp(5, th);
            }
        }
        this.wZgCypW = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.yzolvGg = true;
        try {
            this.QVd7WzeM.YjE2wtb2(whjgU(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new du5dmp(3, th);
        }
    }

    public final bY81JwVKU whjgU(SQLiteDatabase sQLiteDatabase) {
        WorkMgr_ODfsaj oDfsaj = this.AAWjF6fH;
        oDfsaj.getClass();
        bY81JwVKU by81jwvku = (bY81JwVKU) oDfsaj.AAWjF6fH;
        if (by81jwvku != null && by81jwvku.ADIKda.equals(sQLiteDatabase)) {
            return by81jwvku;
        }
        bY81JwVKU by81jwvku2 = new bY81JwVKU(sQLiteDatabase);
        oDfsaj.AAWjF6fH = by81jwvku2;
        return by81jwvku2;
    }
}
