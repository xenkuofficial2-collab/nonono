package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.Ads_io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes.dex */
public final class tfBHJ extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ tfBHJ(Context context, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = context;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new tfBHJ(this.AAWjF6fH, skjdi, 0);
            case 1:
                return new tfBHJ(this.AAWjF6fH, skjdi, 1);
            case 2:
                return new tfBHJ(this.AAWjF6fH, skjdi, 2);
            case 3:
                return new tfBHJ(this.AAWjF6fH, skjdi, 3);
            case 4:
                return new tfBHJ(this.AAWjF6fH, skjdi, 4);
            default:
                return new tfBHJ(this.AAWjF6fH, skjdi, 5);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((tfBHJ) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        Object qTFpCLH2;
        long length;
        int i = this.ADIKda;
        long j = 0;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
                context.getClass();
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("keyflow_ads", 0);
                long j2 = sharedPreferences.getLong("ticket_day", -1L);
                int i2 = sharedPreferences.getInt("ticket_count", 0);
                if (j2 != LocalDate.now().toEpochDay() || i2 < 0) {
                    i2 = 0;
                }
                int i3 = 5 - i2;
                return new Integer(i3 >= 0 ? i3 : 0);
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                context.getClass();
                Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                keVpa yzolvGg = Timeline_xc1.yzolvGg();
                yzolvGg.add("_id");
                yzolvGg.add("_display_name");
                yzolvGg.add("mime_type");
                yzolvGg.add("duration");
                yzolvGg.add("artist");
                if (Build.VERSION.SDK_INT >= 29) {
                    yzolvGg.add("bucket_display_name");
                }
                String[] strArr = (String[]) Timeline_xc1.AAWjF6fH(yzolvGg).toArray(new String[0]);
                uri.getClass();
                ArrayList arrayList = new ArrayList();
                try {
                    Cursor query = context.getContentResolver().query(uri, strArr, null, null, "date_added DESC");
                    if (query != null) {
                        try {
                            int columnIndexOrThrow = query.getColumnIndexOrThrow(strArr[0]);
                            int columnIndexOrThrow2 = query.getColumnIndexOrThrow(strArr[1]);
                            int columnIndexOrThrow3 = query.getColumnIndexOrThrow(strArr[2]);
                            while (query.moveToNext()) {
                                long j3 = query.getLong(columnIndexOrThrow);
                                int columnIndex = query.getColumnIndex("duration");
                                int columnIndex2 = query.getColumnIndex("artist");
                                Uri withAppendedId = ContentUris.withAppendedId(uri, j3);
                                withAppendedId.getClass();
                                String string = (columnIndexOrThrow2 < 0 || query.isNull(columnIndexOrThrow2)) ? null : query.getString(columnIndexOrThrow2);
                                if (string == null) {
                                    string = "Audio";
                                }
                                String str = string;
                                String string2 = (columnIndexOrThrow3 < 0 || query.isNull(columnIndexOrThrow3)) ? null : query.getString(columnIndexOrThrow3);
                                long j4 = columnIndex >= 0 ? query.getLong(columnIndex) : 0L;
                                String string3 = columnIndex2 >= 0 ? (columnIndex2 < 0 || query.isNull(columnIndex2)) ? null : query.getString(columnIndex2) : null;
                                int columnIndex3 = query.getColumnIndex("bucket_display_name");
                                String string4 = (columnIndex3 < 0 || query.isNull(columnIndex3)) ? null : query.getString(columnIndex3);
                                arrayList.add(new dxk4a(withAppendedId, str, string2, j4, string3, (string4 == null || FrFCZD.M2b6zB(string4)) ? null : string4));
                            }
                            query.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                EffectDef_ts0.DeqBrqJkz(query, th);
                                throw th2;
                            }
                        }
                    }
                } catch (SecurityException | Exception unused) {
                }
                return arrayList;
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                eLrpWci2 elrpwci2 = new eLrpWci2(16);
                context.getClass();
                try {
                    File file = new File(context.getFilesDir(), "presets");
                    file.mkdirs();
                    qTFpCLH = EffectDef_AzTh91e.w1oFEcp8(new File(file, "library.json"), elrpwci2);
                } catch (Throwable th3) {
                    qTFpCLH = new DataModel_QTFpCLH(th3);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH;
            case 3:
                UI_s6jImW7A.rGxYDgGQl(obj);
                eLrpWci2 elrpwci22 = new eLrpWci2(17);
                context.getClass();
                try {
                    File file2 = new File(context.getFilesDir(), "presets");
                    file2.mkdirs();
                    qTFpCLH2 = EffectDef_AzTh91e.w1oFEcp8(new File(file2, "library.json"), elrpwci22);
                } catch (Throwable th4) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th4);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH2;
            case 4:
                UI_s6jImW7A.rGxYDgGQl(obj);
                context.getClass();
                File filesDir = context.getFilesDir();
                filesDir.getClass();
                if (filesDir.isDirectory()) {
                    File[] listFiles = filesDir.listFiles();
                    if (listFiles != null) {
                        long j5 = 0;
                        for (File file3 : listFiles) {
                            file3.getClass();
                            if (file3.isDirectory()) {
                                File[] listFiles2 = file3.listFiles();
                                if (listFiles2 != null) {
                                    length = 0;
                                    for (File file4 : listFiles2) {
                                        file4.getClass();
                                        length += EffectDef_ZbzY8.j8bBm6Bc(file4);
                                    }
                                } else {
                                    length = 0;
                                }
                            } else {
                                length = file3.length();
                            }
                            j5 += length;
                        }
                        j = j5;
                    }
                } else {
                    j = filesDir.length();
                }
                return EffectDef_VVuLd.v1apS(j);
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Set set = kTEmRQrkC.f6rOkeW;
                return Boolean.valueOf(kTEmRQrkC.ul9uLJUM(context));
        }
    }
}
