.class Ldev/palettelab/PaletteDock$3;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$host:Landroid/app/Activity;

.field final synthetic val$panel:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Landroid/app/Activity;Ldev/palettelab/PaletteLabPanel;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 108
    iput-object p1, p0, Ldev/palettelab/PaletteDock$3;->val$host:Landroid/app/Activity;

    iput-object p2, p0, Ldev/palettelab/PaletteDock$3;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .prologue
    .line 110
    iget-object v0, p0, Ldev/palettelab/PaletteDock$3;->val$host:Landroid/app/Activity;

    const/4 v1, 0x0

    const/4 v2, 0x1

    new-instance v3, Ldev/palettelab/PaletteDock$3$1;

    invoke-direct {v3, p0}, Ldev/palettelab/PaletteDock$3$1;-><init>(Ldev/palettelab/PaletteDock$3;)V

    # invokes: Ldev/palettelab/PaletteDock;->snapshot(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V
    invoke-static {v0, v1, v2, v3}, Ldev/palettelab/PaletteDock;->access$000(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V

    .line 113
    return-void
.end method
