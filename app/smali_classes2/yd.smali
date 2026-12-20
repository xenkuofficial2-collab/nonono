.class public abstract Lyd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final AAWjF6fH:LWorkMgr_w0;

.field public static final ADIKda:LWorkMgr_w0;

.field public static final HFMOOd6dn:LWorkMgr_w0;

.field public static final QVd7WzeM:LWorkMgr_w0;

.field public static final UgSSdblux:LWorkMgr_w0;

.field public static final ezDzCv6:LWorkMgr_w0;

.field public static final f6rOkeW:LWorkMgr_w0;

.field public static final l844Z:LWorkMgr_w0;

.field public static final pCMOplmOO:LWorkMgr_w0;

.field public static final ul9uLJUM:LWorkMgr_w0;

.field public static final whjgU:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "gads:init:init_on_bg_thread"

    const/4 v1, 0x1

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->f6rOkeW:LWorkMgr_w0;

    const-string v0, "gads:init:init_on_single_bg_thread"

    const/4 v2, 0x0

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->whjgU:LWorkMgr_w0;

    const-string v0, "gads:adloader_load_bg_thread"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->ezDzCv6:LWorkMgr_w0;

    const-string v0, "gads:appopen_load_on_bg_thread"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->ul9uLJUM:LWorkMgr_w0;

    const-string v0, "gads:banner_destroy_bg_thread"

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->l844Z:LWorkMgr_w0;

    const-string v0, "gads:banner_load_bg_thread"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->UgSSdblux:LWorkMgr_w0;

    const-string v0, "gads:banner_pause_bg_thread"

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->HFMOOd6dn:LWorkMgr_w0;

    const-string v0, "gads:banner_resume_bg_thread"

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->pCMOplmOO:LWorkMgr_w0;

    const-string v0, "gads:interstitial_load_on_bg_thread"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->ADIKda:LWorkMgr_w0;

    const-string v0, "gads:query_info_bg_thread"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->AAWjF6fH:LWorkMgr_w0;

    const-string v0, "gads:rewarded_load_bg_thread"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lyd;->QVd7WzeM:LWorkMgr_w0;

    return-void
.end method
