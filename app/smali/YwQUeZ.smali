.class public final LYwQUeZ;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic ezDzCv6:LPoseTrack_mLnolHr;

.field public final f6rOkeW:I

.field public final whjgU:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LPoseTrack_mLnolHr;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYwQUeZ;->ezDzCv6:LPoseTrack_mLnolHr;

    iput p2, p0, LYwQUeZ;->f6rOkeW:I

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LYwQUeZ;->whjgU:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(I)V
    .locals 4

    iget-object v0, p0, LYwQUeZ;->ezDzCv6:LPoseTrack_mLnolHr;

    iget-object v1, v0, LPoseTrack_mLnolHr;->ezDzCv6:LdFMsijD;

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, LPoseTrack_mLnolHr;->whjgU:LUI_un0;

    new-instance v2, LPoseTrack_AOioOsi;

    const/4 v3, 0x0

    invoke-direct {v2, v1, p1, v0, v3}, LPoseTrack_AOioOsi;-><init>(LdFMsijD;ILUI_un0;LdLG4I;)V

    iget-object p0, p0, LYwQUeZ;->whjgU:Ljava/util/ArrayList;

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method
