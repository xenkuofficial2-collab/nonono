.class public final LWorkMgr_vahYiNtn;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ezDzCv6:LWorkMgr_xPpWBp;

.field public final f6rOkeW:LcFE5auiGH;

.field public final whjgU:LWorkMgr_QuMH90fp;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WMFgUpdater"

    invoke-static {v0}, LDepthMeshTextureRenderer;->A05T2PMh(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;LWorkMgr_QuMH90fp;LOfzvRP;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LWorkMgr_vahYiNtn;->whjgU:LWorkMgr_QuMH90fp;

    iput-object p3, p0, LWorkMgr_vahYiNtn;->f6rOkeW:LcFE5auiGH;

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->rGxYDgGQl()LWorkMgr_xPpWBp;

    move-result-object p1

    iput-object p1, p0, LWorkMgr_vahYiNtn;->ezDzCv6:LWorkMgr_xPpWBp;

    return-void
.end method
