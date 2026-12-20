package defpackage;

import android.net.Uri;
import androidx.core.content.FileProvider;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class dy9yG {
    public final String f6rOkeW;
    public final HashMap whjgU = new HashMap();

    public dy9yG(String str) {
        this.f6rOkeW = str;
    }

    public final File f6rOkeW(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        String decode = Uri.decode(encodedPath.substring(1, indexOf));
        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
        File file = (File) this.whjgU.get(decode);
        if (file == null) {
            MLInfer_w0AmcI.VqSO4Lt(uri, "Unable to find configured root for ");
            return null;
        }
        File file2 = new File(file, decode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            String path = canonicalFile.getPath();
            String path2 = file.getPath();
            String f6rOkeW = FileProvider.f6rOkeW(path);
            String f6rOkeW2 = FileProvider.f6rOkeW(path2);
            if (f6rOkeW.equals(f6rOkeW2) || f6rOkeW.startsWith(f6rOkeW2.concat("/"))) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            MLInfer_w0AmcI.VqSO4Lt(file2, "Failed to resolve canonical path for ");
            return null;
        }
    }
}
