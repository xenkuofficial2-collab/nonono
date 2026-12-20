.class Ldev/palettelab/PaletteDock$4;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    .line 84
    iput-object p1, p0, Ldev/palettelab/PaletteDock$4;->val$host:Landroid/app/Activity;

    iput-object p2, p0, Ldev/palettelab/PaletteDock$4;->val$panel:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .prologue
    .line 86
    iget-object v0, p0, Ldev/palettelab/PaletteDock$4;->val$host:Landroid/app/Activity;

    new-instance v1, Ldev/palettelab/PaletteDock$4$1;

    invoke-direct {v1, p0}, Ldev/palettelab/PaletteDock$4$1;-><init>(Ldev/palettelab/PaletteDock$4;)V

    # invokes: Ldev/palettelab/PaletteDock;->snapshot(Landroid/app/Activity;Ldev/palettelab/PaletteDock$Result;)V
    invoke-static {v0, v1}, Ldev/palettelab/PaletteDock;->access$000(Landroid/app/Activity;Ldev/palettelab/PaletteDock$Result;)V

    .line 92
    return-void
.end method
