package defpackage;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class fe0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ Object whjgU;

    public fe0(ml mlVar, String str, String str2) {
        this.f6rOkeW = 2;
        this.whjgU = str;
        this.ezDzCv6 = str2;
        this.ul9uLJUM = mlVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6rOkeW;
        Object obj = this.ezDzCv6;
        Object obj2 = this.whjgU;
        Object obj3 = this.ul9uLJUM;
        switch (i2) {
            case 0:
                Graphics_he0 he0Var = (Graphics_he0) obj2;
                Activity activity = (Activity) obj;
                UI_qPOQV9uC qpoqv9uc = (UI_qPOQV9uC) obj3;
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "confirm");
                he0Var.ufnX8BM(he0Var.LyrUgTu, "rtsdc", hashMap);
                h32.YjE2wtb2.UgSSdblux.getClass();
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                activity.startActivity(intent);
                he0Var.kcz1d();
                if (qpoqv9uc != null) {
                    qpoqv9uc.wZgCypW();
                    break;
                }
                break;
            case 1:
                Graphics_he0 he0Var2 = (Graphics_he0) obj2;
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "confirm");
                he0Var2.ufnX8BM(he0Var2.LyrUgTu, "dialog_click", hashMap2);
                he0Var2.HEa3aGKs((Activity) obj, (UI_qPOQV9uC) obj3);
                break;
            default:
                ml mlVar = (ml) obj3;
                DownloadManager downloadManager = (DownloadManager) mlVar.ul9uLJUM.getSystemService("download");
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse((String) obj2));
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, (String) obj);
                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(1);
                    downloadManager.enqueue(request);
                    break;
                } catch (IllegalStateException unused) {
                    mlVar.yzolvGg("Could not store picture.");
                }
        }
    }

    public /* synthetic */ fe0(Graphics_he0 he0Var, Activity activity, UI_qPOQV9uC qpoqv9uc, int i) {
        this.f6rOkeW = i;
        this.whjgU = he0Var;
        this.ezDzCv6 = activity;
        this.ul9uLJUM = qpoqv9uc;
    }
}
