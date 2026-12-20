.class public abstract Lxd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LWorkMgr_w0;

.field public static final whjgU:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "gads:debug_logging_feature:enable"

    const/4 v1, 0x1

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lxd;->f6rOkeW:LWorkMgr_w0;

    const-string v0, "gads:debug_logging_feature:intercept_web_view"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lxd;->whjgU:LWorkMgr_w0;

    return-void
.end method
