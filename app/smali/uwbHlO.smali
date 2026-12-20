.class public final LuwbHlO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final f6rOkeW:LPoseTrack_FINwG00;

.field public final whjgU:LPoseTrack_fPHcPXCO;


# direct methods
.method public constructor <init>(LPoseTrack_FINwG00;LPoseTrack_fPHcPXCO;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuwbHlO;->f6rOkeW:LPoseTrack_FINwG00;

    iput-object p2, p0, LuwbHlO;->whjgU:LPoseTrack_fPHcPXCO;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, LuwbHlO;->whjgU:LPoseTrack_fPHcPXCO;

    iget-object v1, v0, LPoseTrack_fPHcPXCO;->yzolvGg:LURTwCe9Pt;

    sget-object v2, LHaxeieR;->AAWjF6fH:LAnalytics_js1;

    invoke-interface {v1, v2}, LURTwCe9Pt;->O6GpiiET(Luv2HvE;)LqXZ6b;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Request@"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v2

    const/16 v3, 0x10

    invoke-static {v3}, LEffectDef_ahYTF0COw;->u7AVZt5(I)V

    invoke-static {v2, v3}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "(currentBounds()="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, LuwbHlO;->f6rOkeW:LPoseTrack_FINwG00;

    invoke-virtual {p0}, LPoseTrack_FINwG00;->f6rOkeW()Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, ", continuation="

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-static {}, LAnalytics_hLre3N;->K9OlLG()V

    const/4 p0, 0x0

    return-object p0
.end method
