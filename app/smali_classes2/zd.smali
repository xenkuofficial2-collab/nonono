.class public abstract Lzd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ADIKda:LWorkMgr_w0;

.field public static final HFMOOd6dn:LWorkMgr_w0;

.field public static final UgSSdblux:LWorkMgr_w0;

.field public static final ezDzCv6:LWorkMgr_w0;

.field public static final f6rOkeW:LWorkMgr_w0;

.field public static final l844Z:LWorkMgr_w0;

.field public static final pCMOplmOO:LWorkMgr_w0;

.field public static final ul9uLJUM:LWorkMgr_w0;

.field public static final whjgU:LWorkMgr_w0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LWorkMgr_w0;

    const-string v1, "gads:gma_attestation:click:macro_string"

    const-string v2, "@click_attok@"

    const/4 v3, 0x4

    const/16 v4, 0x14

    invoke-direct {v0, v1, v2, v3, v4}, LWorkMgr_w0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;II)V

    sput-object v0, Lzd;->f6rOkeW:LWorkMgr_w0;

    new-instance v0, LWorkMgr_w0;

    const-string v1, "gads:gma_attestation:click:query_param"

    const-string v2, "attok"

    invoke-direct {v0, v1, v2, v3, v4}, LWorkMgr_w0;-><init>(Ljava/io/Serializable;Ljava/lang/Object;II)V

    sput-object v0, Lzd;->whjgU:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:click:timeout"

    const-wide/16 v1, 0x7d0

    invoke-static {v1, v2, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->ezDzCv6:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:click:enable"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->ul9uLJUM:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:click:enable_dynamite_version"

    const-wide v2, 0x7fffffffffffffffL

    invoke-static {v2, v3, v0}, LWorkMgr_w0;->BeCsUfuE(JLjava/lang/String;)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->l844Z:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:click:qualification:enable"

    const/4 v2, 0x1

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->UgSSdblux:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:image_hash"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->HFMOOd6dn:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:impression:enable"

    invoke-static {v0, v1}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->pCMOplmOO:LWorkMgr_w0;

    const-string v0, "gads:gma_attestation:click:report_error"

    invoke-static {v0, v2}, LWorkMgr_w0;->j8bBm6Bc(Ljava/lang/String;Z)LWorkMgr_w0;

    move-result-object v0

    sput-object v0, Lzd;->ADIKda:LWorkMgr_w0;

    return-void
.end method
